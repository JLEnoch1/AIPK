package defpackage;

import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class i33 implements EventChannel.EventSink {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EventChannel.EventSink f22079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<Object> f22080b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22081c = false;

    private static class b {
        private b() {
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f22082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f22083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f22084c;

        c(String str, String str2, Object obj) {
            this.f22082a = str;
            this.f22083b = str2;
            this.f22084c = obj;
        }
    }

    i33() {
    }

    private void a(Object obj) {
        if (this.f22081c) {
            return;
        }
        this.f22080b.add(obj);
    }

    private void b() {
        if (this.f22079a == null) {
            return;
        }
        for (Object obj : this.f22080b) {
            if (obj instanceof b) {
                this.f22079a.endOfStream();
            } else if (obj instanceof c) {
                c cVar = (c) obj;
                this.f22079a.error(cVar.f22082a, cVar.f22083b, cVar.f22084c);
            } else {
                this.f22079a.success(obj);
            }
        }
        this.f22080b.clear();
    }

    public void c(EventChannel.EventSink eventSink) {
        this.f22079a = eventSink;
        b();
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void endOfStream() {
        a(new b());
        b();
        this.f22081c = true;
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void error(String str, String str2, Object obj) {
        a(new c(str, str2, obj));
        b();
    }

    @Override // io.flutter.plugin.common.EventChannel.EventSink
    public void success(Object obj) {
        a(obj);
        b();
    }
}
