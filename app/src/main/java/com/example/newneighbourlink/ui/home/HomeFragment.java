package com.example.newneighbourlink.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.example.newneighbourlink.R;

public class HomeFragment extends Fragment {

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Cards
        View cardHelp = view.findViewById(R.id.cardHelpBoard);
        View cardVolunteer = view.findViewById(R.id.cardVolunteer);
        View cardEvents = view.findViewById(R.id.cardEvents);
        View cardRewards = view.findViewById(R.id.cardRewards);

        // Profile button
        ImageButton btnProfile = view.findViewById(R.id.btnProfile);

        NavController navController =
                NavHostFragment.findNavController(this);

        // Card navigation
        cardHelp.setOnClickListener(v ->
                navController.navigate(R.id.navigation_requests));

        cardVolunteer.setOnClickListener(v ->
                navController.navigate(R.id.navigation_volunteer));

        cardEvents.setOnClickListener(v ->
                navController.navigate(R.id.navigation_events));

        cardRewards.setOnClickListener(v ->
                navController.navigate(R.id.navigation_rewards));

        // Profile navigation
        btnProfile.setOnClickListener(v ->
                navController.navigate(R.id.navigation_profile));

        return view;
    }
}
