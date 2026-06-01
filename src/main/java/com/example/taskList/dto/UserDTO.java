package com.example.taskList.dto;

import com.example.taskList.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;


import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDTO {

    private Long id;



    private String password;

    private String email;

    private Role role;

    private List<TaskDTO> tasksList;

    /***
     *
     * Serialization is when we convert a java class to an object.
     * @JsonIgnoreProperties(ignoreUnknown = true) is used to ignore any properties that are not defined in the class when deserializing JSON data.
     * This is useful when you want to prevent errors caused by unexpected properties in the JSON input.
     */

}
