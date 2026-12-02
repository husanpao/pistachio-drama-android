package com.hongguo.core;

import android.content.Context;
import android.content.SharedPreferences;

/** Playback-only anonymous identity; kept separate from the content/search session. */
public final class PlaybackSessionStore {
    private static final String PREFS = "hongguo_playback_device";
    private static final String DEVICE_ID = "device_id";
    private static final String INSTALL_ID = "install_id";
    private static final String CDID = "cdid";
    private static final String OPENUDID = "openudid";
    private static final String EGDI = "egdi";

    private PlaybackSessionStore() {
    }

    public static DeviceSession load(Context context) {
        if (context == null) return null;
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String deviceId = prefs.getString(DEVICE_ID, "");
        String installId = prefs.getString(INSTALL_ID, "");
        if (deviceId == null || deviceId.isEmpty() || installId == null || installId.isEmpty()) {
            return null;
        }
        return new DeviceSession(deviceId, installId,
                prefs.getString(CDID, ""), prefs.getString(OPENUDID, ""),
                prefs.getString(EGDI, ""));
    }

    public static void save(Context context, DeviceSession session) {
        if (context == null || session == null) return;
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString(DEVICE_ID, session.deviceId)
                .putString(INSTALL_ID, session.installId)
                .putString(CDID, session.cdid == null ? "" : session.cdid)
                .putString(OPENUDID, session.openudid == null ? "" : session.openudid)
                .putString(EGDI, session.egdi == null ? "" : session.egdi)
                .apply();
    }

    public static void clear(Context context) {
        if (context == null) return;
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().clear().apply();
    }
}
