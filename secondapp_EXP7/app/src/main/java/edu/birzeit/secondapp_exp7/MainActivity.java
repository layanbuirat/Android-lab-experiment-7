package edu.birzeit.secondapp_exp7;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private FragmentManager fragmentManager;
    private FirstFragment firstFragment;
    private SecondFragment secondFragment;
    private int fragmentCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        firstFragment = new FirstFragment();
        secondFragment = new SecondFragment();
        fragmentManager = getSupportFragmentManager();

        setupButtonListeners();
    }

    private void setupButtonListeners() {
        // Add First Fragment
        Button addFirstBtn = findViewById(R.id.add_first);
        addFirstBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.add(R.id.root_layout, firstFragment, "FirstFragment_" + fragmentCount);
                fragmentTransaction.commit();
                fragmentCount++;
            }
        });

        // Add Second Fragment
        Button addSecondBtn = findViewById(R.id.add_second);
        addSecondBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.add(R.id.root_layout, secondFragment, "SecondFragment_" + fragmentCount);
                fragmentTransaction.commit();
                fragmentCount++;
            }
        });

        // Remove First Fragment
        Button removeFirstBtn = findViewById(R.id.remove_first);
        removeFirstBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FirstFragment frag = (FirstFragment) fragmentManager.findFragmentByTag("FirstFragment_0");
                if (frag != null) {
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    fragmentTransaction.remove(frag);
                    fragmentTransaction.commit();
                }
            }
        });

        // Remove Second Fragment
        Button removeSecondBtn = findViewById(R.id.remove_second);
        removeSecondBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SecondFragment frag = (SecondFragment) fragmentManager.findFragmentByTag("SecondFragment_0");
                if (frag != null) {
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    fragmentTransaction.remove(frag);
                    fragmentTransaction.commit();
                }
            }
        });

        // باقي الأزرار تبقى كما هي...
        Button attachFirstBtn = findViewById(R.id.attach_first);
        attachFirstBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.attach(firstFragment);
                fragmentTransaction.commit();
            }
        });

        Button detachFirstBtn = findViewById(R.id.detach_first);
        detachFirstBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.detach(firstFragment);
                fragmentTransaction.commit();
            }
        });

        Button replaceFirstSecondBtn = findViewById(R.id.replace_first_second);
        replaceFirstSecondBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.root_layout, secondFragment);
                fragmentTransaction.commit();
            }
        });

        Button replaceSecondFirstBtn = findViewById(R.id.replace_second_first);
        replaceSecondFirstBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                fragmentTransaction.replace(R.id.root_layout, firstFragment);
                fragmentTransaction.commit();
            }
        });
    }
}