package entity;

import java.util.Arrays;

public enum TaskStatus {
  NOT_STARTED("todo"),
  IN_PROGRESS("in-progress"),
  DONE("done"),
  DELETED("deleted");

  private final String displayName;

  TaskStatus(String displayName) {
    this.displayName = displayName;
  }

  public static TaskStatus fromDisplayName(String displayName) {
    return Arrays.stream(values())
            .filter(item -> item.displayName.equals(displayName))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Unknown status: " + displayName));
  }
}
