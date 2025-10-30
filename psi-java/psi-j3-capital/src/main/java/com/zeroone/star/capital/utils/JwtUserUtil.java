package com.zeroone.star.capital.utils;

import cn.hutool.json.JSONUtil;
import com.nimbusds.jose.jwk.RSAKey;
import com.zeroone.star.project.components.jwt.JwtComponent;
import com.zeroone.star.project.components.jwt.PayloadDTO;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 从jwt中获取用户名
 * @author: a
 * @date: 2025/10/30
 */
@Component
public class JwtUserUtil {

    @Resource
    private JwtComponent jwtComponent;

    /**
     * 从 HMAC Token 获取用户名
     * @param token  JWT
     * @param secret HMAC 密钥
     * @return 用户名
     * @throws Exception 验证异常
     */
    public String getUsernameFromHmacToken(String token, String secret) throws Exception {
        PayloadDTO payload = jwtComponent.verifyTokenByHmac(token, secret);
        return payload.getUsername();
    }

    /**
     * 从 RSA Token 获取用户名
     * @param token  JWT
     * @param rsaKey RSA Key
     * @return 用户名
     * @throws Exception 验证异常
     */
    public String getUsernameFromRsaToken(String token, RSAKey rsaKey) throws Exception {
        PayloadDTO payload = jwtComponent.verifyTokenByRsa(token, rsaKey);
        return payload.getUsername();
    }

    /**
     * 从默认 RSA Token 获取用户名
     * @param token JWT
     * @return 用户名
     * @throws Exception 验证异常
     */
    public String getUsernameFromDefaultRsaToken(String token) throws Exception {
        String payloadStr = jwtComponent.defaultRsaVerify(token);
        PayloadDTO payload = JSONUtil.toBean(payloadStr, PayloadDTO.class);
        return payload.getUsername();
    }

    /**
     * 统一方法，根据 token 类型自动获取用户名
     * 优先使用 HMAC，如果失败尝试默认 RSA
     * @param token JWT
     * @param secret HMAC 密钥，可为空
     * @return 用户名
     */
    public String getUsername(String token, String secret) {
        try {
            if (secret != null && !secret.isEmpty()) {
                return getUsernameFromHmacToken(token, secret);
            } else {
                return getUsernameFromDefaultRsaToken(token);
            }
        } catch (Exception e) {
            throw new RuntimeException("JWT解析失败: " + e.getMessage(), e);
        }
    }
}
