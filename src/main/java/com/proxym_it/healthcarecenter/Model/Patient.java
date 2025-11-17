package com.proxym_it.healthcarecenter.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.proxym_it.healthcarecenter.Util.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Entity
@Builder
@Data @AllArgsConstructor @NoArgsConstructor
public class Patient implements UserDetails {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(unique = true, nullable = false)
    private String phoneNum;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/mm/yyyy")
    private Date dateB;
    @JsonIgnore
    private String password;
    private String gender;
    @Enumerated(EnumType.STRING)
    private Role role;
    @Lob
    @Column(name = "profile_pic", columnDefinition = "MEDIUMBLOB")
    private byte[] profilePic;
    @JsonIgnore
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }
@JsonIgnore
    @Override
    public String getUsername() {
        return fullName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }

    public void setProfilePic(MultipartFile profilePic) throws IOException {
        this.profilePic = profilePic.getBytes();
    }
    @JsonIgnore
    public String getProfilePicAsBase64() {
        if (this.profilePic != null) {
            return Base64.getEncoder().encodeToString(this.profilePic);
        }
        return null; // Or return a default image string
    }
}
