package com.example.cis183_finalproject_marceldahmoun;

import java.util.Date;

public class Games
{
    private int gameID;
    private int score;
    private Date datePlayed;

    public Games()
    {

    }

    public Games(int g, int s, Date d)
    {
        gameID = g;
        score = s;
        datePlayed = d;
    }

    //Getters/Setters

    public int getGameID() {
        return gameID;
    }

    public void setGameID(int gameID) {
        this.gameID = gameID;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public Date getDatePlayed() {
        return datePlayed;
    }

    public void setDatePlayed(Date datePlayed) {
        this.datePlayed = datePlayed;
    }
}
