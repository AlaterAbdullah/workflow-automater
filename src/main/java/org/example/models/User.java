package models;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import netscape.javascript.JSObject;

import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.time.LocalDate;

public class User {
    private long id;
    private String firstName;
    private String lastName;
    private String maidenName;
    private long age;
    private String gender;
    private String email;
    private String phone;
    private String username;
    private String password;
//    private LocalDate birthDate;
    private String image;
    private String bloodGroup;
    private double height;
    private double weight;
    private String eyeColor;
    private String ip;
    private String macAddress;
    private String university;
    private String ein;
    private String ssn;
    private String userAgent;
    private String role;





    public long getID() { return id; }
    public void setID(long value) { this.id = value; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String value) { this.firstName = value; }

    public String getLastName() { return lastName; }
    public void setLastName(String value) { this.lastName = value; }

    public String getMaidenName() { return maidenName; }
    public void setMaidenName(String value) { this.maidenName = value; }

    public long getAge() { return age; }
    public void setAge(long value) { this.age = value; }

    public String getGender() { return gender; }
    public void setGender(String value) { this.gender = value; }

    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }

    public String getPhone() { return phone; }
    public void setPhone(String value) { this.phone = value; }

    public String getUsername() { return username; }
    public void setUsername(String value) { this.username = value; }

    public String getPassword() { return password; }
    public void setPassword(String value) { this.password = value; }

//    public LocalDate getBirthDate() { return birthDate; }
//    public void setBirthDate(LocalDate value) { this.birthDate = value; }

    public String getImage() { return image; }
    public void setImage(String value) { this.image = value; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String value) { this.bloodGroup = value; }

    public double getHeight() { return height; }
    public void setHeight(double value) { this.height = value; }

    public double getWeight() { return weight; }
    public void setWeight(double value) { this.weight = value; }

    public String getEyeColor() { return eyeColor; }
    public void setEyeColor(String value) { this.eyeColor = value; }

    public String getIP() { return ip; }
    public void setIP(String value) { this.ip = value; }



    public String getMACAddress() { return macAddress; }
    public void setMACAddress(String value) { this.macAddress = value; }

    public String getUniversity() { return university; }
    public void setUniversity(String value) { this.university = value; }



    public String getEin() { return ein; }
    public void setEin(String value) { this.ein = value; }

    public String getSsn() { return ssn; }
    public void setSsn(String value) { this.ssn = value; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String value) { this.userAgent = value; }



    public String getRole() { return role; }
    public void setRole(String value) { this.role = value; }
}

