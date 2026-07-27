package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public interface lu<T> extends o40<T> {

    public static final class a {
        public static /* synthetic */ Object a(lu luVar, Object obj, Object obj2, int i, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i & 2) != 0) {
                obj2 = null;
            }
            return luVar.c(obj, obj2);
        }
    }

    Object c(T t, Object obj);

    @Override // defpackage.o40
    /* synthetic */ CoroutineContext getContext();

    Object h(Throwable th);

    void l(e31<? super Throwable, k34> e31Var);

    void o(T t, e31<? super Throwable, k34> e31Var);

    void p(CoroutineDispatcher coroutineDispatcher, T t);

    Object s(T t, Object obj, e31<? super Throwable, k34> e31Var);

    void v(Object obj);
}
