package entities;

import java.lang.*;

public class Authority extends User {
    
    private String authorityType;

    public Authority() {}

    public Authority(String userId, String name, String email, String phoneNo, String gender, int age, String address, int role, String securityAns, String password, String authorityType) {
        super(userId, name, email, phoneNo, gender, age, address, role, securityAns, password); 
        this.authorityType = authorityType;
    }

    public void setAuthorityType(String authorityType) {
        this.authorityType = authorityType;
    }

    public String getAuthorityType() {
        return this.authorityType;
    }

    
    public String toString(){ // Call parent and then add rest of the data
        return super.toString() + "," + this.authorityType;
    }

    public Authority fromString(String authorityInfoLine) {
        String[] info = authorityInfoLine.split(",");
        Authority a = new Authority();
        a.setUserId(info[0]);
        a.setName(info[1]);
        a.setEmail(info[2]);
        a.setPhoneNo(info[3]);
        a.setGender(info[4]);
        a.setAge(Integer.parseInt(info[5]));
        a.setAddress(info[6]);
        a.setRole(Integer.parseInt(info[7]));
        a.setSecurityAns(info[8]);
        a.setPassword(info[9]);
        a.setAuthorityType(info[10]);
        
    return a;
    }
}
