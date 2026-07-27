package kotlinx.coroutines.flow;

import defpackage.l41;
import defpackage.ly0;
import defpackage.xv;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class e {
    public static final <T> ly0<T> a(ly0<? extends T> ly0Var, int i, BufferOverflow bufferOverflow) {
        int i2;
        BufferOverflow bufferOverflow2;
        boolean z = true;
        if (!(i >= 0 || i == -2 || i == -1)) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        }
        if (i == -1 && bufferOverflow != BufferOverflow.SUSPEND) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
        if (i == -1) {
            bufferOverflow2 = BufferOverflow.DROP_OLDEST;
            i2 = 0;
        } else {
            i2 = i;
            bufferOverflow2 = bufferOverflow;
        }
        return ly0Var instanceof l41 ? l41.a.a((l41) ly0Var, null, i2, bufferOverflow2, 1, null) : new xv(ly0Var, null, i2, bufferOverflow2, 2, null);
    }

    public static /* synthetic */ ly0 b(ly0 ly0Var, int i, BufferOverflow bufferOverflow, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return c.b(ly0Var, i, bufferOverflow);
    }
}
