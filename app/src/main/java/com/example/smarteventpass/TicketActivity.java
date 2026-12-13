package com.example.smarteventpass;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TicketActivity extends AppCompatActivity {

    TextView tvTicketSummary;

    Button btnOpenMap, btnCallOrganizer,
            btnSendSms, btnShareInvite, btnBack;

    String eventName, location, phone, category;
    int guests;
    boolean refreshments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket);

        tvTicketSummary = findViewById(R.id.tvTicketSummary);

        btnOpenMap = findViewById(R.id.btnOpenMap);
        btnCallOrganizer = findViewById(R.id.btnCallOrganizer);
        btnSendSms = findViewById(R.id.btnSendSms);
        btnShareInvite = findViewById(R.id.btnShareInvite);
        btnBack = findViewById(R.id.btnBack);

        readIntentData();
        showTicket();

        btnOpenMap.setOnClickListener(v -> openMap());

        btnCallOrganizer.setOnClickListener(v -> callOrganizer());

        btnSendSms.setOnClickListener(v -> sendSms());

        btnShareInvite.setOnClickListener(v -> shareInvite());

        btnBack.setOnClickListener(v -> finish());
    }

    private void readIntentData() {

        Intent intent = getIntent();

        eventName = intent.getStringExtra(
                MainActivity.EXTRA_EVENT_NAME);

        location = intent.getStringExtra(
                MainActivity.EXTRA_LOCATION);

        guests = intent.getIntExtra(
                MainActivity.EXTRA_GUESTS_COUNT, 0);

        phone = intent.getStringExtra(
                MainActivity.EXTRA_ORGANIZER_PHONE);

        category = intent.getStringExtra(
                MainActivity.EXTRA_CATEGORY);

        refreshments = intent.getBooleanExtra(
                MainActivity.EXTRA_REFRESHMENTS, false);

        if (eventName == null) eventName = "";
        if (location == null) location = "";
        if (phone == null) phone = "";
        if (category == null) category = "מסיבה";
    }

    private void showTicket() {

        String emoji;
        int backgroundColor;

        if (category.equals("ספורט")) {
            emoji = "⚽";
            backgroundColor = 0xFFDFF3E4;

        } else if (category.equals("גיימינג")) {
            emoji = "🎮";
            backgroundColor = 0xFFE9E0FA;

        } else {
            emoji = "🎉";
            backgroundColor = 0xFFFFE8D6;
        }

        String summary =
                emoji + " כרטיס הזמנה לאירוע\n\n" +
                        "שם האירוע: " + eventName + "\n" +
                        "מיקום: " + location + "\n" +
                        "מספר משתתפים: " + guests + "\n" +
                        "טלפון המארגן: " + phone + "\n" +
                        "קטגוריה: " + category + "\n" +
                        "כיבוד קל: " +
                        (refreshments ? "כן" : "לא");

        tvTicketSummary.setText(summary);
        tvTicketSummary.setBackgroundColor(backgroundColor);
    }

    // פתיחת מפה
    private void openMap() {

        Uri mapUri = Uri.parse(
                "geo:0,0?q=" + Uri.encode(location));

        Intent mapIntent = new Intent(
                Intent.ACTION_VIEW, mapUri);

        startActivitySafely(mapIntent);
    }

    // חיוג למארגן
    private void callOrganizer() {

        Uri phoneUri = Uri.parse("tel:" + phone);

        Intent callIntent = new Intent(
                Intent.ACTION_DIAL, phoneUri);

        startActivitySafely(callIntent);
    }

    // שליחת SMS
    private void sendSms() {

        Uri smsUri = Uri.parse("smsto:" + phone);

        Intent smsIntent = new Intent(
                Intent.ACTION_SENDTO, smsUri);

        smsIntent.putExtra(
                "sms_body",
                "Hi! Coming to " + eventName);

        startActivitySafely(smsIntent);
    }

    // שיתוף ההזמנה
    private void shareInvite() {

        String invite =
                "הזמנה לאירוע: " + eventName +
                        "\nמיקום: " + location +
                        "\nמספר משתתפים: " + guests +
                        "\nקטגוריה: " + category +
                        "\nכיבוד קל: " +
                        (refreshments ? "כן" : "לא") +
                        "\nטלפון המארגן: " + phone;

        Intent shareIntent = new Intent(
                Intent.ACTION_SEND);

        shareIntent.setType("text/plain");

        shareIntent.putExtra(
                Intent.EXTRA_TEXT, invite);

        startActivity(
                Intent.createChooser(
                        shareIntent,
                        "שיתוף ההזמנה"));
    }

    private void startActivitySafely(Intent intent) {

        try {
            startActivity(intent);

        } catch (ActivityNotFoundException e) {

            Toast.makeText(this,
                    "לא נמצאה אפליקציה מתאימה",
                    Toast.LENGTH_SHORT).show();
        }
    }
}