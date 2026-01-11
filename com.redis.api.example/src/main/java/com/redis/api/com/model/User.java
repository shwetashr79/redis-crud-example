package com.redis.api.com.model;


import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User implements Serializable {

    private String userid;
    private String name;
    private String phone;
    private String email;
}
