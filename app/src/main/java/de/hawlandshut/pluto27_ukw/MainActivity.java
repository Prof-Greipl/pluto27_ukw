package de.hawlandshut.pluto27_ukw;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import de.hawlandshut.pluto27_ukw.test.Testdata;

public class MainActivity extends AppCompatActivity {
    public static final String TAG = "xxx MainActivity";

    // TODO: Only for testing - remove later
    private static final String TEST_MAIL = "fhgreipl@gmail.com";
    private static final String TEST_PASSWORD ="123456";

    CustomAdapter mAdapter;
    RecyclerView mRecyclerView;

    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this ) ;
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Manage the adapter with testdata
        mAdapter = new CustomAdapter();

        // Create Testdata and add it to the adapter
        mAdapter.mPostList = Testdata.createPostList(2);
        Log.d(TAG, "Size " + mAdapter.mPostList.size());
        mRecyclerView = (RecyclerView) findViewById( R.id.recycler_view);
        mRecyclerView.setLayoutManager( new LinearLayoutManager( this ));
        mRecyclerView.setAdapter( mAdapter );

        mAuth = FirebaseAuth.getInstance();

        Log.d(TAG, "onCreate");
        Toast.makeText(getApplicationContext(), "App started.", Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (mAuth.getCurrentUser() == null) {
            Intent intent = new Intent(this, SignInActivity.class);
            startActivity(intent);
        }
        Log.d(TAG, "onStart");
    }

    // Erzeugen des Menüs oben rechts (mit den drei Punkten)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflator = getMenuInflater();
        inflator.inflate(R.menu.menu_main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_test_auth) {
            FirebaseUser user = mAuth.getCurrentUser();
            if (user == null) {
                Toast.makeText(getApplicationContext(), "User not logged in.", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(getApplicationContext(), "User logged in "
                        + user.getEmail() + " (" + user.isEmailVerified() +")" ,
                        Toast.LENGTH_LONG).show();
            }
        }

        if (item.getItemId() == R.id.menu_create_user) {
            mAuth.createUserWithEmailAndPassword(TEST_MAIL, TEST_PASSWORD)
                    .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(getApplicationContext(), "User created.", Toast.LENGTH_LONG).show();
                            }
                            else {
                                Toast.makeText(getApplicationContext(), "User creation failed.", Toast.LENGTH_LONG).show();
                                Log.d(TAG, "createUserWithEmail:failure", task.getException());
                            }
                        }
                    });
        }

        if (item.getItemId() == R.id.menu_sign_in) {
            mAuth.signInWithEmailAndPassword(TEST_MAIL, TEST_PASSWORD)
                    .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(getApplicationContext(), "User signed in.", Toast.LENGTH_LONG).show();
                            }
                            else {
                                Toast.makeText(getApplicationContext(), "User sign in failed.", Toast.LENGTH_LONG).show();
                                Log.d(TAG, "signInWithEmail:failure", task.getException());
                            }
                        }
                    });
        }

        if (item.getItemId() == R.id.menu_delete) {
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
                        }
                        else {
                            Toast.makeText(getApplicationContext(), "User deletion failed.", Toast.LENGTH_LONG).show();
                            Log.d(TAG, "delete:failure", task.getException());
                        }
                    }
                });
            }
        }

        if (item.getItemId() == R.id.menu_verification_mail){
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

        if (item.getItemId() == R.id.menu_password_reset_email){
            mAuth.sendPasswordResetEmail(TEST_MAIL)
                    .addOnCompleteListener(this, new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful() ) {
                                Toast.makeText(getApplicationContext(), "Password reset mail sent.", Toast.LENGTH_LONG).show();
                            }
                            else {
                                Toast.makeText(getApplicationContext(), "Password reset mail send failed.", Toast.LENGTH_LONG).show();
                                Log.d(TAG, "sendPasswordResetEmail:failure", task.getException());
                            }
                        }
                    });

        }

        if (item.getItemId() ==R.id.menu_sign_out){
            mAuth.signOut();
            Toast.makeText(getApplicationContext(), "Signed out.", Toast.LENGTH_LONG).show();
        }

        if (item.getItemId() == R.id.menu_manage_account) {
            Intent intent = new Intent(this, ManageAccountActivity.class);
            startActivity(intent);
        }

        if (item.getItemId() == R.id.menu_post) {
            Intent intent = new Intent(this, PostActivity.class);
            startActivity(intent);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }
}