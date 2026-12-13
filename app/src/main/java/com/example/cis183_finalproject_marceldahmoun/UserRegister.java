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

public class UserRegister extends AppCompatActivity
{
    Button btn_j_back;
    Button btn_j_createAccount;
    TextView tv_j_reg_email;
    TextView tv_j_reg_fname;
    TextView tv_j_reg_lname;
    TextView tv_j_reg_password;
    EditText et_j_reg_email;
    EditText et_j_reg_fname;
    EditText et_j_reg_lname;
    EditText et_j_reg_password;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_user_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btn_j_back = findViewById(R.id.btn_v_back);
        btn_j_createAccount = findViewById(R.id.btn_v_createAccount);
        tv_j_reg_email = findViewById(R.id.tv_v_register_email);
        tv_j_reg_fname = findViewById(R.id.tv_v_register_fname);
        tv_j_reg_lname = findViewById(R.id.tv_v_register_lname);
        tv_j_reg_password = findViewById(R.id.tv_v_register_password);
        et_j_reg_email = findViewById(R.id.et_v_register_email);
        et_j_reg_fname = findViewById(R.id.et_v_register_fname);
        et_j_reg_lname = findViewById(R.id.et_v_register_lname);
        et_j_reg_password = findViewById(R.id.et_v_register_password);

        Database db = new Database(UserRegister.this);
        setButtonClickListeners();
    }

    private void setButtonClickListeners()
    {
        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(UserRegister.this, UserLogin.class));
            }
        });

        btn_j_createAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fname = et_j_reg_fname.getText().toString();
                String lname = et_j_reg_lname.getText().toString();
                String email = et_j_reg_email.getText().toString();
                String password = et_j_reg_password.getText().toString();

                if (fname.isEmpty() || lname.isEmpty() || email.isEmpty() || password.isEmpty())
                {
                    Toast.makeText(UserRegister.this, "Please fill out all fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                Database db = new Database(UserRegister.this);
                db.addUser(email, fname, lname, password);

                finish();
                db.close();
            }
        });
    }
}