package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class yc1<T> extends WeakReference<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28375a;

    public yc1(T t, ReferenceQueue<T> referenceQueue) {
        super(t, referenceQueue);
        this.f28375a = t != null ? t.hashCode() : 0;
    }
}
