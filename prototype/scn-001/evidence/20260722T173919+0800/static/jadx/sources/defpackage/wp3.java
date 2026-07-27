package defpackage;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.util.Log;
import androidx.annotation.Nullable;
import com.baseflow.geolocator.errors.ErrorCodes;
import com.baseflow.geolocator.errors.PermissionUndefinedException;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class wp3 implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u91 f27527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final is2 f27528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private EventChannel f27529c;

    @Nullable
    private Context d;

    @Nullable
    private Activity e;

    @Nullable
    private ex1 f;

    public wp3(u91 u91Var, is2 is2Var) {
        this.f27527a = u91Var;
        this.f27528b = is2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(EventChannel.EventSink eventSink, Location location) {
        eventSink.success(gy1.a(location));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(EventChannel.EventSink eventSink, ErrorCodes errorCodes) {
        eventSink.error(errorCodes.toString(), errorCodes.toDescription(), null);
    }

    void e(@Nullable Activity activity) {
        this.e = activity;
    }

    void f(Context context, BinaryMessenger binaryMessenger) {
        if (this.f27529c != null) {
            Log.w("StreamHandlerImpl", "Setting a event call handler before the last was disposed.");
            g();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger, "flutter.baseflow.com/geolocator_updates");
        this.f27529c = eventChannel;
        eventChannel.setStreamHandler(this);
        this.d = context;
    }

    void g() {
        EventChannel eventChannel = this.f27529c;
        if (eventChannel == null) {
            Log.d("StreamHandlerImpl", "Tried to stop listening when no MethodChannel had been initialized.");
        } else {
            eventChannel.setStreamHandler(null);
            this.f27529c = null;
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        ex1 ex1Var = this.f;
        if (ex1Var != null) {
            this.f27527a.f(ex1Var);
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, final EventChannel.EventSink eventSink) {
        try {
            if (!this.f27528b.d(this.d)) {
                ErrorCodes errorCodes = ErrorCodes.permissionDenied;
                eventSink.error(errorCodes.toString(), errorCodes.toDescription(), null);
                return;
            }
            Map map = (Map) obj;
            ex1 ex1VarA = this.f27527a.a(this.d, Boolean.TRUE.equals(Boolean.valueOf((map == null || map.get("forceLocationManager") == null) ? false : ((Boolean) map.get("forceLocationManager")).booleanValue())), hy1.d(map));
            this.f = ex1VarA;
            this.f27527a.e(ex1VarA, this.e, new ly2() { // from class: up3
                @Override // defpackage.ly2
                public final void a(Location location) {
                    wp3.c(eventSink, location);
                }
            }, new gp0() { // from class: vp3
                @Override // defpackage.gp0
                public final void a(ErrorCodes errorCodes2) {
                    wp3.d(eventSink, errorCodes2);
                }
            });
        } catch (PermissionUndefinedException unused) {
            ErrorCodes errorCodes2 = ErrorCodes.permissionDefinitionsNotFound;
            eventSink.error(errorCodes2.toString(), errorCodes2.toDescription(), null);
        }
    }
}
