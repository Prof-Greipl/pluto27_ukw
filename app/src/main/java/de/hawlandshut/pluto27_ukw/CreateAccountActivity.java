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

public class CreateAccountActivity extends AppCompatActivity implements View.OnClickListener {
    private static final String TAG = "xxx CreateAccountActivity";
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
    }

    @Override
    public void onClick(View view) {
        int i = view.getId();
       if (i == R.id.createAccountButton) {
           doCreateAccount();
       }
    }

    private void doCreateAccount() {
        Toast.makeText(getApplicationContext(), "Create Account", Toast.LENGTH_LONG).show();
    }
}