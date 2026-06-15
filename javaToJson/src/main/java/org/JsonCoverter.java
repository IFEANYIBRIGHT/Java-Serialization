package org;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.techtribe.data.Transaction;
import org.techtribe.data.TransactionDeserializationException;
import org.techtribe.data.TransactionSerializationException;

import java.io.DataInput;
import java.io.IOException;

public class JsonCoverter {

    public static String serialize(Transaction transaction) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(transaction);

        } catch (JsonProcessingException ex) {
            throw new TransactionSerializationException(String.format("Failed to Serialize : %s.", ex.getMessage()));
        }
    }

    public Transaction deserialize(Transaction transaction) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            Transaction transaction1 = objectMapper.readValue((DataInput) transaction, Transaction.class);

            return transaction1;
        } catch (IOException ex) {
            throw new TransactionDeserializationException(ex.getMessage());
        }
    }

}