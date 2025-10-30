package com.assignment3.Member;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Members {
	
    @Id
    private int memberId;
    private String name;
    private String email;
    private String phoneNumber;
    private String membershipType;  // e.g., Regular, Premium
    private LocalDate joinDate;

    public Members() {}

    // Constructor name should match class name (Members)
    public Members(int memberId, String name, String email, String phoneNumber, String membershipType, LocalDate joinDate) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.membershipType = membershipType;
        this.joinDate = joinDate;
    }

    // Getters and Setters
    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getMembershipType() { return membershipType; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public LocalDate getJoinDate() { return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }

    @Override
    public String toString() {
        return "Members [memberId=" + memberId + ", name=" + name + ", email=" + email +
                ", phoneNumber=" + phoneNumber + ", membershipType=" + membershipType +
                ", joinDate=" + joinDate + "]";
    }
}
