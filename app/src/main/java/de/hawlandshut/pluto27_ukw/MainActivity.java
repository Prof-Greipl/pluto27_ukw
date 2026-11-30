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

import de.hawlandshut.pluto27_ukw.test.Testdata;

public class MainActivity extends AppCompatActivity {
    public static final String TAG = "xxx MainActivity";

    CustomAdapter mAdapter;
    RecyclerView mRecyclerView;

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
        mAdapter.mPostList = Testdata.createPostList(100);
        Log.d(TAG, "Size " + mAdapter.mPostList.size());
        mRecyclerView = (RecyclerView) findViewById( R.id.recycler_view);
        mRecyclerView.setLayoutManager( new LinearLayoutManager( this ));
        mRecyclerView.setAdapter( mAdapter );

        Log.d(TAG, "onCreate");
        Toast.makeText(getApplicationContext(), "App started.", Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        //Intent intent = new Intent(this, CreateAccountActivity.class);
        //startActivity(intent);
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
        if (item.getItemId() == R.id.menu_manage_account) {
            Toast.makeText(getApplicationContext(), "Manage Account", Toast.LENGTH_LONG).show();
        }

        if (item.getItemId() == R.id.menu_help) {
            Toast.makeText(getApplicationContext(), "Help", Toast.LENGTH_LONG).show();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }
}