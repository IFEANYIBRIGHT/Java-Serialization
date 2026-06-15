package org.techtribe.data;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class Transaction {
    private  String id;
    private String receiver;
    private String sender;
    private String amount;

}
