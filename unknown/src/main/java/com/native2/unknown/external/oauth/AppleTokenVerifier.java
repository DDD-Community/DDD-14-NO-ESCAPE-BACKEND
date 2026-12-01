package com.native2.unknown.external.oauth;

import com.native2.unknown.domain.user.entity.LoginType;
import java.util.List;
import java.util.Set;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.stereotype.Component;

@Component
public class AppleTokenVerifier extends OidcTokenVerifier {

    private static final String JWK_SET_URI = "https://appleid.apple.com/auth/keys";
    private static final Set<String> ISSUERS = Set.of("https://appleid.apple.com");

    public AppleTokenVerifier(@Value("${oauth.apple.client-ids}") List<String> clientIds) {
        super(NimbusJwtDecoder.withJwkSetUri(JWK_SET_URI).build(), ISSUERS, clientIds);
    }

    @Override
    public LoginType loginType() {
        return LoginType.APPLE;
    }
}
