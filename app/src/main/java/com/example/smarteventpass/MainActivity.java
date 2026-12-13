package com.example.smarteventpass;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEventName, etLocation, etGuestsCount, etOrganizerPhone;
    RadioGroup rgCategory;
    CheckBox cbRefreshments;
    Button btnCreateTicket;

    public static final String EXTRA_EVENT_NAME = "EVENT_NAME";
    public static final String EXTRA_LOCATION = "LOCATION";
    public static final String EXTRA_GUESTS_COUNT = "GUESTS_COUNT";
    public static final String EXTRA_ORGANIZER_PHONE = "ORGANIZER_PHONE";
    public static final String EXTRA_CATEGORY = "CATEGORY";
    public static final String EXTRA_REFRESHMENTS = "REFRESHMENTS";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEventName = findViewById(R.id.etEventName);
        etLocation = findViewById(R.id.etLocation);
        etGuestsCount = findViewById(R.id.etGuestsCount);
        etOrganizerPhone = findViewById(R.id.etOrganizerPhone);
        rgCategory = findViewById(R.id.rgCategory);
        cbRefreshments = findViewById(R.id.cbRefreshments);
        btnCreateTicket = findViewById(R.id.btnCreateTicket);

        handleIncomingShare(getIntent());

        btnCreateTicket.setOnClickListener(v -> createTicket());
    }

    private void handleIncomingShare(Intent intent) {
        if (intent != null &&
                Intent.ACTION_SEND.equals(intent.getAction()) &&
                "text/plain".equals(intent.getType())) {

            String sharedText = intent.getStringExtra(Intent.EXTRA_TEXT);

            if (sharedText != null && !sharedText.trim().isEmpty()) {
                etLocation.setText(sharedText.trim());
            }
        }
    }

    private void createTicket() {

        String eventName = etEventName.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String phone = etOrganizerPhone.getText().toString().trim();
        String guestsText = etGuestsCount.getText().toString().trim();

        if (eventName.isEmpty() || location.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this,
                    "יש למלא שם אירוע, מיקום וטלפון מארגן",
                    Toast.LENGTH_LONG).show();
            return;
        }

        int guests = 0;

        if (!guestsText.isEmpty()) {
            try {
                guests = Integer.parseInt(guestsText);
            } catch (NumberFormatException e) {
                Toast.makeText(this,
                        "מספר המשתתפים אינו תקין",
                        Toast.LENGTH_SHORT).show();
                return;
            }
        }

        String category;

        int selectedId = rgCategory.getCheckedRadioButtonId();

        if (selectedId == R.id.rbSport) {
            category = "ספורט";
        } else if (selectedId == R.id.rbGaming) {
            category = "גיימינג";
        } else {
            category = "מסיבה";
        }

        Intent intent = new Intent(
                MainActivity.this,
                TicketActivity.class
        );

        intent.putExtra(EXTRA_EVENT_NAME, eventName);
        intent.putExtra(EXTRA_LOCATION, location);
        intent.putExtra(EXTRA_GUESTS_COUNT, guests);
        intent.putExtra(EXTRA_ORGANIZER_PHONE, phone);
        intent.putExtra(EXTRA_CATEGORY, category);
        intent.putExtra(EXTRA_REFRESHMENTS,
                cbRefreshments.isChecked());

        startActivity(intent);
    }
}