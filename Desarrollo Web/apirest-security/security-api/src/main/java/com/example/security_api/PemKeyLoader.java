package com.example.security_api;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

@Component
public class PemKeyLoader {

    public PrivateKey loadPrivateKey(String file)
            throws Exception {

        ClassPathResource resource =
                new ClassPathResource(file);

        try (InputStream input =
                     resource.getInputStream()) {

            String key = new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            );

            key = key
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s+", "");

            byte[] decoded =
                    Base64.getDecoder().decode(key);

            PKCS8EncodedKeySpec spec =
                    new PKCS8EncodedKeySpec(decoded);

            KeyFactory factory =
                    KeyFactory.getInstance("RSA");

            return factory.generatePrivate(spec);
        }
    }
}

