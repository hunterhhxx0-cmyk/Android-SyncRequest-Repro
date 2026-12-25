package com.repro.syncrequest;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.SyncRequest;
import android.os.Build;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView output;
    private final StringBuilder log = new StringBuilder();
    private boolean requestReturned;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        output = new TextView(this);
        output.setTextSize(15);
        output.setPadding(32, 32, 32, 32);
        output.setText("Running API-path diagnostic…");
        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(output);
        setContentView(scrollView);

        runDiagnostic();
    }

    private void record(String message) {
        log.append(message).append("\n\n");
        output.setText(log.toString());
    }

    private void runDiagnostic() {
        record("SyncRequest API-path diagnostic started");
        record("Android release: " + Build.VERSION.RELEASE
                + " (API " + Build.VERSION.SDK_INT + ")");
        record("Manifest permissions: none declared");
        record("Test limitation: this app cannot verify a system_server crash "
                + "or prove a platform permission-check bypass.");

        try {
            record("Building periodic SyncRequest with null account/provider "
                    + "(period=3600s, flex=300s)");
            SyncRequest request = new SyncRequest.Builder()
                    .syncPeriodic(3600L, 300L)
                    .setSyncAdapter(null, null)
                    .setExtras(new Bundle())
                    .build();

            record("SyncRequest.Builder.build(): returned normally");

            try {
                record("Calling ContentResolver.requestSync(request)…");
                ContentResolver.requestSync(request);
                requestReturned = true;
                record("requestSync(): returned normally; no exception observed");
            } catch (SecurityException error) {
                record("requestSync(): SecurityException: "
                        + String.valueOf(error.getMessage()));
            } catch (RuntimeException error) {
                record("requestSync(): RuntimeException: "
                        + error.getClass().getName() + ": "
                        + String.valueOf(error.getMessage()));
            }
        } catch (RuntimeException error) {
            record("Request construction failed: " + error.getClass().getName()
                    + ": " + String.valueOf(error.getMessage()));
        }

        if (requestReturned) {
            record("RESULT: API call returned normally. This is NOT a confirmed "
                    + "vulnerability reproduction.");
        } else {
            record("RESULT: API-path test did not complete normally. "
                    + "Review the exception above; this alone does not confirm "
                    + "the reported platform issue.");
        }
        record("Diagnostic finished. No crash outcome is claimed.");
    }
}
