package io.github.poiuntwl.ghost.extension;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/** Starts the app's own keep-alive service, which stops itself when there is nothing to keep alive. */
public class BootReceiver extends BroadcastReceiver {
    private static final String KEEP_ALIVE_SERVICE = "com.xychr.ghostdownloader.service.KeepAliveService";

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (!Intent.ACTION_BOOT_COMPLETED.equals(action) && !Intent.ACTION_MY_PACKAGE_REPLACED.equals(action)) return;

        try {
            context.startForegroundService(new Intent().setClassName(context, KEEP_ALIVE_SERVICE));
        } catch (IllegalStateException | SecurityException e) {
            Log.w("GhostBootReceiver", "Could not start the keep-alive service", e);
        }
    }
}
