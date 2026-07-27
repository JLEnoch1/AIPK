package defpackage;

import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: loaded from: classes5.dex */
class n64 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Vibrator f24504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f24506c;

    n64(Vibrator vibrator) {
        this.f24504a = vibrator;
        this.f24505b = vibrator.hasVibrator();
        this.f24506c = Build.VERSION.SDK_INT < 26;
    }

    private void a(int i) {
        if (this.f24505b) {
            if (this.f24506c) {
                this.f24504a.vibrate(i);
            } else {
                this.f24504a.vibrate(VibrationEffect.createOneShot(i, -1));
            }
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "success":
                a(50);
                result.success(null);
                break;
            case "selection":
                a(3);
                result.success(null);
                break;
            case "impact":
                a(1);
                result.success(null);
                break;
            case "medium":
                a(40);
                result.success(null);
                break;
            case "canVibrate":
                result.success(Boolean.valueOf(this.f24505b));
                break;
            case "error":
                a(500);
                result.success(null);
                break;
            case "heavy":
                a(100);
                result.success(null);
                break;
            case "light":
                a(10);
                result.success(null);
                break;
            case "vibrate":
                a(((Integer) methodCall.argument("duration")).intValue());
                result.success(null);
                break;
            case "warning":
                a(250);
                result.success(null);
                break;
            default:
                result.notImplemented();
                break;
        }
    }
}
