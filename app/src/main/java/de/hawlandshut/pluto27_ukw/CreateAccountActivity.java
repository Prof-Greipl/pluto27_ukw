package de.hawlandshut.pluto27_ukw;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class CreateAccountActivity extends AppCompatActivity implements View.OnClickListener {
    private static final String TAG = "xxx CreateAccountActivity";
    FirebaseAuth mAuth;

    private EditText mCreateAccountEmail;
    private EditText mCreateAccountPassword;
    private EditText mCreateAccountPassword2;
    private Button mCreateAccountButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mCreateAccountEmail = findViewById(R.id.createAccountEmail);
        mCreateAccountPassword = findViewById(R.id.createAccountPassword);
        mCreateAccountPassword2 = findViewById(R.id.createAccountPassword2);
        mCreateAccountButton = findViewById(R.id.createAccountButton);

        mCreateAccountButton.setOnClickListener(this);

        mAuth = FirebaseAuth.getInstance();

        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);

        // TODO: Remove later - only for testing
        mCreateAccountEmail.setText("fhgreipl@gmail.com");
        mCreateAccountPassword.setText("123456");
        mCreateAccountPassword2.setText("123456");
    }

    @Override
    public void onClick(View view) {
        int i = view.getId();
       if (i == R.id.createAccountButton) {
           doCreateAccount();
       }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int i =  item.getItemId() ;
        if (i == android.R.id.home){
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private void doCreateAccount() {
        String email = mCreateAccountEmail.getText().toString();
        String password = mCreateAccountPassword.getText().toString();
        String password2 = mCreateAccountPassword2.getText().toString();
        if (!password.equals(password2)) {
            Toast.makeText(getApplicationContext(), "Passwords do not match.", Toast.LENGTH_LONG).show();
            return;
        }
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(getApplicationContext(), "User created.", Toast.LENGTH_LONG).show();
                            finish();
                        }
                        else {
                            Toast.makeText(getApplicationContext(), "User creation failed.", Toast.LENGTH_LONG).show();
                            Log.d(TAG, "createUserWithEmail:failure", task.getException());
                        }
                    }
                });
    }
}