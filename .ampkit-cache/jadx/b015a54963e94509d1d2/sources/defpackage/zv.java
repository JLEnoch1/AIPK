package defpackage;

import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
public final class zv {
    public static final <E> vv<E> a(int i, BufferOverflow bufferOverflow, e31<? super E, k34> e31Var) {
        if (i == -2) {
            return new ue(bufferOverflow == BufferOverflow.SUSPEND ? vv.a0.a() : 1, bufferOverflow, e31Var);
        }
        if (i != -1) {
            return i != 0 ? i != Integer.MAX_VALUE ? (i == 1 && bufferOverflow == BufferOverflow.DROP_OLDEST) ? new i20(e31Var) : new ue(i, bufferOverflow, e31Var) : new xu1(e31Var) : bufferOverflow == BufferOverflow.SUSPEND ? new a63(e31Var) : new ue(1, bufferOverflow, e31Var);
        }
        if ((bufferOverflow != BufferOverflow.SUSPEND ? 0 : 1) != 0) {
            return new i20(e31Var);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
    }

    public static /* synthetic */ vv b(int i, BufferOverflow bufferOverflow, e31 e31Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            e31Var = null;
        }
        return a(i, bufferOverflow, e31Var);
    }
}
