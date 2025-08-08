package com.cscorner.bindingtesting.Activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.cscorner.bindingtesting.R;
import com.cscorner.bindingtesting.databinding.ActivityTestBindingBinding;

public class TestBindingActivity extends AppCompatActivity {
    private ActivityTestBindingBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityTestBindingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        binding.ClickViewBindingOne.setOnClickListener(v ->  {
            Toast.makeText(this, "Button One Clicked", Toast.LENGTH_SHORT).show();
        });
    }
}