package raisetech.studentManagement.data;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Student {

  @NotBlank
  private String id;

  @NotBlank
  private String name;

  @NotBlank
  private String kanaName;

  @NotBlank
  private String nickname;

  @NotBlank
  @Email
  private String emailAddress;

  @NotBlank
  private String city;

  @NotBlank
  private int age;

  @NotBlank
  private String gender;

  private String remark;
  private boolean deleted;
}