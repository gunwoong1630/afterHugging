package com.afterhugging.afterhugging.member.oauth2.dto.details;

import java.util.Map;
import java.util.function.Function;

import com.afterhugging.afterhugging.global.utils.JsonUtils;
import com.afterhugging.afterhugging.global.utils.MapUtils;
import com.google.api.client.json.Json;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;

import com.afterhugging.afterhugging.global.enums.OAuthProviderType;
import com.afterhugging.afterhugging.global.exception.message.MemberExceptionMessage;
import com.afterhugging.afterhugging.global.exception.type.MemberException;

import lombok.Getter;

@Getter
public class CustomOAuth2ProviderDetails {
    private final OAuthProviderType type;
    private final String id;
    private final String nameAttributeKey;
    private final String username;
    private final String email;

    private final Map<String, Object> attributes;

    private CustomOAuth2ProviderDetails(Map<String, Object> attributes, OAuthProviderType type, String id,
                                        String nameAttributeKey, String username, String email) {
        this.attributes = attributes;
        this.type = type;
        this.id = id;
        this.nameAttributeKey = nameAttributeKey;
        this.username = username;
        this.email = email;
    }

    private static final Map<String, Function<OAuth2User, CustomOAuth2ProviderDetails>> PROVIDER_MAP = Map.of("google",
            CustomOAuth2ProviderDetails::fromGoogle, "kakao", CustomOAuth2ProviderDetails::fromKakao, "naver",
            CustomOAuth2ProviderDetails::fromNaver);

    public static CustomOAuth2ProviderDetails fromProvider(OAuth2UserRequest request, OAuth2User oAuth2User) {
        Function<OAuth2User, CustomOAuth2ProviderDetails> mapper = PROVIDER_MAP.get(
                request.getClientRegistration().getRegistrationId());
        if (mapper == null) {
            throw new MemberException(MemberExceptionMessage.NO_OAUTH2);
        }
        return mapper.apply(oAuth2User);
    }

    private static CustomOAuth2ProviderDetails fromGoogle(OAuth2User oAuth2User) {
        return new CustomOAuth2ProviderDetails(oAuth2User.getAttributes(), OAuthProviderType.GOOGLE,
                oAuth2User.getAttribute("sub"), "sub", oAuth2User.getAttribute("name"), oAuth2User.getAttribute("email"));
    }

    private static CustomOAuth2ProviderDetails fromKakao(OAuth2User oAuth2User) {
        Map<String, Object> kakaoAccount = oAuth2User.getAttribute("kakao_account");
        Map<String, Object> profile = (Map<String, Object>) kakaoAccount.get("profile");

        return new CustomOAuth2ProviderDetails(oAuth2User.getAttributes(), OAuthProviderType.KAKAO,
                oAuth2User.getAttribute("id").toString(), "id", MapUtils.getOrNull(profile, "nickname"),
                MapUtils.getOrNull(kakaoAccount, "email"));
    }

    private static CustomOAuth2ProviderDetails fromNaver(OAuth2User oAuth2User) {
        Map<String, Object> response = oAuth2User.getAttribute("response");

        return new CustomOAuth2ProviderDetails(oAuth2User.getAttributes(), OAuthProviderType.NAVER,
                response.get("id").toString(), "response", MapUtils.getOrNull(response, "name"),
                MapUtils.getOrNull(response, "email"));
    }
}
