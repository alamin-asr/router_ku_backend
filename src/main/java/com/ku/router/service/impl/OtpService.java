package com.ku.router.service.impl;

import com.ku.router.dto.OtpData;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpService {

    // ✅ Typed template — no more casting, no more LinkedHashMap
    private final RedisTemplate<String, OtpData> otpRedisTemplate;

    private final Random random = new SecureRandom();

    @Value("${app.otp.ttl-seconds}")
    private long ttlSeconds;

    private String keyFor(String email) {
        return "OTP:" + email.toLowerCase();
    }

    public String generateAndSaveOtp(String name, String email) {
        int otp = 100000 + random.nextInt(900000);

        OtpData data = new OtpData(name, otp);
        System.out.println(data);

        otpRedisTemplate.opsForValue().set(
                keyFor(email),
                data,
                Duration.ofSeconds(ttlSeconds)
        );

        return String.valueOf(otp);
    }

    public OtpData verifyOtp(String email, String otp) {
        String key = keyFor(email);

        // ✅ Deserializes directly to OtpData — no cast needed
        OtpData stored = otpRedisTemplate.opsForValue().get(key);

        if (stored == null) {
            return null;
        }

        if (String.valueOf(stored.getOtp()).equals(otp)) {
            otpRedisTemplate.delete(key);
            return stored;
        }

        return null;
    }
}