package com.baidu.flutter_bmflocation.handlers;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.flutter_bmflocation.Constants;
import com.baidu.flutter_bmflocation.MethodChannelManager;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class HeadingResultHandler extends MethodChannelHandler implements SensorEventListener {
    private static final String TAG = "HeadingResultHandler";
    private static HeadingResultHandler handle = new HeadingResultHandler();
    private Double lastX = Double.valueOf(0.0d);
    private SensorManager mSensorManager;

    private HeadingResultHandler() {
        this.mMethodChannel = MethodChannelManager.getInstance().getLocationChannel();
    }

    private String formatUTC(long j, String str) {
        SimpleDateFormat simpleDateFormat;
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        SimpleDateFormat simpleDateFormat2 = null;
        try {
            simpleDateFormat = new SimpleDateFormat(str, Locale.CHINA);
            try {
                simpleDateFormat.applyPattern(str);
            } catch (Throwable th) {
                th = th;
                simpleDateFormat2 = simpleDateFormat;
                th.printStackTrace();
                simpleDateFormat = simpleDateFormat2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return simpleDateFormat == null ? "NULL" : simpleDateFormat.format(Long.valueOf(j));
    }

    public static HeadingResultHandler getInstance() {
        return handle;
    }

    @Override // com.baidu.flutter_bmflocation.handlers.MethodChannelHandler
    public void handleMethodHeadingCallResult(Context context, MethodCall methodCall, MethodChannel.Result result) {
        SensorManager sensorManager;
        super.handleMethodHeadingCallResult(context, methodCall, result);
        if (this.mSensorManager == null) {
            this.mSensorManager = (SensorManager) context.getSystemService("sensor");
        }
        if (!methodCall.method.equals(Constants.MethodID.LOCATION_STARTHEADING)) {
            if (!methodCall.method.equals(Constants.MethodID.LOCATION_STOPHEADING) || (sensorManager = this.mSensorManager) == null) {
                return;
            }
            sensorManager.unregisterListener(this);
            return;
        }
        try {
            SensorManager sensorManager2 = this.mSensorManager;
            sensorManager2.registerListener(this, sensorManager2.getDefaultSensor(3), 2);
            sendReturnResult(true);
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        double d = sensorEvent.values[0];
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (Math.abs(d - this.lastX.doubleValue()) > 0.1d) {
            linkedHashMap.put("trueHeading", Double.valueOf(d));
            linkedHashMap.put("timestamp", formatUTC(System.currentTimeMillis(), "yyyy-MM-dd HH:mm:ss"));
            linkedHashMap.put("headingAccuracy", Double.valueOf(((double) sensorEvent.accuracy) + 0.0d));
            sendResultCallback(Constants.MethodID.LOCATION_STARTHEADING, linkedHashMap, 0);
        }
        this.lastX = Double.valueOf(d);
    }
}
