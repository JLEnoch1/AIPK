package defpackage;

import defpackage.yd3;

/* JADX INFO: loaded from: classes5.dex */
public final class ae3<S extends yd3<S>> {
    public static <S extends yd3<S>> Object a(Object obj) {
        return obj;
    }

    public static final S b(Object obj) {
        if (obj == a20.f1154a) {
            throw new IllegalStateException("Does not contain segment".toString());
        }
        if (obj != null) {
            return (S) obj;
        }
        throw new NullPointerException("null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
    }

    public static final boolean c(Object obj) {
        return obj == a20.f1154a;
    }
}
