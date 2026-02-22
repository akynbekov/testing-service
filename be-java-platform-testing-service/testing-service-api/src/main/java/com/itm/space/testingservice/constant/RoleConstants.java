package com.itm.space.testingservice.constant;

import java.util.List;

public class RoleConstants {

  private RoleConstants() {
  }

  public static final String ADMIN = "ROLE_ADMIN";

  public static final String MENTOR = "ROLE_MENTOR";

  public static final String STUDENT = "ROLE_STUDENT";

  public static final String SUPERVISOR = "ROLE_SUPERVISOR";

  public static final String INACTIVE = "ROLE_INACTIVE";

  public static final List<String> ROLE_PRIORITY = List.of(ADMIN, SUPERVISOR, MENTOR, STUDENT);
}