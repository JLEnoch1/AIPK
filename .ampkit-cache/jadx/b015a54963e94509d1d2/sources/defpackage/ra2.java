package defpackage;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.errors.PermissionUndefinedException;
import com.baseflow.geolocator.location.LocationAccuracyStatus;
import com.baseflow.geolocator.permission.LocationPermission;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class ra2 implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final is2 f25852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u91 f25853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bx1 f25854c;

    @Nullable
    private Context d;

    @Nullable
    private Activity e;

    @Nullable
    private MethodChannel f;

    ra2(is2 is2Var, u91 u91Var, bx1 bx1Var) {
        this.f25852a = is2Var;
        this.f25853b = u91Var;
        this.f25854c = bx1Var;
    }

    private void h(final MethodChannel.Result result, Context context) {
        LocationAccuracyStatus locationAccuracyStatusA = this.f25854c.a(context, new gp0() { // from class: ma2
            @Override // defpackage.gp0
            public final void a(ErrorCodes errorCodes) {
                ra2.i(result, errorCodes);
            }
        });
        if (result != null) {
            result.success(Integer.valueOf(locationAccuracyStatusA.ordinal()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(MethodChannel.Result result, ErrorCodes errorCodes) {
        result.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(boolean[] zArr, ex1 ex1Var, MethodChannel.Result result, Location location) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.f25853b.f(ex1Var);
        result.success(gy1.a(location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(boolean[] zArr, ex1 ex1Var, MethodChannel.Result result, ErrorCodes errorCodes) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.f25853b.f(ex1Var);
        result.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(MethodChannel.Result result, Location location) {
        result.success(gy1.a(location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m(MethodChannel.Result result, ErrorCodes errorCodes) {
        result.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(MethodChannel.Result result, LocationPermission locationPermission) {
        result.success(Integer.valueOf(locationPermission.toInt()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(MethodChannel.Result result, ErrorCodes errorCodes) {
        result.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }

    private void p(MethodChannel.Result result) {
        try {
            result.success(Integer.valueOf(this.f25852a.a(this.d).toInt()));
        } catch (PermissionUndefinedException unused) {
            ErrorCodes errorCodes = ErrorCodes.permissionDefinitionsNotFound;
            result.error(errorCodes.toString(), errorCodes.toDescription(), null);
        }
    }

    private void q(MethodCall methodCall, final MethodChannel.Result result) {
        try {
            if (!this.f25852a.d(this.d)) {
                ErrorCodes errorCodes = ErrorCodes.permissionDenied;
                result.error(errorCodes.toString(), errorCodes.toDescription(), null);
            } else {
                Map map = (Map) methodCall.arguments;
                final boolean[] zArr = {false};
                final ex1 ex1VarA = this.f25853b.a(this.d, (map == null || map.get("forceLocationManager") == null) ? false : ((Boolean) map.get("forceLocationManager")).booleanValue(), hy1.d(map));
                this.f25853b.e(ex1VarA, this.e, new ly2() { // from class: pa2
                    @Override // defpackage.ly2
                    public final void a(Location location) {
                        this.f25193a.j(zArr, ex1VarA, result, location);
                    }
                }, new gp0() { // from class: qa2
                    @Override // defpackage.gp0
                    public final void a(ErrorCodes errorCodes2) {
                        this.f25497a.k(zArr, ex1VarA, result, errorCodes2);
                    }
                });
            }
        } catch (PermissionUndefinedException unused) {
            ErrorCodes errorCodes2 = ErrorCodes.permissionDefinitionsNotFound;
            result.error(errorCodes2.toString(), errorCodes2.toDescription(), null);
        }
    }

    private void r(MethodCall methodCall, final MethodChannel.Result result) {
        try {
            if (this.f25852a.d(this.d)) {
                Boolean bool = (Boolean) methodCall.argument("forceLocationManager");
                this.f25853b.b(this.d, bool != null && bool.booleanValue(), new ly2() { // from class: ka2
                    @Override // defpackage.ly2
                    public final void a(Location location) {
                        ra2.l(result, location);
                    }
                }, new gp0() { // from class: la2
                    @Override // defpackage.gp0
                    public final void a(ErrorCodes errorCodes) {
                        ra2.m(result, errorCodes);
                    }
                });
            } else {
                ErrorCodes errorCodes = ErrorCodes.permissionDenied;
                result.error(errorCodes.toString(), errorCodes.toDescription(), null);
            }
        } catch (PermissionUndefinedException unused) {
            ErrorCodes errorCodes2 = ErrorCodes.permissionDefinitionsNotFound;
            result.error(errorCodes2.toString(), errorCodes2.toDescription(), null);
        }
    }

    private void s(MethodChannel.Result result) {
        this.f25853b.d(this.d, new u01(result));
    }

    private void t(final MethodChannel.Result result) {
        try {
            this.f25852a.f(this.e, new js2() { // from class: na2
                @Override // defpackage.js2
                public final void a(LocationPermission locationPermission) {
                    ra2.n(result, locationPermission);
                }
            }, new gp0() { // from class: oa2
                @Override // defpackage.gp0
                public final void a(ErrorCodes errorCodes) {
                    ra2.o(result, errorCodes);
                }
            });
        } catch (PermissionUndefinedException unused) {
            ErrorCodes errorCodes = ErrorCodes.permissionDefinitionsNotFound;
            result.error(errorCodes.toString(), errorCodes.toDescription(), null);
        }
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        switch (str) {
            case "getCurrentPosition":
                q(methodCall, result);
                break;
            case "getLastKnownPosition":
                r(methodCall, result);
                break;
            case "openLocationSettings":
                result.success(Boolean.valueOf(u54.b(this.d)));
                break;
            case "openAppSettings":
                result.success(Boolean.valueOf(u54.a(this.d)));
                break;
            case "isLocationServiceEnabled":
                s(result);
                break;
            case "checkPermission":
                p(result);
                break;
            case "requestPermission":
                t(result);
                break;
            case "getLocationAccuracy":
                h(result, this.d);
                break;
            default:
                result.notImplemented();
                break;
        }
    }

    void u(@Nullable Activity activity) {
        this.e = activity;
    }

    void v(Context context, BinaryMessenger binaryMessenger) {
        if (this.f != null) {
            Log.w("MethodCallHandlerImpl", "Setting a method call handler before the last was disposed.");
            w();
        }
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "flutter.baseflow.com/geolocator");
        this.f = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.d = context;
    }

    void w() {
        MethodChannel methodChannel = this.f;
        if (methodChannel == null) {
            Log.d("MethodCallHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
        } else {
            methodChannel.setMethodCallHandler(null);
            this.f = null;
        }
    }
}
