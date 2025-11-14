package com.aleynasahin.landmarkbookjavatekrar;

import static com.aleynasahin.landmarkbookjavatekrar.MainActivity.chosenLandmark;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.aleynasahin.landmarkbookjavatekrar.databinding.ActivityDetailsBinding;

public class DetailsActivity extends AppCompatActivity {

    private ActivityDetailsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailsBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);


        EdgeToEdge.enable(this);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Landmark selectedLandmark = (Landmark) getIntent().getSerializableExtra("landmark");
        assert selectedLandmark != null;
        binding.imageView.setImageResource(selectedLandmark.image);
        binding.nameText.setText(selectedLandmark.name);
        binding.countryText.setText(selectedLandmark.country);


    }
}