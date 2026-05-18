package com.deploy.pertemuan11.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Profile;

@Entity
@Data
@Builder
@Table(name = "users")
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    private String id;
    private String username;;
    private String Password;
    @OneToOne(mappedBy = "users", cascade = CascadeType.ALL)
    private Profile profile;
}
