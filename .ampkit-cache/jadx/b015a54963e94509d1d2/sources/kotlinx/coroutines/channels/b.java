package kotlinx.coroutines.channels;

import defpackage.o40;
import defpackage.qe3;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final void b(ReceiveChannel<?> receiveChannel, Throwable th) {
        ChannelsKt__Channels_commonKt.a(receiveChannel, th);
    }

    public static final <E, C extends qe3<? super E>> Object s(ReceiveChannel<? extends E> receiveChannel, C c2, o40<? super C> o40Var) {
        return ChannelsKt__DeprecatedKt.r(receiveChannel, c2, o40Var);
    }

    public static final <E, C extends Collection<? super E>> Object t(ReceiveChannel<? extends E> receiveChannel, C c2, o40<? super C> o40Var) {
        return ChannelsKt__DeprecatedKt.s(receiveChannel, c2, o40Var);
    }

    public static final <E> Object u(ReceiveChannel<? extends E> receiveChannel, o40<? super List<? extends E>> o40Var) {
        return ChannelsKt__Channels_commonKt.d(receiveChannel, o40Var);
    }

    public static final <K, V, M extends Map<? super K, ? super V>> Object v(ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, M m, o40<? super M> o40Var) {
        return ChannelsKt__DeprecatedKt.t(receiveChannel, m, o40Var);
    }
}
