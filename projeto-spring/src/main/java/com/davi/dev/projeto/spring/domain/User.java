package com.davi.dev.projeto.spring.domain;

//arquitetura por dominio

/*
*domain/user/
 ├── User.java
 ├── UserService.java
 ├── UserRepository.java
* */

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class User {
    private String name;
    private String email;
}
