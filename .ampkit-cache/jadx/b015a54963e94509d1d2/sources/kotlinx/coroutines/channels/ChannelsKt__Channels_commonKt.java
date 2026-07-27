package kotlinx.coroutines.channels;

import defpackage.cl1;
import defpackage.e31;
import defpackage.k34;
import defpackage.o40;
import defpackage.oq0;
import defpackage.p83;
import defpackage.tp;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.n;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class ChannelsKt__Channels_commonKt {
    public static final void a(ReceiveChannel<?> receiveChannel, Throwable th) {
        if (th != null) {
            cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionA == null) {
                cancellationExceptionA = oq0.a("Channel was consumed, consumer had failed", th);
            }
        }
        receiveChannel.b(cancellationExceptionA);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:26:0x0066, B:28:0x006e, B:29:0x0079), top: B:40:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #0 {all -> 0x0087, blocks: (B:26:0x0066, B:28:0x006e, B:29:0x0079), top: B:40:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0062 -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object b(tp<E> tpVar, e31<? super E, k34> e31Var, o40<? super k34> o40Var) throws Throwable {
        ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$3;
        ReceiveChannel<E> receiveChannel;
        Throwable th;
        ReceiveChannel<E> receiveChannel2;
        ChannelIterator it;
        Object objA;
        if (o40Var instanceof ChannelsKt__Channels_commonKt$consumeEach$3) {
            channelsKt__Channels_commonKt$consumeEach$3 = (ChannelsKt__Channels_commonKt$consumeEach$3) o40Var;
            int i = channelsKt__Channels_commonKt$consumeEach$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$consumeEach$3.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__Channels_commonKt$consumeEach$3 = new ChannelsKt__Channels_commonKt$consumeEach$3(o40Var);
            }
        }
        Object obj = channelsKt__Channels_commonKt$consumeEach$3.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__Channels_commonKt$consumeEach$3.label;
        if (i2 == 0) {
            p83.b(obj);
            ReceiveChannel<E> receiveChannelE = tpVar.e();
            try {
                receiveChannel2 = receiveChannelE;
                it = receiveChannelE.iterator();
                channelsKt__Channels_commonKt$consumeEach$3.L$0 = e31Var;
                channelsKt__Channels_commonKt$consumeEach$3.L$1 = receiveChannel2;
                channelsKt__Channels_commonKt$consumeEach$3.L$2 = it;
                channelsKt__Channels_commonKt$consumeEach$3.label = 1;
                objA = it.a(channelsKt__Channels_commonKt$consumeEach$3);
                if (objA != objD) {
                }
            } catch (Throwable th2) {
                receiveChannel = receiveChannelE;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__Channels_commonKt$consumeEach$3.L$2;
            receiveChannel = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$3.L$1;
            e31<? super E, k34> e31Var2 = (e31) channelsKt__Channels_commonKt$consumeEach$3.L$0;
            try {
                p83.b(obj);
                ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$32 = channelsKt__Channels_commonKt$consumeEach$3;
                ReceiveChannel<E> receiveChannel3 = receiveChannel;
                e31Var = e31Var2;
                Object obj2 = objD;
                ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$33 = channelsKt__Channels_commonKt$consumeEach$32;
                try {
                    if (!((Boolean) obj).booleanValue()) {
                        e31Var.invoke((Object) it.next());
                        receiveChannel2 = receiveChannel3;
                        channelsKt__Channels_commonKt$consumeEach$3 = channelsKt__Channels_commonKt$consumeEach$33;
                        objD = obj2;
                        try {
                            channelsKt__Channels_commonKt$consumeEach$3.L$0 = e31Var;
                            channelsKt__Channels_commonKt$consumeEach$3.L$1 = receiveChannel2;
                            channelsKt__Channels_commonKt$consumeEach$3.L$2 = it;
                            channelsKt__Channels_commonKt$consumeEach$3.label = 1;
                            objA = it.a(channelsKt__Channels_commonKt$consumeEach$3);
                            if (objA != objD) {
                                return objD;
                            }
                            channelsKt__Channels_commonKt$consumeEach$32 = channelsKt__Channels_commonKt$consumeEach$3;
                            receiveChannel3 = receiveChannel2;
                            obj = objA;
                            Object obj22 = objD;
                            ChannelsKt__Channels_commonKt$consumeEach$3 channelsKt__Channels_commonKt$consumeEach$332 = channelsKt__Channels_commonKt$consumeEach$32;
                            if (!((Boolean) obj).booleanValue()) {
                                k34 k34Var = k34.f23233a;
                                cl1.b(1);
                                ReceiveChannel.DefaultImpls.a(receiveChannel3, null, 1, null);
                                cl1.a(1);
                                return k34.f23233a;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            receiveChannel = receiveChannel2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    receiveChannel = receiveChannel3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        cl1.b(1);
        ReceiveChannel.DefaultImpls.a(receiveChannel, null, 1, null);
        cl1.a(1);
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object c(ReceiveChannel<? extends E> receiveChannel, e31<? super E, k34> e31Var, o40<? super k34> o40Var) {
        ChannelsKt__Channels_commonKt$consumeEach$1 channelsKt__Channels_commonKt$consumeEach$1;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        ChannelIterator it;
        e31<? super E, k34> e31Var2;
        Object objA;
        if (o40Var instanceof ChannelsKt__Channels_commonKt$consumeEach$1) {
            channelsKt__Channels_commonKt$consumeEach$1 = (ChannelsKt__Channels_commonKt$consumeEach$1) o40Var;
            int i = channelsKt__Channels_commonKt$consumeEach$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$consumeEach$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__Channels_commonKt$consumeEach$1 = new ChannelsKt__Channels_commonKt$consumeEach$1(o40Var);
            }
        }
        Object obj = channelsKt__Channels_commonKt$consumeEach$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__Channels_commonKt$consumeEach$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                e31Var2 = e31Var;
                channelsKt__Channels_commonKt$consumeEach$1.L$0 = e31Var2;
                channelsKt__Channels_commonKt$consumeEach$1.L$1 = receiveChannel2;
                channelsKt__Channels_commonKt$consumeEach$1.L$2 = it;
                channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                objA = it.a(channelsKt__Channels_commonKt$consumeEach$1);
                if (objA != objD) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__Channels_commonKt$consumeEach$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__Channels_commonKt$consumeEach$1.L$1;
            e31<? super E, k34> e31Var3 = (e31) channelsKt__Channels_commonKt$consumeEach$1.L$0;
            try {
                p83.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    e31Var3.invoke((Object) it.next());
                    e31Var2 = e31Var3;
                    channelsKt__Channels_commonKt$consumeEach$1.L$0 = e31Var2;
                    channelsKt__Channels_commonKt$consumeEach$1.L$1 = receiveChannel2;
                    channelsKt__Channels_commonKt$consumeEach$1.L$2 = it;
                    channelsKt__Channels_commonKt$consumeEach$1.label = 1;
                    objA = it.a(channelsKt__Channels_commonKt$consumeEach$1);
                    if (objA != objD) {
                        return objD;
                    }
                    e31Var3 = e31Var2;
                    obj = objA;
                    if (!((Boolean) obj).booleanValue()) {
                        k34 k34Var = k34.f23233a;
                        cl1.b(1);
                        b.b(receiveChannel2, null);
                        cl1.a(1);
                        return k34.f23233a;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    cl1.b(1);
                    b.b(receiveChannel2, th);
                    cl1.a(1);
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[Catch: all -> 0x0039, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0067, B:27:0x006f, B:28:0x0078), top: B:43:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0067, B:27:0x006f, B:28:0x0078), top: B:43:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E> Object d(ReceiveChannel<? extends E> receiveChannel, o40<? super List<? extends E>> o40Var) {
        ChannelsKt__Channels_commonKt$toList$1 channelsKt__Channels_commonKt$toList$1;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        List list;
        ChannelIterator it;
        ?? r4;
        Object objA;
        if (o40Var instanceof ChannelsKt__Channels_commonKt$toList$1) {
            channelsKt__Channels_commonKt$toList$1 = (ChannelsKt__Channels_commonKt$toList$1) o40Var;
            int i = channelsKt__Channels_commonKt$toList$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__Channels_commonKt$toList$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__Channels_commonKt$toList$1 = new ChannelsKt__Channels_commonKt$toList$1(o40Var);
            }
        }
        Object obj = channelsKt__Channels_commonKt$toList$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__Channels_commonKt$toList$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                List listC = n.c();
                list = listC;
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                r4 = listC;
                channelsKt__Channels_commonKt$toList$1.L$0 = list;
                channelsKt__Channels_commonKt$toList$1.L$1 = r4;
                channelsKt__Channels_commonKt$toList$1.L$2 = receiveChannel2;
                channelsKt__Channels_commonKt$toList$1.L$3 = it;
                channelsKt__Channels_commonKt$toList$1.label = 1;
                objA = it.a(channelsKt__Channels_commonKt$toList$1);
                if (objA != objD) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__Channels_commonKt$toList$1.L$3;
            ReceiveChannel<? extends E> receiveChannel3 = (ReceiveChannel) channelsKt__Channels_commonKt$toList$1.L$2;
            List list2 = (List) channelsKt__Channels_commonKt$toList$1.L$1;
            List list3 = (List) channelsKt__Channels_commonKt$toList$1.L$0;
            try {
                p83.b(obj);
                ?? r42 = list2;
                List list4 = list3;
                if (!((Boolean) obj).booleanValue()) {
                    r42.add(it.next());
                    receiveChannel2 = receiveChannel3;
                    r4 = r42;
                    list = list4;
                    try {
                        channelsKt__Channels_commonKt$toList$1.L$0 = list;
                        channelsKt__Channels_commonKt$toList$1.L$1 = r4;
                        channelsKt__Channels_commonKt$toList$1.L$2 = receiveChannel2;
                        channelsKt__Channels_commonKt$toList$1.L$3 = it;
                        channelsKt__Channels_commonKt$toList$1.label = 1;
                        objA = it.a(channelsKt__Channels_commonKt$toList$1);
                        if (objA != objD) {
                            return objD;
                        }
                        receiveChannel3 = receiveChannel2;
                        obj = objA;
                        r42 = r4;
                        list4 = list;
                        if (!((Boolean) obj).booleanValue()) {
                            k34 k34Var = k34.f23233a;
                            b.b(receiveChannel3, null);
                            return n.a(list4);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            b.b(receiveChannel2, th);
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                receiveChannel2 = receiveChannel3;
                throw th;
            }
        }
    }
}
