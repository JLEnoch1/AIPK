package com.whelksoft.flutter_native_timezone;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import defpackage.ce0;
import defpackage.pn1;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.k;

/* JADX INFO: loaded from: classes5.dex */
public final class FlutterNativeTimezonePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    public static final Companion Companion = new Companion(null);
    private MethodChannel channel;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }

        public final void registerWith(PluginRegistry.Registrar registrar) {
            pn1.f(registrar, "registrar");
            FlutterNativeTimezonePlugin flutterNativeTimezonePlugin = new FlutterNativeTimezonePlugin();
            BinaryMessenger binaryMessengerMessenger = registrar.messenger();
            pn1.e(binaryMessengerMessenger, "registrar.messenger()");
            flutterNativeTimezonePlugin.setupMethodChannel(binaryMessengerMessenger);
        }
    }

    private final List<String> getAvailableTimezones() {
        if (Build.VERSION.SDK_INT >= 26) {
            Set availableZoneIds = ZoneId.getAvailableZoneIds();
            pn1.e(availableZoneIds, "getAvailableZoneIds()");
            return (List) CollectionsKt___CollectionsKt.h0(availableZoneIds, new ArrayList());
        }
        String[] availableIDs = TimeZone.getAvailableIDs();
        pn1.e(availableIDs, "getAvailableIDs()");
        return (List) k.B(availableIDs, new ArrayList());
    }

    private final String getLocalTimezone() {
        if (Build.VERSION.SDK_INT >= 26) {
            String id = ZoneId.systemDefault().getId();
            pn1.e(id, "{\n            ZoneId.systemDefault().id\n        }");
            return id;
        }
        String id2 = TimeZone.getDefault().getID();
        pn1.e(id2, "{\n            TimeZone.getDefault().id\n        }");
        return id2;
    }

    public static final void registerWith(PluginRegistry.Registrar registrar) {
        Companion.registerWith(registrar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupMethodChannel(BinaryMessenger binaryMessenger) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "flutter_native_timezone");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        pn1.e(binaryMessenger, "binding.binaryMessenger");
        setupMethodChannel(binaryMessenger);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            pn1.x("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        String str = methodCall.method;
        if (pn1.a(str, "getLocalTimezone")) {
            result.success(getLocalTimezone());
        } else if (pn1.a(str, "getAvailableTimezones")) {
            result.success(getAvailableTimezones());
        } else {
            result.notImplemented();
        }
    }
}
