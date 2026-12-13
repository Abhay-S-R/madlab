package com.example.prg5prog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Signin extends AppCompatActivity {
    EditText eusername, epwd;
    Button login;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        eusername = findViewById(R.id.username);
        epwd = findViewById(R.id.password);
        login = findViewById(R.id.login);

        String regemail = getIntent().getStringExtra("email");
        String regpwd = getIntent().getStringExtra("userpwd");

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newemail = eusername.getText().toString().trim();
                String newpwd = epwd.getText().toString();

                if (newemail.equals(regemail) && newpwd.equals(regpwd)) {
                    Toast.makeText(Signin.this, "Login Successful", Toast.LENGTH_LONG).show();
                    eusername.setText("");
                    epwd.setText("");
                    Intent intent = new Intent(Signin.this, Welcome.class);
                    startActivity(intent);
                } else {
                    count++;
                    if (count == 3) {
                        login.setEnabled(false);
                        Toast.makeText(Signin.this, "Login Failed 3 - Account Locked", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(Signin.this, "Login Failed " + count, Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }
}
