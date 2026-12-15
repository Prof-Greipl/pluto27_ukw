package de.hawlandshut.pluto27_ukw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class SignInActivity extends AppCompatActivity implements View.OnClickListener {
    public static final String TAG = "xxx SignInActivity";

    FirebaseAuth mAuth;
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

        mAuth = FirebaseAuth.getInstance();

        // TODO: Only for testing - remove later
        signInEmailAddress.setText("fhgreipl@gmail.com");
        signInPassword.setText("123456");
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (mAuth.getCurrentUser() != null) {
            finish();
        }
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
            Intent intent = new Intent(this, CreateAccountActivity.class);
            startActivity(intent);
        }
    }

    private void doResetPassword() {
        Toast.makeText(getApplicationContext(), "Reset Password", Toast.LENGTH_LONG).show();
    }

    private void doSignIn() {
        String email;
        String password;
        email = signInEmailAddress.getText().toString();
        password = signInPassword.getText().toString();

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(getApplicationContext(), "User signed in.", Toast.LENGTH_LONG).show();
                            finish();
                        }
                        else {
                            Toast.makeText(getApplicationContext(), "User sign in failed.", Toast.LENGTH_LONG).show();
                            Log.d(TAG, "signInWithEmail:failure", task.getException());
                        }
                    }
                });
    }
}