package com.repro.syncrequest;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.SyncRequest;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView output;
    private final StringBuilder log = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        output = new TextView(this);
        output.setTextSize(15);
        output.setPadding(32, 32, 32, 32);
        output.setText("Running SyncRequest reproduction…");
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(output);
        setContentView(scrollView);

        reproduce();
    }

    private void record(String message) {
        log.append(message).append("\n\n");
        output.setText(log.toString());
    }

    private void reproduce() {
        record("SyncRequest reproduction started");
        record("Manifest permissions: none declared");

        try {
            record("Building periodic SyncRequest (period=3600s, flex=300s)");
            SyncRequest request = new SyncRequest.Builder()
                    .syncPeriodic(3600L, 300L)
                    .setSyncAdapter(null, null)
                    .setExtras(new Bundle())
                    .build();

            record("SyncRequest.Builder.build(): completed");

            try {
                record("Calling ContentResolver.requestSync(request)…");
                ContentResolver.requestSync(request);
                record("requestSync(): returned without throwing");
            } catch (Throwable error) {
                record("requestSync() threw: " + error.getClass().getName()
                        + "\nMessage: " + String.valueOf(error.getMessage()));
            }
        } catch (Throwable error) {
            record("Request construction threw: " + error.getClass().getName()
                    + "\nMessage: " + String.valueOf(error.getMessage()));
        }

        record("Reproduction finished. See log above.");
    }
}
