package tn.starter.shared.common.dto;

import java.util.List;

public record UserWithRolesDTO(String id,String firstname, String lastname,String username,  String email,boolean enabled, List<String> roles) {}
