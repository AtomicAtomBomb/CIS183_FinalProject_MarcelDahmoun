package com.example.cis183_finalproject_marceldahmoun;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;

import java.util.ArrayList;
import java.util.HashMap;

public class Database extends SQLiteOpenHelper
{
    private static final String database_name = "STB.db";
    private static final String games_table_name = "Games";
    private static final String users_table_name = "Users";

    public Database (Context c)
    {
        super(c, database_name, null, 12);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        db.execSQL("CREATE TABLE " + users_table_name + " (email TEXT primary key not null, fname varchar(50), lname varchar(50), password varchar(50));");
        db.execSQL("CREATE TABLE " + games_table_name + " (gameID integer primary key autoincrement not null, email varchar(50), score integer, FOREIGN KEY (email) REFERENCES " + users_table_name + " (email) ON UPDATE CASCADE);");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + games_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + users_table_name + ";");

        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db)
    {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    public String getUsersTableName()
    {
        return users_table_name;
    }

    public String getGamesTableName()
    {
        return games_table_name;
    }

    public boolean addUser(String email, String fname, String lname, String password)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("fname", fname);
        cv.put("lname", lname);
        cv.put("email", email);
        cv.put("password", password);

        long result = db.insert(users_table_name, null, cv);

        db.close();

        return result != -1;
    }

    public boolean checkUser(String email, String password)
    {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(users_table_name, new String[]{"email"}, "email = ? AND password = ?",
                new String[]{email, password}, null, null, null);

        boolean result = cursor.getCount() > 0;
        cursor.close();
        db.close();

        return result;
    }

    public long addGame(String email, int score)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("score", score);

        long gameID = db.insert(games_table_name, null, cv);

        db.close();

        return gameID;
    }

    public ArrayList<HashMap<String, String>> getAllScores(String sortOrder)
    {
        SQLiteDatabase db = this.getReadableDatabase();

        ArrayList<HashMap<String, String>> scoreList = new ArrayList<>();

        String query = "SELECT Games.gameID, Games.email, Users.fname, Games.score " + "FROM Games " +
                "INNER JOIN Users ON Games.email = Users.email " + "ORDER BY " + sortOrder;

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst())
        {
            do
            {
                HashMap<String, String> score = new HashMap<>();

                score.put("gameID", cursor.getString(0));
                score.put("email", cursor.getString(1));
                score.put("fname", cursor.getString(2));
                score.put("score", cursor.getString(3));

                scoreList.add(score);

            }
            while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return scoreList;

    }

    public Cursor getEmail(String email)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + users_table_name + " WHERE email = ?", new String[]{email});
    }

    public boolean deleteUser(String email)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(games_table_name, "email = ?", new String[]{email});

        int result = db.delete(users_table_name, "email = ?", new String[]{email});

        db.close();

        return result > 0;
    }

    public boolean updateUser(String oldEmail, String newEmail, String fname, String lname, String password)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put("fname", fname);
        cv.put("lname", lname);
        cv.put("email", newEmail);
        cv.put("password", password);

        int result = db.update(users_table_name, cv, "email = ?", new String[]{oldEmail});

        db.close();

        return result > 0;
    }
}
