package com.example.studentmanagement;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ActivityModuleActivity extends AppCompatActivity {

    CardView cardTimetable;
    CardView cardCalendar;
    CardView cardEvents;
    CardView cardAnnouncements;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_module);

        cardTimetable = findViewById(R.id.cardTimetable);
        cardCalendar = findViewById(R.id.cardCalendar);
        cardEvents = findViewById(R.id.cardEvents);
        cardAnnouncements = findViewById(R.id.cardAnnouncements);

        cardTimetable.setOnClickListener(v ->
                Toast.makeText(this, "Timetable Coming Soon", Toast.LENGTH_SHORT).show());

        cardCalendar.setOnClickListener(v ->
                Toast.makeText(this, "Academic Calendar Coming Soon", Toast.LENGTH_SHORT).show());

        cardEvents.setOnClickListener(v ->
                Toast.makeText(this, "Events Coming Soon", Toast.LENGTH_SHORT).show());

        cardAnnouncements.setOnClickListener(v ->
                Toast.makeText(this, "Announcements Coming Soon", Toast.LENGTH_SHORT).show());
    }
}