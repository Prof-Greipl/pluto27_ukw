package de.hawlandshut.pluto27_ukw;

import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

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
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class PostActivity extends AppCompatActivity
implements View.OnClickListener {

    public static final String TAG = "xxx MainActivity";

    FirebaseAuth mAuth;
    FirebaseFirestore mDB;

    EditText mPostTitle;
    EditText mPostBody;
    Button mPostButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_post);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mPostTitle = findViewById(R.id.post_title);
        mPostBody = findViewById(R.id.post_body);
        mPostButton = findViewById(R.id.post_button_post);

        mPostButton.setOnClickListener(this);

        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);

        mAuth = FirebaseAuth.getInstance();
        mDB = FirebaseFirestore.getInstance();
    }

    @Override
    public void onClick(View view) {
        String title = mPostTitle.getText().toString();
        String body = mPostBody.getText().toString();

        FirebaseUser user = mAuth.getCurrentUser();
        if (user == null) {
            this.finish(); // This should never happen
        }

        Map<String, Object> postMap = new HashMap<>();
        postMap.put("uid", user.getUid());
        postMap.put("email", user.getEmail());
        postMap.put("title", mPostTitle.getText().toString());
        postMap.put("body", mPostBody.getText().toString());
        postMap.put("createdAt", FieldValue.serverTimestamp());

        mDB.collection("posts")
                .add(postMap)
                .addOnCompleteListener(this,
                        new OnCompleteListener<DocumentReference>() {
                            @Override
                            public void onComplete(@NonNull Task<DocumentReference> task) {
                                if (task.isSuccessful()) {
                                    DocumentReference ref = task.getResult();
                                    Log.d(TAG, "DocumentSnapshot added with ID: "
                                            + ref.getId());
                                } else {
                                    Log.d(TAG, "Failed : "
                                            + task.getException().getMessage().toString());
                                }
                            }
                        });
        }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int i = item.getItemId();
        if (i == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
