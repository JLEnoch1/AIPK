package de.mintware.barcode_scan;

import android.hardware.Camera;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.protobuf.InvalidProtocolBufferException;
import defpackage.c23;
import defpackage.d23;
import defpackage.e4;
import defpackage.k14;
import defpackage.pn1;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelHandler implements MethodChannel.MethodCallHandler, EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e4 f20109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private MethodChannel f20110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private EventChannel f20111c;

    @Nullable
    private EventChannel.EventSink d;
    private final HashMap<String, Method> e;

    public ChannelHandler(e4 e4Var) {
        pn1.f(e4Var, "activityHelper");
        this.f20109a = e4Var;
        this.e = new HashMap<>();
    }

    private final void a() {
        Method[] declaredMethods = ChannelHandler.class.getDeclaredMethods();
        pn1.e(declaredMethods, "m");
        for (Method method : declaredMethods) {
            HashMap<String, Method> map = this.e;
            String name = method.getName();
            pn1.e(name, "method.name");
            pn1.e(method, "method");
            map.put(name, method);
        }
    }

    public final void b(BinaryMessenger binaryMessenger) {
        pn1.f(binaryMessenger, "messenger");
        if (this.f20110b != null) {
            c();
        }
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "de.mintware.barcode_scan");
        methodChannel.setMethodCallHandler(this);
        this.f20110b = methodChannel;
        if (this.f20111c != null) {
            c();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger, "de.mintware.barcode_scan/events");
        eventChannel.setStreamHandler(this);
        this.f20111c = eventChannel;
    }

    public final void c() {
        MethodChannel methodChannel = this.f20110b;
        if (methodChannel != null) {
            pn1.c(methodChannel);
            methodChannel.setMethodCallHandler(null);
            this.f20110b = null;
        }
        EventChannel eventChannel = this.f20111c;
        if (eventChannel != null) {
            pn1.c(eventChannel);
            eventChannel.setStreamHandler(null);
            this.f20111c = null;
        }
    }

    @Keep
    public final void numberOfCameras(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        result.success(Integer.valueOf(Camera.getNumberOfCameras()));
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.d = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.d = eventSink;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        if (this.e.isEmpty()) {
            a();
        }
        Method method = this.e.get(methodCall.method);
        if (method == null) {
            result.notImplemented();
            return;
        }
        try {
            method.invoke(this, Arrays.copyOf(new Object[]{methodCall, result}, 2));
        } catch (Exception e) {
            result.error(methodCall.method, e.getMessage(), e);
        }
    }

    @Keep
    public final void requestCameraPermission(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        result.success(Boolean.valueOf(this.f20109a.a(this.d)));
    }

    @Keep
    public final void scan(MethodCall methodCall, MethodChannel.Result result) throws InvalidProtocolBufferException {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        d23 d23VarBuild = d23.Y().B(b0.k(k14.a("cancel", "Cancel"), k14.a("flash_on", "Flash on"), k14.a("flash_off", "Flash off"))).C(c23.O().A(0.5d).B(true)).A(new ArrayList()).D(-1).build();
        pn1.e(d23VarBuild, "newBuilder()\n           …\n                .build()");
        d23 d23VarZ = d23VarBuild;
        Object obj = methodCall.arguments;
        if (obj instanceof byte[]) {
            pn1.d(obj, "null cannot be cast to non-null type kotlin.ByteArray");
            d23VarZ = d23.Z((byte[]) obj);
            pn1.e(d23VarZ, "parseFrom(call.arguments as ByteArray)");
        }
        this.f20109a.c(result, d23VarZ);
    }
}
