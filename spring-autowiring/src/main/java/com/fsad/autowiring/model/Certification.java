package com.fsad.autowiring.model;

import org.springframework.stereotype.Component;

/**
 * Certification – Task 1
 * Marked with @Component so Spring detects and registers it as a bean
 * inside the IoC container during component scanning.
 */
@Component
public class Certification {

    private int    id;
    private String name;
    private String dateOfCompletion;

    // ─── Default constructor (required for Spring bean creation) ─────────────
    public Certification() {
        // Default values – can be overridden via setters or @Value
        this.id               = 101;
        this.name             = "AWS Certified Cloud Practitioner";
        this.dateOfCompletion = "2024-11-15";
    }

    // ─── Getters & Setters ────────────────────────────────────────────────────
    public int    getId()                          { return id;               }
    public void   setId(int id)                    { this.id = id;            }

    public String getName()                        { return name;             }
    public void   setName(String name)             { this.name = name;        }

    public String getDateOfCompletion()            { return dateOfCompletion; }
    public void   setDateOfCompletion(String date) { this.dateOfCompletion = date; }

    @Override
    public String toString() {
        return "\n    Certification {" +
               "\n      ID              : " + id               +
               "\n      Name            : " + name             +
               "\n      Date Completed  : " + dateOfCompletion +
               "\n    }";
    }
}
