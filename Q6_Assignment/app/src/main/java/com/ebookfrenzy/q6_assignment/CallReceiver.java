package com.ebookfrenzy.q6_assignment; // Update to your package name

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.widget.Toast;

public class CallReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        // Check if the broadcast is related to a phone state change
        if (intent.getAction() != null && intent.getAction().equals(TelephonyManager.ACTION_PHONE_STATE_CHANGED)) {
            String state = intent.getStringExtra(TelephonyManager.EXTRA_STATE);

            if (TelephonyManager.EXTRA_STATE_RINGING.equals(state)) {
                // Phone is ringing (Incoming call received)
                Toast.makeText(context, "App Detected an Incoming Call!", Toast.LENGTH_LONG).show();

            } else if (TelephonyManager.EXTRA_STATE_OFFHOOK.equals(state)) {
                // Call was answered or is being dialed
                Toast.makeText(context, "Call Active / Dialing", Toast.LENGTH_SHORT).show();

            } else if (TelephonyManager.EXTRA_STATE_IDLE.equals(state)) {
                // Call ended or rejected
                Toast.makeText(context, "Call Ended / Phone Idle", Toast.LENGTH_SHORT).show();
            }
        }
    }
}