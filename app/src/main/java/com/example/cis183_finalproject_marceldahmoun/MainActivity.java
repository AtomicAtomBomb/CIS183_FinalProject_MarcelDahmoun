package com.example.cis183_finalproject_marceldahmoun;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity
{

    //======================
    //Marcel Dahmoun
    //Shut The box program
    //======================

    Button btn_j_option1;
    Button btn_j_option2;
    Button btn_j_option3;
    Button btn_j_option4;
    Button btn_j_option5;
    Button btn_j_option6;
    Button btn_j_option7;
    Button btn_j_option8;
    Button btn_j_option9;
    Button btn_j_rollDice;
    Button btn_j_playAgain;
    Button btn_j_HighScores;
    Button btn_j_viewInfo;

    List<Button> playerButtons;
    TextView tv_j_playerScore;
    TextView tv_j_gameStatus;
    ImageView iv_j_dice1;
    ImageView iv_j_dice2;
    String playerEmail;
    boolean gameSaved = false;

    int playerPoints = 1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9;
    int dice1, dice2, diceSum; //dice value and sum of both dice

    List<Integer> combinations; //all available combinations of digits for the rolled dice

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        playerEmail = getIntent().getStringExtra("USER_EMAIL");

        btn_j_option1 = findViewById(R.id.btn_v_dice_1);
        btn_j_option2 = findViewById(R.id.btn_v_dice_2);
        btn_j_option3 = findViewById(R.id.btn_v_dice_3);
        btn_j_option4 = findViewById(R.id.btn_v_dice_4);
        btn_j_option5 = findViewById(R.id.btn_v_dice_5);
        btn_j_option6 = findViewById(R.id.btn_v_dice_6);
        btn_j_option7 = findViewById(R.id.btn_v_dice_7);
        btn_j_option8 = findViewById(R.id.btn_v_dice_8);
        btn_j_option9 = findViewById(R.id.btn_v_dice_9);
        btn_j_rollDice = findViewById(R.id.btn_v_roll);
        btn_j_playAgain = findViewById(R.id.btn_v_playAgain);
        btn_j_HighScores = findViewById(R.id.btn_v_highScores);
        btn_j_viewInfo = findViewById(R.id.btn_v_viewInfo);

        btn_j_option1.setTag("1");
        btn_j_option2.setTag("2");
        btn_j_option3.setTag("3");
        btn_j_option4.setTag("4");
        btn_j_option5.setTag("5");
        btn_j_option6.setTag("6");
        btn_j_option7.setTag("7");
        btn_j_option8.setTag("8");
        btn_j_option9.setTag("9");

        playerButtons = new ArrayList<>();
        playerButtons.add(btn_j_option1);
        playerButtons.add(btn_j_option2);
        playerButtons.add(btn_j_option3);
        playerButtons.add(btn_j_option4);
        playerButtons.add(btn_j_option5);
        playerButtons.add(btn_j_option6);
        playerButtons.add(btn_j_option7);
        playerButtons.add(btn_j_option8);
        playerButtons.add(btn_j_option9);

        tv_j_playerScore = findViewById(R.id.player_points);
        tv_j_gameStatus = findViewById(R.id.game_status);

        iv_j_dice1 = findViewById(R.id.iv_dice1);
        iv_j_dice2 = findViewById(R.id.iv_dice2);

        combinations = new ArrayList<>();

        setButtonClickListeners();

        //disable player buttons
        for (Button button : playerButtons)
        {
            button.setEnabled(false);
        }

        btn_j_playAgain.setEnabled(false);

        //click listeners
        for (Button button : playerButtons)
        {
            button.setOnClickListener(new View.OnClickListener()
            {
                @Override
                public void onClick(View v)
                {
                    //remove the tile
                    v.setVisibility(View.INVISIBLE);

                    //disable all tiles
                    for (Button button : playerButtons)
                    {
                        button.setEnabled(false);
                    }

                    //remove the tile value from the player points and from the current dice sum
                    diceSum = diceSum - Integer.parseInt(v.getTag().toString());
                    playerPoints = playerPoints - Integer.parseInt(v.getTag().toString());
                    tv_j_playerScore.setText("" + playerPoints);

                    //Calculate the remaining tiles
                    calculateTiles(diceSum, playerButtons);

                    if (playerPoints == 0)
                    {
                        tv_j_playerScore.setText("" + playerPoints);
                        tv_j_gameStatus.setText("You Win! Shut the Box!");

                        iv_j_dice1.setVisibility(View.GONE);
                        iv_j_dice2.setVisibility(View.GONE);

                        btn_j_rollDice.setEnabled(false);
                        btn_j_playAgain.setEnabled(true);
                        saveGame();
                    }
                    else if (diceSum == 0)
                    {
                        //player has completed their current roll
                        iv_j_dice1.setVisibility(View.GONE);
                        iv_j_dice2.setVisibility(View.GONE);

                        //allow player to roll again
                        btn_j_rollDice.setEnabled(true);
                    }
                    else
                    {
                        checkPlayerEnd();
                    }
                }
            });
        }

        //dice listeners
        btn_j_rollDice.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                btn_j_rollDice.setEnabled(false);

                //show dice
                Random random = new Random();
                dice1 = random.nextInt(6) + 1;
                dice2 = random.nextInt(6) + 1;
                diceSum = dice1 + dice2;
                iv_j_dice1.setVisibility(View.VISIBLE);
                iv_j_dice2.setVisibility(View.VISIBLE);
                setDiceImages(dice1, iv_j_dice1);
                setDiceImages(dice2, iv_j_dice2);

                //calculate the tiles
                calculateTiles(diceSum, playerButtons);

                //check if game is over
                checkPlayerEnd();
            }
        });
    }

    //set dice images when rolled
    private void setDiceImages(int number, ImageView imageView)
    {
        switch (number)
        {
            case 1:
                imageView.setImageResource(R.drawable.dice1);
                break;
            case 2:
                imageView.setImageResource(R.drawable.dice2);
                break;
            case 3:
                imageView.setImageResource(R.drawable.dice3);
                break;
            case 4:
                imageView.setImageResource(R.drawable.dice4);
                break;
            case 5:
                imageView.setImageResource(R.drawable.dice5);
                break;
            case 6:
                imageView.setImageResource(R.drawable.dice6);
                break;
        }
    }

    //show available numbers for the rolled dice
    private void showDigits(ArrayList<Integer> numbers, int target, ArrayList<Integer> partial)
    {
        int s = 0;
        for (int x : partial)
        {
            s += x;
        }

        if (s == target)
        {
            for (int num : partial)
            {
                if (!combinations.contains(num))
                {
                    combinations.add(num);
                }
            }
        }

        if (s >= target)
        {
            return;
        }

        for (int i = 0; i < numbers.size(); i++)
        {
            ArrayList<Integer> remaining = new ArrayList<>();
            int n = numbers.get(i);

            for (int j = i + 1; j < numbers.size(); j++)
            {
                remaining.add(numbers.get(j));
            }
            ArrayList<Integer> partial_rec = new ArrayList<>(partial);
            partial_rec.add(n);
            showDigits(remaining, target, partial_rec);
        }
    }

    private void showNumbers(ArrayList<Integer> numbers, int target)
    {
        combinations.clear();
        showDigits(numbers, target, new ArrayList<Integer>());
    }

    private void calculateTiles(int number, List<Button> buttons)
    {
        //save available tiles
        ArrayList<Integer> numbers = new ArrayList<>();

        for(Button button:buttons)
        {
            if (button.getVisibility() == View.VISIBLE)
            {
                numbers.add(Integer.parseInt(button.getTag().toString()));
            }
        }

        //Calculate
        showNumbers(numbers, number);

        //enable the available tiles
        for (int num : combinations)
        {
            buttons.get(num - 1).setEnabled(true);
        }
    }

    //check if player is over
    private void checkPlayerEnd()
    {
        boolean playerTurn = true;
        for (Button button:playerButtons)
        {
            if (button.isEnabled())
            {
                playerTurn = false;
            }
        }

        //end game if turn over
        if(playerTurn)
        {
            tv_j_playerScore.setText("" + playerPoints);
            tv_j_gameStatus.setText("Game Over");

            btn_j_rollDice.setEnabled(false);
            btn_j_playAgain.setEnabled(true);

            saveGame();
        }
    }

    private void setButtonClickListeners()
    {
        btn_j_playAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGame();
            }
        });

        btn_j_HighScores.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, HighScores.class));
            }
        });

        btn_j_viewInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = playerEmail;
                Intent intent = new Intent(MainActivity.this, UserInfo.class);
                intent.putExtra("email", email);
                startActivity(intent);
            }
        });
    }

    private void resetGame()
    {
        // Reset player score
        playerPoints = 45;
        tv_j_playerScore.setText("" + playerPoints);

        // Reset dice values
        dice1 = 0;
        dice2 = 0;
        diceSum = 0;

        // Reset all nine tiles
        for (Button button : playerButtons)
        {
            button.setVisibility(View.VISIBLE);
            button.setEnabled(false);
        }

        // Reset dice images
        iv_j_dice1.setVisibility(View.GONE);
        iv_j_dice2.setVisibility(View.GONE);

        // Reset game status
        tv_j_gameStatus.setText("Roll the dice!");

        // Enable rolling
        btn_j_rollDice.setEnabled(true);

        // Clear combinations
        combinations.clear();

        btn_j_playAgain.setEnabled(false);

        gameSaved = false;
    }

    private void saveGame()
    {
        if (gameSaved)
        {
            return;
        }

        Database db = new Database(MainActivity.this);

        long gameID = db.addGame(playerEmail, playerPoints);

        if (gameID != -1)
        {
            gameSaved = true;

            Toast.makeText(MainActivity.this,
                    "Game saved! Game ID: " + gameID,
                    Toast.LENGTH_SHORT).show();
        }
        else
        {
            Toast.makeText(MainActivity.this,
                    "Could not save game.",
                    Toast.LENGTH_SHORT).show();
        }
    }
}