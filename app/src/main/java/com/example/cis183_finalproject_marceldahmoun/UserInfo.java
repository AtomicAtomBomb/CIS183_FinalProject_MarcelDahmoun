package com.example.cis183_finalproject_marceldahmoun;

import android.content.Intent;
import android.database.Cursor;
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

public class UserInfo extends AppCompatActivity
{
    TextView tv_j_info_email;
    TextView tv_j_info_fname;
    TextView tv_j_info_lname;
    TextView tv_j_info_password;
    EditText et_j_info_email;
    EditText et_j_info_fname;
    EditText et_j_info_lname;
    EditText et_j_info_password;
    Button btn_j_info_back;
    Button btn_j_info_deleteUser;
    Button btn_j_info_updateInfo;
    String originalEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_user_info);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) ->
        {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tv_j_info_email = findViewById(R.id.tv_v_info_email);
        tv_j_info_fname = findViewById(R.id.tv_v_info_fname);
        tv_j_info_lname = findViewById(R.id.tv_v_info_lname);
        tv_j_info_password = findViewById(R.id.tv_v_info_password);
        et_j_info_email = findViewById(R.id.et_v_info_email);
        et_j_info_fname = findViewById(R.id.et_v_info_fname);
        et_j_info_lname = findViewById(R.id.et_v_info_lname);
        et_j_info_password = findViewById(R.id.et_v_info_password);
        btn_j_info_back = findViewById(R.id.btn_v_info_back);
        btn_j_info_deleteUser = findViewById(R.id.btn_v_deleteAccount);
        btn_j_info_updateInfo = findViewById(R.id.btn_v_updateInfo);

        loadUserInfo();
        setButtonClickListeners();
        updateUserListener();
    }

    private void loadUserInfo()
    {
        originalEmail = getIntent().getStringExtra("email");

        Database db = new Database(this);

        Cursor cursor = db.getEmail(originalEmail);

        if (cursor.moveToFirst())
        {
            et_j_info_email.setText(cursor.getString(0));
            et_j_info_fname.setText(cursor.getString(1));
            et_j_info_lname.setText(cursor.getString(2));
            et_j_info_password.setText(cursor.getString(3));
        }

        cursor.close();
        db.close();
    }

    private void setButtonClickListeners()
    {
        btn_j_info_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btn_j_info_deleteUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Database db = new Database(UserInfo.this);
                boolean success = db.deleteUser(originalEmail);
                db.close();

                if (success)
                {
                    Toast.makeText(UserInfo.this, "User deleted!", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(UserInfo.this, UserLogin.class));
                    finish();
                }
                else
                {
                    Toast.makeText(UserInfo.this, "Unable to delete student.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void updateUserListener()
    {
        btn_j_info_updateInfo.setOnClickListener(v ->
        {
            String fname = et_j_info_fname.getText().toString().trim();
            String lname = et_j_info_lname.getText().toString().trim();
            String email = et_j_info_email.getText().toString().trim();
            String password = et_j_info_password.getText().toString().trim();

            if (fname.isEmpty() || lname.isEmpty() || email.isEmpty() || password.isEmpty())
            {
                Toast.makeText(this, "Fill in all fields", Toast.LENGTH_SHORT).show();return;
            }

            Database db = new Database(this);

            boolean success = db.updateUser(originalEmail, email, fname, lname, password);

            if (success)
            {
                Toast.makeText(this, "User updated!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(UserInfo.this, UserLogin.class));
                finish();
            }
            else
            {
                Toast.makeText(this, "Unable to update User", Toast.LENGTH_SHORT).show();
            }

            db.close();
        });
    }
}