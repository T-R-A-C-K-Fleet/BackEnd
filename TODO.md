# T.R.A.C.K backend implementation TODOs

This index mirrors every `TODO` marker in `src/main/java`. The codebase is intentionally scaffold-only: endpoint methods return `501 Not Implemented` and service methods throw `UnsupportedOperationException` until a developer supplies the specified implementation.

## Existing telemetry endpoints

- `src/main/java/org/track/telemetry/controller/PidDefinitionController.java:20` - Implement get all PID definitions logic.
- `src/main/java/org/track/telemetry/controller/PidDefinitionController.java:27` - Implement get PID definition by ID logic.
- `src/main/java/org/track/telemetry/controller/PidDefinitionController.java:33` - Implement create PID definition logic.
- `src/main/java/org/track/telemetry/controller/PidDefinitionController.java:42` - Implement update PID definition logic.
- `src/main/java/org/track/telemetry/controller/PidDefinitionController.java:49` - Implement delete PID definition logic.
- `src/main/java/org/track/telemetry/controller/TelemetryController.java:23` - Implement telemetry ingestion logic.
- `src/main/java/org/track/telemetry/controller/TelemetryController.java:34` - Implement get telemetry by vehicle logic.
- `src/main/java/org/track/telemetry/controller/TelemetryController.java:43` - Implement get latest telemetry logic.
- `src/main/java/org/track/telemetry/controller/TelemetryController.java:55` - Implement aggregated telemetry logic.

## Access, device, and audit

- `src/main/java/org/track/auth/controller/AuthenticationController.java:21` - Delegate to `AuthenticationService` and return a secure session response.
- `src/main/java/org/track/auth/controller/AuthenticationController.java:28` - Delegate reset-link delivery while returning a non-enumerating response.
- `src/main/java/org/track/auth/service/AuthenticationService.java:11` - Verify the password hash, reject deactivated or locked accounts, update failed-attempt state, issue a session, and audit the result.
- `src/main/java/org/track/auth/service/AuthenticationService.java:16` - Create a short-lived single-use reset token and send it without disclosing whether the account exists.
- `src/main/java/org/track/device/service/DeviceLifecycleService.java:11` - Validate unique serial and IMEI, hash the device key, record the Admin audit event, and persist an active device.
- `src/main/java/org/track/device/service/DeviceLifecycleService.java:16` - Revoke future device authentication, preserve history, clear active installation safely, and emit an audit event.
- `src/main/java/org/track/audit/service/SecurityAuditService.java:10` - Capture the authenticated actor and UTC timestamp, redact sensitive metadata, and persist the audit event.

## Monitoring, predictions, alerts, and notification

- `src/main/java/org/track/telemetry/service/TelemetryIngestionService.java:15` - Authenticate an active registered device, reject duplicate readings, persist atomically, and trigger downstream checks.
- `src/main/java/org/track/telemetry/service/TelemetryRetentionService.java:10` - Aggregate eligible raw telemetry by minute and hour before deleting only raw records older than 90 days.
- `src/main/java/org/track/dashboard/controller/DashboardController.java:18` - Enforce Fleet Manager or Admin scope before serving aggregated live state counts.
- `src/main/java/org/track/dashboard/controller/DashboardController.java:25` - Enforce Driver assignment or fleet scope before serving the vehicle live-status read model.
- `src/main/java/org/track/dashboard/service/DashboardService.java:12` - Aggregate state counts from the latest status of only authorised fleet vehicles.
- `src/main/java/org/track/dashboard/service/DashboardService.java:17` - Resolve the latest telemetry and GPS position, enforce vehicle scope, and handle offline devices.
- `src/main/java/org/track/notification/controller/NotificationController.java:16` - Read the authenticated principal and return only that user's notifications.
- `src/main/java/org/track/notification/service/NotificationService.java:10` - Resolve the assigned driver and fleet managers, persist delivery attempts, and dispatch by severity.

## Fleet operations and reporting

- `src/main/java/org/track/assignment/controller/DriverAssignmentController.java:21` - Delegate to `DriverAssignmentService` after server-side role and fleet-scope checks.
- `src/main/java/org/track/assignment/controller/DriverAssignmentController.java:28` - Delegate assignment completion while retaining the assignment history.
- `src/main/java/org/track/assignment/service/DriverAssignmentService.java:14` - Validate Fleet Manager authority, end conflicting active assignments, and persist the history record.
- `src/main/java/org/track/assignment/service/DriverAssignmentService.java:19` - Set the end timestamp in UTC and preserve the completed assignment for trip-history access.
- `src/main/java/org/track/maintenance/controller/MaintenanceTaskController.java:21` - Delegate schedule requests to `MaintenanceTaskService` after fleet-scope authorisation.
- `src/main/java/org/track/maintenance/controller/MaintenanceTaskController.java:28` - Delegate completion and optionally create a corresponding historical maintenance record.
- `src/main/java/org/track/maintenance/service/MaintenanceTaskService.java:11` - Authorise the Fleet Manager, validate the vehicle and service type, then create a scheduled task.
- `src/main/java/org/track/maintenance/service/MaintenanceTaskService.java:16` - Transition only eligible tasks to completed and write the completion timestamp in UTC.
- `src/main/java/org/track/reporting/controller/ReportController.java:20` - Delegate to `ReportExportService` and set the response media type/content-disposition for the selected format.
- `src/main/java/org/track/reporting/service/ReportExportService.java:11` - Authorise the fleet, validate the UTC range and format, then stream a CSV or PDF without loading unbounded data.

## Additional delivery work without inline markers

- Implement each module-specific `EntityMapper` contract, resolving relation IDs and ensuring secrets are not exposed.
- Add Flyway migrations for `driver_vehicle_assignments`, `maintenance_tasks`, `anomaly_predictions`, `notifications`, and `security_audit_events` before enabling persistence.
- Add unit, integration, and authorisation tests; target the NFR-MAIN-03 70% backend coverage goal.
- Configure TLS, JWT/session settings, Cairo presentation-time conversion at the client boundary, Egyptian data residency controls, backups, and observability outside this scaffold.
