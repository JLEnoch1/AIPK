package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import androidx.annotation.Nullable;
import com.baseflow.geolocator.location.LocationServiceStatusReceiver;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;

/* JADX INFO: loaded from: classes2.dex */
public class py1 implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private EventChannel f25374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private Activity f25375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Context f25376c;

    @Nullable
    private LocationServiceStatusReceiver d;

    void a(@Nullable Activity activity) {
        this.f25375b = activity;
    }

    void b(Context context, BinaryMessenger binaryMessenger) {
        if (this.f25374a != null) {
            Log.w("LocationServiceHandler", "Setting a event call handler before the last was disposed.");
            c();
        }
        EventChannel eventChannel = new EventChannel(binaryMessenger, "flutter.baseflow.com/geolocator_service_updates");
        this.f25374a = eventChannel;
        eventChannel.setStreamHandler(this);
        this.f25376c = context;
    }

    void c() {
        EventChannel eventChannel = this.f25374a;
        if (eventChannel == null) {
            return;
        }
        eventChannel.setStreamHandler(null);
        this.f25374a = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.f25375b.unregisterReceiver(this.d);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        if (this.f25375b == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        LocationServiceStatusReceiver locationServiceStatusReceiver = new LocationServiceStatusReceiver(eventSink);
        this.d = locationServiceStatusReceiver;
        Activity activity = this.f25375b;
        if (activity == null) {
            return;
        }
        activity.registerReceiver(locationServiceStatusReceiver, intentFilter);
    }
}
