package com.afterhugging.afterhugging.member.oauth2.dto.details;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

import com.afterhugging.afterhugging.member.domain.Member;

import lombok.Getter;

@Getter
public class CustomOAuth2User implements OAuth2User {
    private final Long memberId;
    private final CustomOAuth2ProviderDetails authDetail;
    private final Collection<? extends GrantedAuthority> authorities;

    public CustomOAuth2User(Member member, CustomOAuth2ProviderDetails authDetail) {
        this.memberId = member.getId();
        this.authDetail = authDetail;
        this.authorities = Collections.singletonList(new SimpleGrantedAuthority(member.getRole().getAuthority()));
    }

    @Override
    public Map<String, Object> getAttributes() {
        return authDetail.getAttributes();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getName() {
        return authDetail.getId();
    }

    public String getUsername() {
        return authDetail.getUsername();
    }

    public String getEmail() {
        return authDetail.getEmail();
    }
}
