package com.example.project;


public class Time{
    //PRIVATE INSTANCE VARIABLES HERE
    private int hour = 0;
    private int minute = 0; 
    private int seconds = 0;
    //CONSTRUCTOR HERE 
    //constructure should take in 3 parameters (int hour, int minute, int seconds)
    Time(int hour, int minute, int seconds) {
        this.hour = hour;
        this.minute = minute;
        this.seconds = seconds;
    }

    //GETTERS 
    public int getHour() {
        return hour;
    }
    public int getMinute() {
        return minute;
    }
    public int getSeconds() {
        return seconds;
    }

    public String info(){
        String temp = "";
        if (hour < 10) {
            temp = temp + "0" + hour + ":";
        } else {
            temp += hour + ":";
        }
        if (minute < 10) {
            temp = temp + "0" + minute + ":";
        } else {
            temp += minute + ":";
        }
        if (seconds < 10) {
            temp = temp + "0" + seconds;
        } else {
            temp += seconds;
        }
        return temp;
    }


    public void tick(){
        seconds++;
        if (seconds == 60) {
            minute++;
            seconds = 0;
        }
        if (minute == 60) {
            minute = 0;
            seconds = 0;
            hour++;
        }
        if (hour == 24) {
            minute = 0;
            seconds = 0;
            hour = 0;
        }
        
    }


    public void add(Time time2){
        hour = hour + time2.getHour();
        minute = minute + time2.getMinute();
        seconds = seconds + time2.getSeconds();
        if (seconds >= 60) {
            seconds = seconds % 60;
            minute++;
        }
        if (minute >= 60) {
            minute = minute % 60;
            hour++;
        }
        if (hour >= 24) {
            hour = hour % 24;
        }
    }
}

