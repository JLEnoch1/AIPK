package com.baidu.flutter_bmflocation;

import android.content.Context;
import androidx.annotation.NonNull;
import com.baidu.flutter_bmflocation.Constants;
import com.baidu.flutter_bmflocation.handlers.HandlersFactory;
import com.baidu.location.LocationClient;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes.dex */
public class FlutterBmflocationPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private static MethodChannel geofenceChannel;
    private static MethodChannel locationChannel;
    private static Context mContext;

    private void initMethodChannel(BinaryMessenger binaryMessenger) {
        if (binaryMessenger == null) {
            return;
        }
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, Constants.MethodChannelName.LOCATION_CHANNEL);
        locationChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        MethodChannelManager.getInstance().putLocationChannel(locationChannel);
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, Constants.MethodChannelName.GEOFENCE_CHANNEL);
        geofenceChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(this);
        MethodChannelManager.getInstance().putGeofenceChannel(geofenceChannel);
    }

    private static void initStaticMethodChannel(BinaryMessenger binaryMessenger) {
        if (binaryMessenger == null) {
            return;
        }
        FlutterBmflocationPlugin flutterBmflocationPlugin = new FlutterBmflocationPlugin();
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, Constants.MethodChannelName.LOCATION_CHANNEL);
        locationChannel = methodChannel;
        methodChannel.setMethodCallHandler(flutterBmflocationPlugin);
        MethodChannelManager.getInstance().putLocationChannel(locationChannel);
        MethodChannel methodChannel2 = new MethodChannel(binaryMessenger, Constants.MethodChannelName.GEOFENCE_CHANNEL);
        geofenceChannel = methodChannel2;
        methodChannel2.setMethodCallHandler(flutterBmflocationPlugin);
        MethodChannelManager.getInstance().putLocationChannel(geofenceChannel);
    }

    public static void registerWith(PluginRegistry.Registrar registrar) {
        if (registrar == null) {
            return;
        }
        if (mContext == null) {
            mContext = registrar.context();
        }
        initStaticMethodChannel(registrar.messenger());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        if (flutterPluginBinding == null) {
            return;
        }
        if (mContext == null) {
            mContext = flutterPluginBinding.getApplicationContext();
        }
        initMethodChannel(flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        MethodChannel methodChannel = locationChannel;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
            locationChannel = null;
        }
        MethodChannel methodChannel2 = geofenceChannel;
        if (methodChannel2 != null) {
            methodChannel2.setMethodCallHandler(null);
            geofenceChannel = null;
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        if (mContext == null) {
            result.error("-1", "context is null", null);
        }
        if (methodCall.method.equals(Constants.MethodID.LOCATION_SETAGREEPRIVACY)) {
            try {
                LocationClient.setAgreePrivacy(((Boolean) methodCall.arguments).booleanValue());
            } catch (Exception unused) {
            }
        }
        HandlersFactory.getInstance(mContext).dispatchMethodHandler(mContext, methodCall, result);
    }
}
