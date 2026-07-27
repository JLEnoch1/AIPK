package defpackage;

import android.location.Address;
import android.util.Log;
import androidx.annotation.Nullable;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class ta2 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q91 f26435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private MethodChannel f26436b;

    ta2(q91 q91Var) {
        this.f26435a = q91Var;
    }

    private void a(MethodCall methodCall, MethodChannel.Result result) {
        String str = (String) methodCall.argument("address");
        String str2 = (String) methodCall.argument("localeIdentifier");
        if (str == null || str.isEmpty()) {
            result.error("ARGUMENT_ERROR", "Supply a valid value for the 'address' parameter.", null);
        }
        try {
            List<Address> listB = this.f26435a.b(str, pw1.a(str2));
            if (listB != null && !listB.isEmpty()) {
                result.success(k5.c(listB));
                return;
            }
            result.error("NOT_FOUND", String.format("No coordinates found for '%s'", str), null);
        } catch (IOException unused) {
            result.error("IO_ERROR", String.format("A network error occurred trying to lookup the address ''.", str), null);
        }
    }

    private void b(MethodCall methodCall, MethodChannel.Result result) {
        double dDoubleValue = ((Double) methodCall.argument("latitude")).doubleValue();
        double dDoubleValue2 = ((Double) methodCall.argument("longitude")).doubleValue();
        try {
            List<Address> listC = this.f26435a.c(dDoubleValue, dDoubleValue2, pw1.a((String) methodCall.argument("localeIdentifier")));
            if (listC != null && !listC.isEmpty()) {
                result.success(k5.b(listC));
                return;
            }
            result.error("NOT_FOUND", String.format("No address information found for supplied coordinates (latitude: %f, longitude: %f).", Double.valueOf(dDoubleValue), Double.valueOf(dDoubleValue2)), null);
        } catch (IOException unused) {
            result.error("IO_ERROR", String.format("A network error occurred trying to lookup the supplied coordinates (latitude: %f, longitude: %f).", Double.valueOf(dDoubleValue), Double.valueOf(dDoubleValue2)), null);
        }
    }

    void c(BinaryMessenger binaryMessenger) {
        if (this.f26436b != null) {
            Log.wtf("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            d();
        }
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "flutter.baseflow.com/geocoding");
        this.f26436b = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    void d() {
        MethodChannel methodChannel = this.f26436b;
        if (methodChannel == null) {
            Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
        } else {
            methodChannel.setMethodCallHandler(null);
            this.f26436b = null;
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        if (str.equals("placemarkFromCoordinates")) {
            b(methodCall, result);
        } else if (str.equals("locationFromAddress")) {
            a(methodCall, result);
        } else {
            result.notImplemented();
        }
    }
}
