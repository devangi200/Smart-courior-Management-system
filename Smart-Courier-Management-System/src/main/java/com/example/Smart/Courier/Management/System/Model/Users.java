package com.example.Smart.Courier.Management.System.Model;

import com.example.Smart.Courier.Management.System.Enum.Role;
import jakarta.persistence.*;


@Entity
@Table(name ="user_tb")
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private int userId;
    @Column(name="user_name")
    private String userName;
    @Column(name="password")
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;

//    @OneToMany(mappedBy = "agent")
//    private List<DeliveryAssignments> assignments;


    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
