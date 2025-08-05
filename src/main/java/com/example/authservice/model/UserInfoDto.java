package com.example.authservice.model;

import com.example.authservice.entities.UserInfo;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
public class UserInfoDto extends UserInfo {

   // @JsonProperty("first_name")
    @NonNull
    private String firstName;

  //  @JsonProperty("last_name")
    @NonNull
    private String lastName;

  //  @JsonProperty("phone_number")
    @NonNull
    private Long phoneNumber;

   // @JsonProperty("email")
    @NonNull
    private String email;

}

