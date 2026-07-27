package com.baidu.flutter_bmflocation;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes.dex */
public class MethodChannelManager {
    private static MethodChannelManager sInstance;
    private MethodChannel mGeofenceChannel;
    private MethodChannel mLocationChannel;

    public static MethodChannelManager getInstance() {
        if (sInstance == null) {
            sInstance = new MethodChannelManager();
        }
        return sInstance;
    }

    public MethodChannel getGeofenceChannel() {
        return this.mGeofenceChannel;
    }

    public MethodChannel getLocationChannel() {
        return this.mLocationChannel;
    }

    public void putGeofenceChannel(MethodChannel methodChannel) {
        this.mGeofenceChannel = methodChannel;
    }

    public void putLocationChannel(MethodChannel methodChannel) {
        this.mLocationChannel = methodChannel;
    }
}
