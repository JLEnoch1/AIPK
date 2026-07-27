package com.baidu.idl.face.platform.ui.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class VolumeUtils {
    public static final String TAG = "VolumeUtils";

    public interface VolumeCallback {
        void volumeChanged();
    }

    public static class VolumeReceiver extends BroadcastReceiver {
        private VolumeCallback callback;

        public VolumeReceiver(VolumeCallback volumeCallback) {
            this.callback = volumeCallback;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!intent.getAction().equals("android.media.VOLUME_CHANGED_ACTION") || this.callback == null) {
                return;
            }
            Log.e(VolumeUtils.TAG, "android.media.VOLUME_CHANGED_ACTION");
            this.callback.volumeChanged();
        }
    }

    public static BroadcastReceiver registerVolumeReceiver(Context context, VolumeCallback volumeCallback) {
        VolumeReceiver volumeReceiver;
        VolumeReceiver volumeReceiver2 = null;
        try {
            volumeReceiver = new VolumeReceiver(volumeCallback);
        } catch (IllegalArgumentException e) {
            e = e;
        } catch (Exception e2) {
            e = e2;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            context.registerReceiver(volumeReceiver, intentFilter);
            return volumeReceiver;
        } catch (IllegalArgumentException e3) {
            e = e3;
            volumeReceiver2 = volumeReceiver;
            e.printStackTrace();
            return volumeReceiver2;
        } catch (Exception e4) {
            e = e4;
            volumeReceiver2 = volumeReceiver;
            e.printStackTrace();
            return volumeReceiver2;
        }
    }

    public static void unRegisterVolumeReceiver(Context context, BroadcastReceiver broadcastReceiver) {
        if (context == null || broadcastReceiver == null) {
            return;
        }
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
