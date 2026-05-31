package com.ms.ticket.cripto.infrastructure.adapter.output.db.jpa.converter

import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import jakarta.persistence.AttributeConverter
import jakarta.persistence.Converter

@Converter(autoApply = true) // autoApply = true hace que JPA use este conversor para todos los campos de tipo Map<String, Any>
class JsonToMapConverter : AttributeConverter<Map<String, Any>, String> {

    private val objectMapper = ObjectMapper()

    override fun convertToDatabaseColumn(attribute: Map<String, Any>?): String? {
        // Convierte el Map a un String JSON para guardarlo en la BD
        return attribute?.let { objectMapper.writeValueAsString(it) }
    }

    override fun convertToEntityAttribute(dbData: String?): Map<String, Any>? {
        // Convierte el String JSON de la BD de nuevo a un Map
        return dbData?.let {
            try {
                objectMapper.readValue(it, object : TypeReference<Map<String, Any>>() {})
            } catch (e: Exception) {
                // Opcional: Manejar JSON corrupto en la base de datos
                // Por ahora, devolvemos null si la conversión falla
                null
            }
        }
    }
}
