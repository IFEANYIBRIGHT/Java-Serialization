//import org.JsonCoverter;
//import org.junit.jupiter.api.Test;
//import org.techtribe.data.Transaction;
//
//import java.math.BigDecimal;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//public class TransactionTest {
//
//    @Test
//    void testSerialization(){
//        String unserialized = "{\"id\":\"1\",\"receiver\":\"Bright\",\"sender\":\"Mika\",\"amount\":\"10\"}";
//         Transaction transaction = new Transaction();
//         transaction.setId("1");
//         transaction.setAmount(BigDecimal.TEN.toString());
//         transaction.setReceiver("Bright");
//         transaction.setSender("Mika");
//
//        JsonCoverter jsonCoverter = new JsonCoverter();
//        String actual = jsonCoverter.serialize(transaction);
//
//        assertNotNull(transaction);
//        assertEquals(unserialized,actual);
//   }
//
//   @Test
//    void testDeserializationFromTransactionToJson(){
//       String unserialized = "{\"id\":\"1\",\"receiver\":\"Bright\",\"sender\":\"Mika\",\"amount\":\"10\"}";
//       Transaction transaction = new Transaction();
//       JsonCoverter json = new JsonCoverter();
//       String actual = json.deserialize(transaction);
//       assertNotNull(actual);
//       assertEquals(unserialized,actual);
//
//
//   }
//
//
//}
