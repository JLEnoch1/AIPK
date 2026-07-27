package defpackage;

import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes5.dex */
public final class o63 implements PluginRegistry.RequestPermissionsResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EventChannel.EventSink f24745a;

    public o63(EventChannel.EventSink eventSink) {
        this.f24745a = eventSink;
    }

    private final boolean a(int[] iArr) {
        if (iArr == null) {
            return false;
        }
        if (iArr.length == 0) {
            return false;
        }
        for (int i : iArr) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        pn1.f(strArr, "permissions");
        pn1.f(iArr, "grantResults");
        if (i != 200) {
            return false;
        }
        if (a(iArr)) {
            EventChannel.EventSink eventSink = this.f24745a;
            if (eventSink == null) {
                return true;
            }
            eventSink.success("PERMISSION_GRANTED");
            return true;
        }
        EventChannel.EventSink eventSink2 = this.f24745a;
        if (eventSink2 == null) {
            return true;
        }
        eventSink2.success("PERMISSION_NOT_GRANTED");
        return true;
    }
}
