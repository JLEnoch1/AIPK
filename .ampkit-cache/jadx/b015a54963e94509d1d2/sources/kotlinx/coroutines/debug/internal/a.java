package kotlinx.coroutines.debug.internal;

import defpackage.pn1;
import defpackage.sr3;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final sr3 f23545a = new sr3("REHASH");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f23546b = new d(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f23547c = new d(Boolean.TRUE);

    /* JADX INFO: Access modifiers changed from: private */
    public static final d d(Object obj) {
        return obj == null ? f23546b : pn1.a(obj, Boolean.TRUE) ? f23547c : new d(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void e() {
        throw new UnsupportedOperationException("not implemented");
    }
}
