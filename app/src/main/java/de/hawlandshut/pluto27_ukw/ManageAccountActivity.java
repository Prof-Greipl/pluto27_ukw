package de.hawlandshut.pluto27_ukw;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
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
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ManageAccountActivity extends AppCompatActivity implements View.OnClickListener {
    private static final String TAG = "xxx ManageAccountActivity";

    FirebaseAuth mAuth;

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

        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);

        mAuth = FirebaseAuth.getInstance();

        if(mAuth.getCurrentUser() != null) {
            mTextViewEmail.setText("E-Mail : " + mAuth.getCurrentUser().getEmail());
            mTextViewIsVerified.setText("Verified : " + mAuth.getCurrentUser().isEmailVerified());
            mTextViewId.setText("User ID : " + mAuth.getCurrentUser().getUid());
        }
    }

    @Override
    public void onClick(View view) {
        int i = view.getId();
        if (i == R.id.manageAccountButtonSignOut) {
            mAuth.signOut();
            finish();
        }
        if (i == R.id.manageAccountButtonSendActivationMail) {
            doSendActivationMail();
        }

        if (i == R.id.manageAccountButtonDeleteAccount) {
            doDeleteAccount();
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

    private void doDeleteAccount() {
        FirebaseUser user = mAuth.getCurrentUser();
        if ( user == null) {
            Toast.makeText(getApplicationContext(), "User not logged in. Cannot delete  ", Toast.LENGTH_LONG).show();
        }
        else {
            user.delete().addOnCompleteListener(this, new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    if (task.isSuccessful() ){
                        Toast.makeText(getApplicationContext(), "User deleted.", Toast.LENGTH_LONG).show();
                        finish();
                    }
                    else {
                        Toast.makeText(getApplicationContext(), "User deletion failed.", Toast.LENGTH_LONG).show();
                        Log.d(TAG, "delete:failure", task.getException());
                    }
                }
            });
        }
    }

    private void doSendActivationMail() {
        FirebaseUser user = mAuth.getCurrentUser();
        if ( user == null) {
            Toast.makeText(getApplicationContext(), "User not logged in. Cannot send verification mail", Toast.LENGTH_LONG).show();
        }
        else {
            user.sendEmailVerification().addOnCompleteListener(this, new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    if (task.isSuccessful() ) {
                        Toast.makeText(getApplicationContext(), "Verification mail sent.", Toast.LENGTH_LONG).show();
                    }
                    else {
                        Toast.makeText(getApplicationContext(), "Verification mail send failed.", Toast.LENGTH_LONG).show();
                        Log.d(TAG, "sendEmailVerification:failure", task.getException());
                    }
                }
            });
        }
    }

    private void doSignOut() {
        Toast.makeText(getApplicationContext(), "Sign Out", Toast.LENGTH_LONG).show();
    }

}