package defpackage;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: loaded from: classes5.dex */
final class sq3 extends SharedFlowImpl<Integer> implements fp3<Integer> {
    public sq3(int i) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        a(Integer.valueOf(i));
    }

    public final boolean X(int i) {
        boolean zA;
        synchronized (this) {
            zA = a(Integer.valueOf(K().intValue() + i));
        }
        return zA;
    }
}
