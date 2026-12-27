package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private boolean sortByNameAsc = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerViewVersions);
        Button btnSort = findViewById(R.id.btnSort);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        versionList = getAndroidVersions();

        adapter = new AndroidVersionAdapter(versionList, item -> {
            String message = "You selected: " + item.getCodeName() + " (" + item.getVersion() + ")";
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            if (sortByNameAsc) {
                Collections.sort(versionList, Comparator.comparing(AndroidVersion::getCodeName));
                btnSort.setText("Sort (Version Desc)");
            } else {
                Collections.sort(versionList, (a, b) -> b.getVersion().compareTo(a.getVersion()));
                btnSort.setText("Sort (A-Z)");
            }
            sortByNameAsc = !sortByNameAsc;
            adapter.notifyDataSetChanged();
        });
    }

    private List<AndroidVersion> getAndroidVersions() {
        List<AndroidVersion> list = new ArrayList<>();
        list.add(new AndroidVersion(R.drawable.donut, "Donut", "1.6"));
        list.add(new AndroidVersion(R.drawable.eclair, "Éclair", "2.0 – 2.1"));
        list.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 – 2.2.3"));
        list.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 – 2.3.7"));
        list.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0 – 3.2.6"));
        list.add(new AndroidVersion(R.drawable.ics, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        list.add(new AndroidVersion(R.drawable.jelly_bean, "Jelly Bean", "4.1 – 4.3.1"));
        list.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 – 4.4.4"));
        list.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 – 5.1.1"));
        list.add(new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0 – 6.0.1"));
        list.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 – 7.1.2"));
        list.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 – 8.1"));
        return list;
    }
}