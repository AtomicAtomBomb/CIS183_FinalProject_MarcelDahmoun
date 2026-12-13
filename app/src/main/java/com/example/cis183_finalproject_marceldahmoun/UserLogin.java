package com.example.cis183_finalproject_marceldahmoun;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserLogin extends AppCompatActivity
{
    Button btn_j_login;
    Button btn_j_registerAccount;
    TextView tv_j_login_email;
    TextView tv_j_login_password;
    EditText et_j_login_email;
    EditText et_j_login_password;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_user_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_j_login = findViewById(R.id.btn_v_login);
        btn_j_registerAccount = findViewById(R.id.btn_v_registerAccount);
        tv_j_login_email = findViewById(R.id.tv_v_login_email);
        tv_j_login_password = findViewById(R.id.tv_v_login_password);
        et_j_login_email = findViewById(R.id.et_v_login_email);
        et_j_login_password = findViewById(R.id.et_v_login_password);

        setButtonClickListeners();
    }

    @Override
    protected void onResume()
    {
        super.onResume();
    }

    private void setButtonClickListeners()
    {
        btn_j_registerAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(UserLogin.this, UserRegister.class));
            }
        });

        btn_j_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = et_j_login_email.getText().toString().trim();
                String password = et_j_login_password.getText().toString();

                if (email.isEmpty() || password.isEmpty())
                {
                    Toast.makeText(UserLogin.this,
                            "Please enter email and password",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                Database db = new Database(UserLogin.this);

                boolean result = db.checkUser(email, password);

                if (result) {
                    Toast.makeText(UserLogin.this,
                            "Login successful!",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(UserLogin.this, MainActivity.class);
                    intent.putExtra("USER_EMAIL", email);
                    startActivity(intent);
                }
                else {
                    Toast.makeText(UserLogin.this,
                            "Incorrect email or password",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}