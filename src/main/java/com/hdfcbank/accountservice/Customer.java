package com.hdfcbank.accountservice;


import com.hdfcbank.logging.core.EncryptedStringConverter;
import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "customer_util")
@Data
public class Customer {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;  // not encrypted

        @Convert(converter = EncryptedStringConverter.class)
        private String pan;   // encrypted

        @Convert(converter = EncryptedStringConverter.class)
        private String aadhaar; // encrypted

        private String email; // plain text

}



