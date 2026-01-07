package com.example.fruits;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class description extends AppCompatActivity {
    ImageView fruitImage;
    TextView fruit_desc;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_description);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        fruit_desc = findViewById(R.id.fruit_desc);
        fruitImage = findViewById(R.id.fruit_desc_image);

        int index = getIntent().getIntExtra("fruit_index", -1);
        int[] images = {
                R.drawable.apple_landscape,
                R.drawable.mango_wide,
                R.drawable.blueberry_landscape,
                R.drawable.banana_landscape
        };
        String[] descriptions = {
                "A crisp, juicy fruit with thin skin, typically red, green, or yellow. Apples grow on trees in temperate climates and are widely eaten raw, cooked, or used in juices, pies, and sauces. They have a mildly sweet to tart flavor and a firm, crunchy texture.",
                "A tropical stone fruit with smooth, fragrant skin that turns yellow, orange, or red when ripe. Inside, its flesh is sweet, juicy, and bright orange-yellow, with a large flat seed. Often called the “king of fruits,” it’s popular fresh, in smoothies, salsas, and desserts.",
                "A small, round berry with deep blue to purple skin and a slightly frosted look. Grows on bushes in clusters, blueberries have a sweet-tart taste and soft texture. They are rich in antioxidants and commonly eaten fresh, in baked goods, yogurts, or as jams.",
                "A long, curved fruit with a thick yellow peel (green when unripe, brown when overripe). The creamy, soft flesh is mildly sweet and starchy. Bananas grow in tropical regions on large herbaceous plants and are often eaten raw, in smoothies, baked goods, or fried as a snack."
        };
        fruitImage.setImageResource(images[index]);
        fruit_desc.setText(descriptions[index]);
    }
}