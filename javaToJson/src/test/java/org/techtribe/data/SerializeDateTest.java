package org.techtribe.data;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SerializeDateTest {

    @Test
    void test_serialized_date() {
        SerializeDate serializeDate = new SerializeDate();
        String expected = "{\"id\":\"1}\"";
        DateClass dateClass = new DateClass();
//        dateClass.setDate(1);
        String actual = serializeDate.serializeDate(dateClass);
        assertNotNull(actual);
//        assertEquals(expected, actual);
    }

}
//}