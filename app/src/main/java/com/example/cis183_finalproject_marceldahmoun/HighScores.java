package com.example.cis183_finalproject_marceldahmoun;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.SimpleAdapter;
import java.util.ArrayList;
import java.util.HashMap;

public class HighScores extends AppCompatActivity
{
    Button btn_j_sortHighest;
    Button btn_j_sortLowest;
    Button btn_j_score_back;
    ListView lv_j_scoreList;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_high_scores);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_j_sortHighest = findViewById(R.id.btn_v_sortHighest);
        btn_j_sortLowest = findViewById(R.id.btn_v_sortLowest);
        btn_j_score_back = findViewById(R.id.btn_v_score_back);
        lv_j_scoreList = findViewById(R.id.lv_v_scoreList);

        displayScores("Games.gameID DESC");
        setButtonClickListeners();
    }


    private void setButtonClickListeners()
    {
        btn_j_score_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btn_j_sortHighest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayScores("Games.score DESC");
            }
        });

        btn_j_sortLowest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                displayScores("Games.score ASC");
            }
        });
    }

    private void displayScores(String sortOrder)
    {
        Database db = new Database(HighScores.this);

        ArrayList<HashMap<String, String>> scores = db.getAllScores(sortOrder);

        String[] from = {"gameID", "email", "fname", "score"};

        int[] to = {R.id.tv_gameID, R.id.tv_email, R.id.tv_fname, R.id.tv_score};

        SimpleAdapter adapter = new SimpleAdapter(HighScores.this, scores, R.layout.scorelistlayout, from, to);
        lv_j_scoreList.setAdapter(adapter);
    }
}