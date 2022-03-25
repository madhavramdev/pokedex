package com.bcit.pokedex;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * A simple pager adapter that represents 5 ExampleFragment objects, in
 * sequence.
 */
class AboutViewPagerAdapter extends FragmentStateAdapter {

    TeamMember[] members;

    public AboutViewPagerAdapter(FragmentActivity fa, TeamMember[] members) {
        super(fa);
        this.members = members;
    }

    @Override
    public Fragment createFragment(int position) {
        return MemberFragment.newInstance(members[position]);
    }

    @Override
    public int getItemCount() {
        return members.length;
    }
}