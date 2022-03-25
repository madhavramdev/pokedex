package com.bcit.pokedex;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import android.os.Bundle;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class About extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        TeamMember[] members = {
                new TeamMember("Steven", R.drawable.pokeball, "Squirrel"),
                new TeamMember("Madhav", R.drawable.madhavavatar, "Snail"),
                new TeamMember("Neeraj", R.drawable.pokeball, "Squid"),
        };

        ViewPager2 viewPager2 = findViewById(R.id.viewPager_about);
        AboutViewPagerAdapter viewPagerAdapter = new AboutViewPagerAdapter(this, members);
        viewPager2.setAdapter(viewPagerAdapter);

        TabLayout tabLayout = findViewById(R.id.tabLayout_about);
        TabLayoutMediator tabLayoutMediator = new TabLayoutMediator(tabLayout, viewPager2, new TabLayoutMediator.TabConfigurationStrategy() {
            @Override
            public void onConfigureTab(@NonNull TabLayout.Tab tab, int position) {

                tab.setText(members[position].getName());
            }
        });

        tabLayoutMediator.attach();
    }
}