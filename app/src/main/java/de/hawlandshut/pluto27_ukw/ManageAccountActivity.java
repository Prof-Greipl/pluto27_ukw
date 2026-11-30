package de.hawlandshut.pluto27_ukw;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ManageAccountActivity extends AppCompatActivity implements View.OnClickListener {
    private static final String TAG = "xxx ManageAccountActivity";

    private TextView mTextViewEmail;
    private TextView mTextViewIsVerified;
    private TextView mTextViewId;
    private Button mManageAccountButtonSignOut;
    private Button mManageAccountButtonSendActivationMail;
    private EditText mManageAccountPassword;
    private Button mManageAccountButtonDeleteAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_account);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mTextViewEmail = findViewById(R.id.manageAccountEmail);
        mTextViewIsVerified = findViewById(R.id.manageAccountIsVerified);
        mTextViewId = findViewById(R.id.manageAccountId);
        mManageAccountButtonSignOut = findViewById(R.id.manageAccountButtonSignOut);
        mManageAccountButtonSendActivationMail = findViewById(R.id.manageAccountButtonSendActivationMail);
        mManageAccountPassword = findViewById(R.id.manageAccountPassword);
        mManageAccountButtonDeleteAccount = findViewById(R.id.manageAccountButtonDeleteAccount);

        mManageAccountButtonSignOut.setOnClickListener(this);
        mManageAccountButtonSendActivationMail.setOnClickListener(this);
        mManageAccountButtonDeleteAccount.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        int i = view.getId();
        if (i == R.id.manageAccountButtonSignOut) {
            doSignOut();
        }
        if (i == R.id.manageAccountButtonSendActivationMail) {
            doSendActivationMail();
        }

        if (i == R.id.manageAccountButtonDeleteAccount) {
            doDeleteAccount();
        }
    }

    private void doDeleteAccount() {
        Toast.makeText(getApplicationContext(), "Delete Account", Toast.LENGTH_LONG).show();
    }

    private void doSendActivationMail() {
        Toast.makeText(getApplicationContext(), "Send Activation Mail", Toast.LENGTH_LONG).show();
    }

    private void doSignOut() {
        Toast.makeText(getApplicationContext(), "Sign Out", Toast.LENGTH_LONG).show();
    }

}