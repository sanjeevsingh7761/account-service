//package com.hdfcbank.accountservice;
//
//
//import com.hdfcbank.logging.core.CryptoService;
//import org.springframework.web.bind.annotation.*;
//import javax.crypto.SecretKey;
//
//@RestController
//@RequestMapping("/secure")
//public class SecureController {
//
//    private final CryptoService cryptoService;
//    private final SecretKey key;
//
//    public SecureController(CryptoService cryptoService) throws Exception {
//        this.cryptoService = cryptoService;
//        this.key = cryptoService.getAesUtil().generateKey(); // Load from Vault in production
//    }
//
//    @PostMapping("/encrypt")
//    public String encrypt(@RequestBody String plainText) throws Exception {
//        return cryptoService.encrypt(plainText, key);
//    }
//
//    @PostMapping("/decrypt")
//    public String decrypt(@RequestBody String encrypted) throws Exception {
//        return cryptoService.decrypt(encrypted, key);
//    }
//}
//
