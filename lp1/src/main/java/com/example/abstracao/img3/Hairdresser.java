package com.example.abstracao.img3;

public class Hairdresser {
    String name;
    String salonName;
    int experienceYears;

    public Hairdresser() {
    }

    public Hairdresser(String name, String salonName, int experienceYears) {
        this.name = name;
        this.salonName = salonName;
        this.experienceYears = experienceYears;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSalonName() {
        return salonName;
    }

    public void setSalonName(String salonName) {
        this.salonName = salonName;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String cutHair() {
        return this.name + " is cutting hair at " + this.salonName + "...";
    }

    public String greetClient(Client client) {
        return "Welcome to " + this.salonName + ", " + client.getName() + "!";
    }

    public String offerAdvice() {
        return this.name + " is offering advice on hair care...";
    }
}
