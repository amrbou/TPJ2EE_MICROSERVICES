package com.clientui.beans;

import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@ToString
@NoArgsConstructor
public class EmployeeBean {
    private Long id;
    private String firstName;
    private String lastName;
    private String mail;
    private String password;

}
