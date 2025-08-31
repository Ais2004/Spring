package com.backnd.backnd.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PSX_PROFILES")
public class PSX_PROFILES {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer profile_id;

    @Lob
    @Column(name = "metatable_csv", columnDefinition = "LONGTEXT") // safer for large CSV
    private String metatable_csv;

    @Column(name = "scale_stringet_csv", nullable = true) // required
    private String scale_stringet_csv;

    // --- Constructors ---
    public PSX_PROFILES() {
    }

    public PSX_PROFILES(String metatable_csv, String scale_stringet_csv) {
        this.metatable_csv = metatable_csv;
        this.scale_stringet_csv = scale_stringet_csv;
    }

    // --- Getters and Setters ---
    public Integer getProfile_id() {
        return profile_id;
    }

    public void setProfile_id(Integer profile_id) {
        this.profile_id = profile_id;
    }

    public String getMetatable_csv() {
        return metatable_csv;
    }

    public void setMetatable_csv(String metatable_csv) {
        this.metatable_csv = metatable_csv;
    }

    public String getScale_stringet_csv() {
        return scale_stringet_csv;
    }

    public void setScale_stringet_csv(String scale_stringet_csv) {
        this.scale_stringet_csv = scale_stringet_csv;
    }
}
