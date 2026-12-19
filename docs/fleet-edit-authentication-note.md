# Fleet Editing Authentication / Authorization Note

## Current Development/Demo Setup

The fleet editing frontend uses static/demo login sessions in `FortEnd-/src/auth.js`.
These sessions are stored in the browser and do **not** create or receive a backend JWT.

The backend `RbacRequestFilter` protects `/api/*` routes and previously treated
`/api/fleet-edits` as an authenticated route. Because the demo/frontend session has
no backend authentication token:

- `401 Unauthorized` can indicate that authentication is missing or the token is invalid.
- `403 Forbidden` can indicate that the user is authenticated but lacks permission,
  or that authorization policy does not permit the route.

For the current demo/static-login setup, `/api/fleet-edits` was added to the RBAC
public-route policy so fleet edit GET and PUT requests can run:

```java
private static final Set<String> PUBLIC_PREFIXES = Set.of(
        "/api/fleet-edits"
);
```

The request filter checks this prefix before normal `/api/*` authentication:

```java
if (PUBLIC_PATHS.contains(path)
        || startsWithAny(path, PUBLIC_PREFIXES)
        || isNonApiDocumentationPath(path)) {
    return;
}
```

## Important Production TODO

This public-route exemption is appropriate only for the demo/static-login setup.
Do not leave fleet editing publicly accessible in production.

Instead, implement the backend authentication flow:

1. Implement `/api/auth/login`.
2. Issue and validate a backend JWT.
3. Store the JWT in the frontend session.
4. Send `Authorization: Bearer <token>` on fleet edit requests.
5. Remove `/api/fleet-edits` from `PUBLIC_PREFIXES`.
6. Apply appropriate RBAC rules, for example allowing only administrators or
   fleet managers to edit fleet assignments.

Example frontend request header:

```javascript
headers: {
  'Content-Type': 'application/json',
  Authorization: `Bearer ${token}`,
}
```

## Debugging Checklist

- Requests from `http://127.0.0.1:5173` or `http://localhost:5173` must be
  explicitly allowed in `quarkus.http.cors.origins`.
- Browser PUT requests with `Content-Type: application/json` include an Origin
  header. A response containing `CORS Rejected - Invalid origin` is a CORS
  configuration problem, not a fleet-edit RBAC problem.
- If routes disappear or the OpenAPI paths become empty after a restart, run a
  clean rebuild (`mvnw.cmd clean compile quarkus:dev`) to rebuild Quarkus
  application indexes and REST resources.
- If the route previously returned `403` but the source now contains the
  `/api/fleet-edits` public-prefix rule, restart the backend/dev server and retry.
  A running old process or previously built JAR can continue using the old RBAC policy.
- Confirm whether the response is `401` or `403`.
- Inspect the browser Network tab for the request URL and response.
- Confirm the frontend session contains a valid backend token.
- Confirm the request includes the `Authorization: Bearer <token>` header.
- Confirm the JWT is accepted by Quarkus and contains the expected role/group.
- Confirm the RBAC filter allows the user role and HTTP method for the endpoint.
- Re-login if the token is expired or invalid.
