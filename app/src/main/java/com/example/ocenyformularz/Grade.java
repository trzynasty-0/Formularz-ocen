package com.example.ocenyformularz;

public class Grade {
    private int grade;
    private Boolean toAvg;
    private int weight;
    private String category;

    public Grade(int grade, String category, Boolean toAvg, int weight) {
        this.grade = grade;
        this.category = category;
        this.toAvg = toAvg;
        this.weight = weight;
    }


    @Override
    public String toString() {
        return  "Ocena: " + grade + ",\nczy do średniej: " + toAvg + ",\nwaga: " + weight + ", \nkategoria: " + category;
    }
}

