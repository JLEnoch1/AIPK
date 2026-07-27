package defpackage;

import androidx.core.app.NotificationCompat;
import io.flutter.plugin.common.EventChannel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class np0 implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventChannel f24622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EventChannel.EventSink f24623b;

    public np0(EventChannel eventChannel) {
        pn1.f(eventChannel, "eventChannel");
        this.f24622a = eventChannel;
        eventChannel.setStreamHandler(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(np0 np0Var, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = new HashMap();
        }
        np0Var.c(str, map);
    }

    public final void a() {
        EventChannel.EventSink eventSink = this.f24623b;
        if (eventSink != null) {
            eventSink.endOfStream();
            onCancel(null);
        }
        this.f24622a.setStreamHandler(null);
    }

    public final void b(String str, String str2, Object obj) {
        EventChannel.EventSink eventSink = this.f24623b;
        if (eventSink != null) {
            eventSink.error(str, str2, obj);
        }
    }

    public final void c(String str, Map<String, ? extends Object> map) {
        pn1.f(str, "method");
        pn1.f(map, "arguments");
        EventChannel.EventSink eventSink = this.f24623b;
        if (eventSink != null) {
            eventSink.success(b0.o(map, new Pair(NotificationCompat.CATEGORY_EVENT, str)));
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.f24623b = null;
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.f24623b = eventSink;
    }
}
