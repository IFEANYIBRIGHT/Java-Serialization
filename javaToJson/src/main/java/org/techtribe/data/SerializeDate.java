package org.techtribe.data;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ser.std.DateTimeSerializerBase;

public class SerializeDate {
    public String serializeDate(DateClass serializeDate) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
             String string = objectMapper.writeValueAsString(serializeDate);
            return string;
        } catch (Exception e) {
            throw new DateTimeSerializerException(e.getMessage());
        }
    }
}
