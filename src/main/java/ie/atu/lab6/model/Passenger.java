package ie.atu.lab6.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Passenger
{
    @NotBlank @Size (max = 40)
    private String PassengerId;

    @NotBlank @Size (max = 60)
    private String Name;

    @NotBlank(message = "email is required")
    @Email (message = "email must be a valid address")
    private String email;

}
