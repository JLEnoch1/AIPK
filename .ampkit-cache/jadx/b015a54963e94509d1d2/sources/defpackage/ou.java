package defpackage;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes5.dex */
public final class ou {
    public static final void a(lu<?> luVar, zj0 zj0Var) {
        luVar.l(new ak0(zj0Var));
    }

    public static final <T> mu<T> b(o40<? super T> o40Var) {
        if (!(o40Var instanceof dj0)) {
            return new mu<>(o40Var, 1);
        }
        mu<T> muVarJ = ((dj0) o40Var).j();
        if (muVarJ != null) {
            if (!muVarJ.J()) {
                muVarJ = null;
            }
            if (muVarJ != null) {
                return muVarJ;
            }
        }
        return new mu<>(o40Var, 2);
    }

    public static final void c(lu<?> luVar, LockFreeLinkedListNode lockFreeLinkedListNode) {
        luVar.l(new u53(lockFreeLinkedListNode));
    }
}
