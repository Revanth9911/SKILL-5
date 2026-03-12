package com.fsad.autowiring.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Student – Task 2 & 3 & 4
 *
 * @Component  → Spring auto-detects and registers this class as a bean.
 * @Autowired  → Spring automatically injects the Certification bean.
 *
 * Three injection styles are shown below.
 * Uncomment the ONE you want to demonstrate; keep the others commented.
 *
 *   Style A – Field Injection      (simplest, commonly seen in labs)
 *   Style B – Setter Injection     (flexible, allows re-injection)
 *   Style C – Constructor Injection (recommended – promotes immutability)
 */
@Component
public class Student {

    private int           id;
    private String        name;
    private String        gender;

    // ══════════════════════════════════════════════════════════════════════════
    // STYLE A – Field Injection  ← ACTIVE (default for this demo)
    // ══════════════════════════════════════════════════════════════════════════
    @Autowired
    private Certification certification;

    // ── Default constructor (needed for Style A / B) ──────────────────────────
    public Student() {
        this.id     = 30781;
        this.name   = "Ch.Revanth Srivas";
        this.gender = "Male";
    }

    // ══════════════════════════════════════════════════════════════════════════
    // STYLE B – Setter Injection  ← uncomment to demo setter autowiring
    // ══════════════════════════════════════════════════════════════════════════
    /*
    private Certification certification;

    public Student() {
        this.id     = 30781;
        this.name   = "Ch.Revanth Srivas";
        this.gender = "Male";
    }

    @Autowired
    public void setCertification(Certification certification) {
        this.certification = certification;
    }
    */

    // ══════════════════════════════════════════════════════════════════════════
    // STYLE C – Constructor Injection  ← uncomment to demo constructor autowiring
    // ══════════════════════════════════════════════════════════════════════════
    /*
    private final Certification certification;

    @Autowired
    public Student(Certification certification) {
        this.id            = 1001;
        this.name          = "Arjun Sharma";
        this.gender        = "Male";
        this.certification = certification;
    }
    */

    // ─── Getters & Setters ────────────────────────────────────────────────────
    public int           getId()            { return id;            }
    public void          setId(int id)      { this.id = id;         }

    public String        getName()          { return name;          }
    public void          setName(String n)  { this.name = n;        }

    public String        getGender()        { return gender;        }
    public void          setGender(String g){ this.gender = g;      }

    public Certification getCertification() { return certification; }

    @Override
    public String toString() {
        return "╔══════════════════════════════════════════╗\n"  +
               "║         Student Information               ║\n"  +
               "╠══════════════════════════════════════════╣\n"  +
               "  ID      : " + id     + "\n"                    +
               "  Name    : " + name   + "\n"                    +
               "  Gender  : " + gender + "\n"                    +
               "  Certification : " + certification              +
               "\n╚══════════════════════════════════════════╝";
    }
}
