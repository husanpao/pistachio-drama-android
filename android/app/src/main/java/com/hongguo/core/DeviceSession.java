package com.hongguo.core;

/** Plain anonymous device identity; no Android dependency. */
public final class DeviceSession {
    public final String deviceId;
    public final String installId;
    public final String cdid;
    public final String openudid;
    public final String egdi;

    public DeviceSession(String deviceId, String installId, String cdid, String openudid) {
        this(deviceId, installId, cdid, openudid, "");
    }

    public DeviceSession(String deviceId, String installId, String cdid,
                         String openudid, String egdi) {
        this.deviceId = deviceId;
        this.installId = installId;
        this.cdid = cdid;
        this.openudid = openudid;
        this.egdi = egdi == null ? "" : egdi;
    }

    public boolean valid() {
        return deviceId != null && !deviceId.isEmpty()
                && installId != null && !installId.isEmpty();
    }
}
