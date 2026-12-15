package org.track.common.mapper;

/**
 * Boundary contract for converting persistence entities and REST DTOs.
 * Implementations must resolve relationship IDs through the relevant service or repository.
 */
public interface EntityMapper<E, D> {


    /**
     * Converts the specified persistence entity to its REST data transfer object representation.
     *
     * @param entity the entity to convert
     * @return the DTO representation of the supplied entity
     * this is useful for returning data to clients
     */
    D toDto(E entity);

    /**
     * Converts the specified REST data transfer object to its persistence entity representation.
     *
     * @param dto the DTO to convert
     * @return the entity representation of the supplied DTO
     * this is useful for creating new entities
     */
    E toEntity(D dto);
}
