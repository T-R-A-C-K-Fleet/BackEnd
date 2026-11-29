package org.track.common.mapper;

/**
 * Boundary contract for converting persistence entities and REST DTOs.
 * Implementations must resolve relationship IDs through the relevant service or repository.
 */
public interface EntityMapper<E, D> {

    D toDto(E entity);

    E toEntity(D dto);
}
