package com.vestibulando.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
private String name;
private String email;
private String password;
private String targetCourse;
private String focusSubject;
}
