package de.hawlandshut.pluto27_ukw;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SignInActivity extends AppCompatActivity implements View.OnClickListener {

    // 3a) Declare UT Variables
    private EditText signInEmailAddress;
    private EditText signInPassword;
    private Button signInSignInButton;
    private Button signInResetPasswordButton;
    private Button signInCreateAccountButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_in);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // 3b) Initialize UT Variables
        signInEmailAddress = findViewById(R.id.signInEmailAddress);
        signInPassword = findViewById(R.id.signInPassword);
        signInSignInButton = findViewById(R.id.signInSigInButton);
        signInResetPasswordButton = findViewById(R.id.signInResetPasswordButton);
        signInCreateAccountButton = findViewById(R.id.signInCreateAccountButton);

        // 3c) Set Listener
        signInSignInButton.setOnClickListener(this);
        signInResetPasswordButton.setOnClickListener(this);
        signInCreateAccountButton.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int i = view.getId();
        if (i==R.id.signInSigInButton){
            doSignIn();
        }
        if (i==R.id.signInResetPasswordButton){
            doResetPassword();
        }
        if (i==R.id.signInCreateAccountButton){
            doCreateAccount();
        }
    }

    private void doCreateAccount() {
        Toast.makeText(getApplicationContext(), "Create Account", Toast.LENGTH_LONG).show();
    }

    private void doResetPassword() {
        Toast.makeText(getApplicationContext(), "Reset Password", Toast.LENGTH_LONG).show();
    }

    private void doSignIn() {
        Toast.makeText(getApplicationContext(), "Sign In", Toast.LENGTH_LONG).show();
    }
}