package yeppo.yeppo.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class User {
    private final String EMPLOYEEID;
    private String firstName;
    private String middleName;
    private String lastName;
    private String password;
    private String email;
    private RoleLevel roleLevel;
    private int failedAttempts;
    private LocalDateTime lockedUntil;
    private boolean active;

    public User (String EMPLOYEEID, String firstName, String middleName, String lastName,
                 String password, String email, RoleLevel roleLevel, int failedAttempts,
                 LocalDateTime lockedUntil, boolean active){
        this.EMPLOYEEID = EMPLOYEEID;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.password = password;
        this.email = email;
        this.roleLevel = roleLevel;
        this.failedAttempts = failedAttempts;
        this.lockedUntil = lockedUntil;
        this.active = active;
    }

    public boolean isLocked (LocalDateTime now){
        return lockedUntil != null && lockedUntil.isAfter(now);
    }

    //getters
    public String getEMPLOYEEID () {return EMPLOYEEID;}
    public String getFirstName() {return firstName;}
    public String getMiddleName() {return middleName;}
    public String getLastName() {return lastName;}
    public String getPassword() {return password;}
    public String getEmail() {return email;}
    public RoleLevel getRoleLevel() {return roleLevel;}
    public int getFailedAttempts() {return failedAttempts;}
    public LocalDateTime getLockedUntil() {return lockedUntil;}
    public boolean isActive() {return active;}

//    setters
    public void setFirstName(String firstName) {this.firstName = firstName;}
    public void setMiddleName (String middleName) {this.middleName = middleName;}
    public void setLastName (String lastName) {this.lastName = lastName;}
    public void setRoleLevel(RoleLevel roleLevel) {this.roleLevel = roleLevel;}
    public void setFailedAttempts (int failedAttempts) {this.failedAttempts = failedAttempts;}
    public void setLockedUntil (LocalDateTime lockedUntil) {this.lockedUntil = lockedUntil;}
    public void setActive (boolean active) {this.active = active;}


}
