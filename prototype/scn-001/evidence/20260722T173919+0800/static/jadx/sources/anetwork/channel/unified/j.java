package anetwork.channel.unified;

import anetwork.channel.interceptor.Callback;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final anetwork.channel.entity.g f1867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Callback f1868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1869c;
    public volatile AtomicBoolean d = new AtomicBoolean();
    public volatile IUnifiedTask e = null;
    public volatile Future f = null;

    public j(anetwork.channel.entity.g gVar, Callback callback) {
        this.f1867a = gVar;
        this.f1869c = gVar.e;
        this.f1868b = callback;
    }

    public void a() {
        Future future = this.f;
        if (future != null) {
            future.cancel(true);
            this.f = null;
        }
    }

    public void b() {
        if (this.e != null) {
            this.e.cancel();
            this.e = null;
        }
    }
}
