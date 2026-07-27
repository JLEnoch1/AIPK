package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class u02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u02 f26650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f26651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s02 f26652c;

    static {
        u02 u02Var = new u02();
        f26650a = u02Var;
        f26651b = bs3.e("kotlinx.coroutines.fast.service.loader", true);
        f26652c = u02Var.a();
    }

    private u02() {
    }

    private final s02 a() {
        Object next;
        s02 s02VarE;
        try {
            List<t02> listC = f26651b ? av0.f1922a.c() : SequencesKt___SequencesKt.x(SequencesKt__SequencesKt.c(ServiceLoader.load(t02.class, t02.class.getClassLoader()).iterator()));
            Iterator<T> it = listC.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((t02) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((t02) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            t02 t02Var = (t02) next;
            return (t02Var == null || (s02VarE = v02.e(t02Var, listC)) == null) ? v02.b(null, null, 3, null) : s02VarE;
        } catch (Throwable th) {
            return v02.b(th, null, 2, null);
        }
    }
}
