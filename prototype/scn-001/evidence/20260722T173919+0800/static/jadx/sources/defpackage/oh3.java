package defpackage;

import java.util.Iterator;
import kotlin.coroutines.intrinsics.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class oh3<T> {
    public abstract Object a(T t, o40<? super k34> o40Var);

    public final Object b(nh3<? extends T> nh3Var, o40<? super k34> o40Var) {
        Object objD = d(nh3Var.iterator(), o40Var);
        return objD == b.d() ? objD : k34.f23233a;
    }

    public abstract Object d(Iterator<? extends T> it, o40<? super k34> o40Var);
}
