package com.eazybytes.gatewayserver.config;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.util.ObjectUtils;

public class KeyClockRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>>{

	@Override
	@SuppressWarnings("unchecked")
	public Collection<GrantedAuthority> convert(Jwt source) {
		
		Map<String,Object> realmAccess = source.getClaim("realm_access");
		if(ObjectUtils.isEmpty(realmAccess)) {
			return new ArrayList<>();
		}
		
		List<GrantedAuthority> collect = ((List<String>) realmAccess.get("roles")).stream().map(roleName -> "ROLE_"+roleName).map(SimpleGrantedAuthority::new).collect(Collectors.toList());
		return collect;
	}

}
