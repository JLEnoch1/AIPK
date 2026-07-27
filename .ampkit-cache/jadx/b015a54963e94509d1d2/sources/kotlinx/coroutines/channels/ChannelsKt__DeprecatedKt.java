package kotlinx.coroutines.channels;

import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.qe3;
import defpackage.rp;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class ChannelsKt__DeprecatedKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object a(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$any$1 channelsKt__DeprecatedKt$any$1;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$any$1) {
            channelsKt__DeprecatedKt$any$1 = (ChannelsKt__DeprecatedKt$any$1) o40Var;
            int i = channelsKt__DeprecatedKt$any$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$any$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$any$1 = new ChannelsKt__DeprecatedKt$any$1(o40Var);
            }
        }
        Object objA = channelsKt__DeprecatedKt$any$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$any$1.label;
        try {
            if (i2 == 0) {
                p83.b(objA);
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$any$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$any$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$any$1);
                if (objA == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannel = (ReceiveChannel) channelsKt__DeprecatedKt$any$1.L$0;
                p83.b(objA);
            }
            b.b(receiveChannel, null);
            return objA;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0060, B:27:0x0068, B:28:0x0072), top: B:41:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0060, B:27:0x0068, B:28:0x0072), top: B:41:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0060). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object b(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$count$1 channelsKt__DeprecatedKt$count$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        Ref$IntRef ref$IntRef;
        ReceiveChannel receiveChannel3;
        ChannelIterator it;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$count$1) {
            channelsKt__DeprecatedKt$count$1 = (ChannelsKt__DeprecatedKt$count$1) o40Var;
            int i = channelsKt__DeprecatedKt$count$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$count$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$count$1 = new ChannelsKt__DeprecatedKt$count$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$count$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$count$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                ref$IntRef = new Ref$IntRef();
                receiveChannel3 = receiveChannel;
                it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$count$1.L$0 = ref$IntRef;
                channelsKt__DeprecatedKt$count$1.L$1 = receiveChannel3;
                channelsKt__DeprecatedKt$count$1.L$2 = it;
                channelsKt__DeprecatedKt$count$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$count$1);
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
            it = (ChannelIterator) channelsKt__DeprecatedKt$count$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$count$1.L$1;
            ref$IntRef = (Ref$IntRef) channelsKt__DeprecatedKt$count$1.L$0;
            try {
                p83.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    it.next();
                    ref$IntRef.element++;
                    receiveChannel3 = receiveChannel2;
                    try {
                        channelsKt__DeprecatedKt$count$1.L$0 = ref$IntRef;
                        channelsKt__DeprecatedKt$count$1.L$1 = receiveChannel3;
                        channelsKt__DeprecatedKt$count$1.L$2 = it;
                        channelsKt__DeprecatedKt$count$1.label = 1;
                        objA = it.a(channelsKt__DeprecatedKt$count$1);
                        if (objA != objD) {
                            return objD;
                        }
                        receiveChannel2 = receiveChannel3;
                        obj = objA;
                        if (!((Boolean) obj).booleanValue()) {
                            k34 k34Var = k34.f23233a;
                            b.b(receiveChannel2, null);
                            return rp.b(ref$IntRef.element);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel3;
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
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0064, B:27:0x006c, B:33:0x007d, B:34:0x0094), top: B:46:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0064, B:27:0x006c, B:33:0x007d, B:34:0x0094), top: B:46:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:25:0x0064). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object c(ReceiveChannel receiveChannel, int i, o40 o40Var) {
        ChannelsKt__DeprecatedKt$elementAt$1 channelsKt__DeprecatedKt$elementAt$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        int i2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$elementAt$1) {
            channelsKt__DeprecatedKt$elementAt$1 = (ChannelsKt__DeprecatedKt$elementAt$1) o40Var;
            int i3 = channelsKt__DeprecatedKt$elementAt$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$elementAt$1.label = i3 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$elementAt$1 = new ChannelsKt__DeprecatedKt$elementAt$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$elementAt$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i4 = channelsKt__DeprecatedKt$elementAt$1.label;
        try {
            if (i4 == 0) {
                p83.b(obj);
                if (i < 0) {
                    throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i + '.');
                }
                it = receiveChannel.iterator();
                i2 = 0;
                channelsKt__DeprecatedKt$elementAt$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$elementAt$1.L$1 = it;
                channelsKt__DeprecatedKt$elementAt$1.I$0 = i;
                channelsKt__DeprecatedKt$elementAt$1.I$1 = i2;
                channelsKt__DeprecatedKt$elementAt$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$elementAt$1);
                if (objA != objD) {
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = channelsKt__DeprecatedKt$elementAt$1.I$1;
                i = channelsKt__DeprecatedKt$elementAt$1.I$0;
                ChannelIterator channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$elementAt$1.L$1;
                receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$elementAt$1.L$0;
                try {
                    p83.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        Object next = channelIterator.next();
                        int i6 = i5 + 1;
                        if (i == i5) {
                            b.b(receiveChannel2, null);
                            return next;
                        }
                        it = channelIterator;
                        receiveChannel = receiveChannel2;
                        i2 = i6;
                        channelsKt__DeprecatedKt$elementAt$1.L$0 = receiveChannel;
                        channelsKt__DeprecatedKt$elementAt$1.L$1 = it;
                        channelsKt__DeprecatedKt$elementAt$1.I$0 = i;
                        channelsKt__DeprecatedKt$elementAt$1.I$1 = i2;
                        channelsKt__DeprecatedKt$elementAt$1.label = 1;
                        objA = it.a(channelsKt__DeprecatedKt$elementAt$1);
                        if (objA != objD) {
                            return objD;
                        }
                        receiveChannel2 = receiveChannel;
                        i5 = i2;
                        channelIterator = it;
                        obj = objA;
                        if (!((Boolean) obj).booleanValue()) {
                            throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i + '.');
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        b.b(receiveChannel2, th);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            receiveChannel2 = receiveChannel;
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #0 {all -> 0x0087, blocks: (B:27:0x006a, B:29:0x0072, B:23:0x0054, B:22:0x004f), top: B:43:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0065 -> B:27:0x006a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object d(ReceiveChannel receiveChannel, int i, o40 o40Var) {
        ChannelsKt__DeprecatedKt$elementAtOrNull$1 channelsKt__DeprecatedKt$elementAtOrNull$1;
        ChannelIterator it;
        int i2;
        Throwable th;
        ReceiveChannel receiveChannel2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$elementAtOrNull$1) {
            channelsKt__DeprecatedKt$elementAtOrNull$1 = (ChannelsKt__DeprecatedKt$elementAtOrNull$1) o40Var;
            int i3 = channelsKt__DeprecatedKt$elementAtOrNull$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$elementAtOrNull$1.label = i3 - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$elementAtOrNull$1 = new ChannelsKt__DeprecatedKt$elementAtOrNull$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$elementAtOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i4 = channelsKt__DeprecatedKt$elementAtOrNull$1.label;
        if (i4 == 0) {
            p83.b(obj);
            if (i < 0) {
                b.b(receiveChannel, null);
                return null;
            }
            try {
                it = receiveChannel.iterator();
                i2 = 0;
                channelsKt__DeprecatedKt$elementAtOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$elementAtOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$elementAtOrNull$1.I$0 = i;
                channelsKt__DeprecatedKt$elementAtOrNull$1.I$1 = i2;
                channelsKt__DeprecatedKt$elementAtOrNull$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$elementAtOrNull$1);
                if (objA != objD) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = channelsKt__DeprecatedKt$elementAtOrNull$1.I$1;
            i = channelsKt__DeprecatedKt$elementAtOrNull$1.I$0;
            ChannelIterator channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$elementAtOrNull$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$elementAtOrNull$1.L$0;
            try {
                p83.b(obj);
                i2 = i5;
                receiveChannel = receiveChannel2;
                Object obj2 = objD;
                ChannelsKt__DeprecatedKt$elementAtOrNull$1 channelsKt__DeprecatedKt$elementAtOrNull$12 = channelsKt__DeprecatedKt$elementAtOrNull$1;
                ChannelIterator channelIterator2 = channelIterator;
                if (!((Boolean) obj).booleanValue()) {
                    Object next = channelIterator2.next();
                    int i6 = i2 + 1;
                    if (i == i2) {
                        b.b(receiveChannel, null);
                        return next;
                    }
                    it = channelIterator2;
                    channelsKt__DeprecatedKt$elementAtOrNull$1 = channelsKt__DeprecatedKt$elementAtOrNull$12;
                    objD = obj2;
                    i2 = i6;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.L$0 = receiveChannel;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.L$1 = it;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.I$0 = i;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.I$1 = i2;
                    channelsKt__DeprecatedKt$elementAtOrNull$1.label = 1;
                    objA = it.a(channelsKt__DeprecatedKt$elementAtOrNull$1);
                    if (objA != objD) {
                        return objD;
                    }
                    ChannelsKt__DeprecatedKt$elementAtOrNull$1 channelsKt__DeprecatedKt$elementAtOrNull$13 = channelsKt__DeprecatedKt$elementAtOrNull$1;
                    channelIterator2 = it;
                    obj = objA;
                    obj2 = objD;
                    channelsKt__DeprecatedKt$elementAtOrNull$12 = channelsKt__DeprecatedKt$elementAtOrNull$13;
                    if (!((Boolean) obj).booleanValue()) {
                        b.b(receiveChannel, null);
                        return null;
                    }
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
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0062, code lost:
    
        r8 = r0;
        r0 = r1;
        r1 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x009d, TryCatch #2 {all -> 0x009d, blocks: (B:25:0x0062, B:29:0x0075, B:31:0x007d, B:33:0x0083, B:37:0x0096, B:24:0x005e), top: B:49:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096 A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #2 {all -> 0x009d, blocks: (B:25:0x0062, B:29:0x0075, B:31:0x007d, B:33:0x0083, B:37:0x0096, B:24:0x005e), top: B:49:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [qe3] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object, qe3] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object e(ReceiveChannel receiveChannel, qe3 qe3Var, o40 o40Var) {
        ChannelsKt__DeprecatedKt$filterNotNullTo$3 channelsKt__DeprecatedKt$filterNotNullTo$3;
        ChannelsKt__DeprecatedKt$filterNotNullTo$3 channelsKt__DeprecatedKt$filterNotNullTo$32;
        ChannelIterator channelIterator;
        ChannelIterator it;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$filterNotNullTo$3) {
            channelsKt__DeprecatedKt$filterNotNullTo$3 = (ChannelsKt__DeprecatedKt$filterNotNullTo$3) o40Var;
            int i = channelsKt__DeprecatedKt$filterNotNullTo$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$filterNotNullTo$3.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$filterNotNullTo$3 = new ChannelsKt__DeprecatedKt$filterNotNullTo$3(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$filterNotNullTo$3.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$filterNotNullTo$3.label;
        if (i2 != 0) {
            try {
                if (i2 == 1) {
                    ChannelIterator channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$filterNotNullTo$3.L$2;
                    ReceiveChannel receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$filterNotNullTo$3.L$1;
                    qe3 qe3Var2 = (qe3) channelsKt__DeprecatedKt$filterNotNullTo$3.L$0;
                    p83.b(obj);
                    channelsKt__DeprecatedKt$filterNotNullTo$32 = channelsKt__DeprecatedKt$filterNotNullTo$3;
                    channelIterator = channelIterator2;
                    receiveChannel = receiveChannel2;
                    qe3Var = qe3Var2;
                    Object obj2 = objD;
                    ChannelsKt__DeprecatedKt$filterNotNullTo$3 channelsKt__DeprecatedKt$filterNotNullTo$33 = channelsKt__DeprecatedKt$filterNotNullTo$32;
                    if (!((Boolean) obj).booleanValue()) {
                        k34 k34Var = k34.f23233a;
                        b.b(receiveChannel, null);
                        return qe3Var;
                    }
                    Object next = channelIterator.next();
                    if (next != null) {
                        channelsKt__DeprecatedKt$filterNotNullTo$33.L$0 = qe3Var;
                        channelsKt__DeprecatedKt$filterNotNullTo$33.L$1 = receiveChannel;
                        channelsKt__DeprecatedKt$filterNotNullTo$33.L$2 = channelIterator;
                        channelsKt__DeprecatedKt$filterNotNullTo$33.label = 2;
                        if (qe3Var.m(next, channelsKt__DeprecatedKt$filterNotNullTo$33) == obj2) {
                            return obj2;
                        }
                        it = channelIterator;
                        channelsKt__DeprecatedKt$filterNotNullTo$3 = channelsKt__DeprecatedKt$filterNotNullTo$33;
                        objD = obj2;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ChannelIterator channelIterator3 = (ChannelIterator) channelsKt__DeprecatedKt$filterNotNullTo$3.L$2;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$filterNotNullTo$3.L$1;
                    qe3 qe3Var3 = (qe3) channelsKt__DeprecatedKt$filterNotNullTo$3.L$0;
                    p83.b(obj);
                    it = channelIterator3;
                    receiveChannel = receiveChannel3;
                    qe3Var = qe3Var3;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    throw th;
                } catch (Throwable th2) {
                    b.b(qe3Var, th);
                    throw th2;
                }
            }
        } else {
            p83.b(obj);
            try {
                it = receiveChannel.iterator();
            } catch (Throwable th3) {
                qe3Var = receiveChannel;
                th = th3;
                throw th;
            }
        }
        channelsKt__DeprecatedKt$filterNotNullTo$3.L$0 = qe3Var;
        channelsKt__DeprecatedKt$filterNotNullTo$3.L$1 = receiveChannel;
        channelsKt__DeprecatedKt$filterNotNullTo$3.L$2 = it;
        channelsKt__DeprecatedKt$filterNotNullTo$3.label = 1;
        Object objA = it.a(channelsKt__DeprecatedKt$filterNotNullTo$3);
        if (objA == objD) {
            return objD;
        }
        channelsKt__DeprecatedKt$filterNotNullTo$32 = channelsKt__DeprecatedKt$filterNotNullTo$3;
        channelIterator = it;
        obj = objA;
        qe3Var = qe3Var;
        Object obj22 = objD;
        ChannelsKt__DeprecatedKt$filterNotNullTo$3 channelsKt__DeprecatedKt$filterNotNullTo$332 = channelsKt__DeprecatedKt$filterNotNullTo$32;
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object f(ReceiveChannel receiveChannel, Collection collection, o40 o40Var) {
        ChannelsKt__DeprecatedKt$filterNotNullTo$1 channelsKt__DeprecatedKt$filterNotNullTo$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        Collection collection2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$filterNotNullTo$1) {
            channelsKt__DeprecatedKt$filterNotNullTo$1 = (ChannelsKt__DeprecatedKt$filterNotNullTo$1) o40Var;
            int i = channelsKt__DeprecatedKt$filterNotNullTo$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$filterNotNullTo$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$filterNotNullTo$1 = new ChannelsKt__DeprecatedKt$filterNotNullTo$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$filterNotNullTo$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$filterNotNullTo$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                collection2 = collection;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$0 = collection2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$2 = it;
                channelsKt__DeprecatedKt$filterNotNullTo$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$filterNotNullTo$1);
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
            it = (ChannelIterator) channelsKt__DeprecatedKt$filterNotNullTo$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$filterNotNullTo$1.L$1;
            Collection collection3 = (Collection) channelsKt__DeprecatedKt$filterNotNullTo$1.L$0;
            try {
                p83.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    k34 k34Var = k34.f23233a;
                    b.b(receiveChannel2, null);
                    return collection3;
                }
                Object next = it.next();
                if (next != null) {
                    collection3.add(next);
                }
                collection2 = collection3;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$0 = collection2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$filterNotNullTo$1.L$2 = it;
                channelsKt__DeprecatedKt$filterNotNullTo$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$filterNotNullTo$1);
                if (objA != objD) {
                    return objD;
                }
                collection3 = collection2;
                obj = objA;
                if (!((Boolean) obj).booleanValue()) {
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
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object g(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$first$1 channelsKt__DeprecatedKt$first$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$first$1) {
            channelsKt__DeprecatedKt$first$1 = (ChannelsKt__DeprecatedKt$first$1) o40Var;
            int i = channelsKt__DeprecatedKt$first$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$first$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$first$1 = new ChannelsKt__DeprecatedKt$first$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$first$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$first$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$first$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$first$1.L$0;
            try {
                p83.b(obj);
                if (((Boolean) obj).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                Object next = channelIterator.next();
                b.b(receiveChannel2, null);
                return next;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    b.b(receiveChannel2, th);
                    throw th3;
                }
            }
        }
        p83.b(obj);
        try {
            ChannelIterator it = receiveChannel.iterator();
            channelsKt__DeprecatedKt$first$1.L$0 = receiveChannel;
            channelsKt__DeprecatedKt$first$1.L$1 = it;
            channelsKt__DeprecatedKt$first$1.label = 1;
            Object objA = it.a(channelsKt__DeprecatedKt$first$1);
            if (objA == objD) {
                return objD;
            }
            receiveChannel2 = receiveChannel;
            channelIterator = it;
            obj = objA;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            receiveChannel2 = receiveChannel;
            th = th4;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object h(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$firstOrNull$1 channelsKt__DeprecatedKt$firstOrNull$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$firstOrNull$1) {
            channelsKt__DeprecatedKt$firstOrNull$1 = (ChannelsKt__DeprecatedKt$firstOrNull$1) o40Var;
            int i = channelsKt__DeprecatedKt$firstOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$firstOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$firstOrNull$1 = new ChannelsKt__DeprecatedKt$firstOrNull$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$firstOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$firstOrNull$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$firstOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$firstOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$firstOrNull$1.label = 1;
                Object objA = it.a(channelsKt__DeprecatedKt$firstOrNull$1);
                if (objA == objD) {
                    return objD;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objA;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$firstOrNull$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$firstOrNull$1.L$0;
            try {
                p83.b(obj);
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
        if (!((Boolean) obj).booleanValue()) {
            b.b(receiveChannel2, null);
            return null;
        }
        Object next = channelIterator.next();
        b.b(receiveChannel2, null);
        return next;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object i(ReceiveChannel receiveChannel, Object obj, o40 o40Var) {
        ChannelsKt__DeprecatedKt$indexOf$1 channelsKt__DeprecatedKt$indexOf$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        Ref$IntRef ref$IntRef;
        Object obj2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$indexOf$1) {
            channelsKt__DeprecatedKt$indexOf$1 = (ChannelsKt__DeprecatedKt$indexOf$1) o40Var;
            int i = channelsKt__DeprecatedKt$indexOf$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$indexOf$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$indexOf$1 = new ChannelsKt__DeprecatedKt$indexOf$1(o40Var);
            }
        }
        Object obj3 = channelsKt__DeprecatedKt$indexOf$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$indexOf$1.label;
        if (i2 == 0) {
            p83.b(obj3);
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                ref$IntRef = ref$IntRef2;
                obj2 = obj;
                channelsKt__DeprecatedKt$indexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$indexOf$1.L$1 = ref$IntRef;
                channelsKt__DeprecatedKt$indexOf$1.L$2 = receiveChannel2;
                channelsKt__DeprecatedKt$indexOf$1.L$3 = it;
                channelsKt__DeprecatedKt$indexOf$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$indexOf$1);
                if (objA != objD) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) channelsKt__DeprecatedKt$indexOf$1.L$3;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$indexOf$1.L$2;
            ref$IntRef = (Ref$IntRef) channelsKt__DeprecatedKt$indexOf$1.L$1;
            Object obj4 = channelsKt__DeprecatedKt$indexOf$1.L$0;
            try {
                p83.b(obj3);
                if (!((Boolean) obj3).booleanValue()) {
                    k34 k34Var = k34.f23233a;
                    b.b(receiveChannel2, null);
                    return rp.b(-1);
                }
                if (pn1.a(obj4, it.next())) {
                    Integer numB = rp.b(ref$IntRef.element);
                    b.b(receiveChannel2, null);
                    return numB;
                }
                ref$IntRef.element++;
                obj2 = obj4;
                channelsKt__DeprecatedKt$indexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$indexOf$1.L$1 = ref$IntRef;
                channelsKt__DeprecatedKt$indexOf$1.L$2 = receiveChannel2;
                channelsKt__DeprecatedKt$indexOf$1.L$3 = it;
                channelsKt__DeprecatedKt$indexOf$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$indexOf$1);
                if (objA != objD) {
                    return objD;
                }
                obj4 = obj2;
                obj3 = objA;
                if (!((Boolean) obj3).booleanValue()) {
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        try {
            throw th;
        } catch (Throwable th4) {
            b.b(receiveChannel2, th);
            throw th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0085 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0032, B:37:0x008a, B:39:0x0092), top: B:53:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0086 -> B:37:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object j(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$last$1 channelsKt__DeprecatedKt$last$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Object next;
        ChannelIterator channelIterator2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$last$1) {
            channelsKt__DeprecatedKt$last$1 = (ChannelsKt__DeprecatedKt$last$1) o40Var;
            int i = channelsKt__DeprecatedKt$last$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$last$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$last$1 = new ChannelsKt__DeprecatedKt$last$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$last$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$last$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$last$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$last$1.L$1 = it;
                channelsKt__DeprecatedKt$last$1.label = 1;
                Object objA2 = it.a(channelsKt__DeprecatedKt$last$1);
                if (objA2 == objD) {
                    return objD;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objA2;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$last$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$last$1.L$0;
            try {
                p83.b(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$last$1.L$2;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$last$1.L$1;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$last$1.L$0;
            try {
                p83.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    receiveChannel = receiveChannel3;
                    channelsKt__DeprecatedKt$last$1.L$0 = receiveChannel;
                    channelsKt__DeprecatedKt$last$1.L$1 = channelIterator2;
                    channelsKt__DeprecatedKt$last$1.L$2 = next;
                    channelsKt__DeprecatedKt$last$1.label = 2;
                    objA = channelIterator2.a(channelsKt__DeprecatedKt$last$1);
                    if (objA != objD) {
                        return objD;
                    }
                    receiveChannel3 = receiveChannel;
                    obj2 = next;
                    obj = objA;
                    if (!((Boolean) obj).booleanValue()) {
                        b.b(receiveChannel3, null);
                        return obj2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    b.b(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            throw new NoSuchElementException("ReceiveChannel is empty.");
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        channelsKt__DeprecatedKt$last$1.L$0 = receiveChannel;
        channelsKt__DeprecatedKt$last$1.L$1 = channelIterator2;
        channelsKt__DeprecatedKt$last$1.L$2 = next;
        channelsKt__DeprecatedKt$last$1.label = 2;
        objA = channelIterator2.a(channelsKt__DeprecatedKt$last$1);
        if (objA != objD) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0072 -> B:25:0x0075). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object k(ReceiveChannel receiveChannel, Object obj, o40 o40Var) {
        ChannelsKt__DeprecatedKt$lastIndexOf$1 channelsKt__DeprecatedKt$lastIndexOf$1;
        Ref$IntRef ref$IntRef;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        Ref$IntRef ref$IntRef2;
        Object obj2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$lastIndexOf$1) {
            channelsKt__DeprecatedKt$lastIndexOf$1 = (ChannelsKt__DeprecatedKt$lastIndexOf$1) o40Var;
            int i = channelsKt__DeprecatedKt$lastIndexOf$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$lastIndexOf$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$lastIndexOf$1 = new ChannelsKt__DeprecatedKt$lastIndexOf$1(o40Var);
            }
        }
        Object obj3 = channelsKt__DeprecatedKt$lastIndexOf$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$lastIndexOf$1.label;
        if (i2 == 0) {
            p83.b(obj3);
            Ref$IntRef ref$IntRef3 = new Ref$IntRef();
            ref$IntRef3.element = -1;
            ref$IntRef = new Ref$IntRef();
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                ref$IntRef2 = ref$IntRef3;
                obj2 = obj;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$1 = ref$IntRef2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$2 = ref$IntRef;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$3 = receiveChannel2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$4 = it;
                channelsKt__DeprecatedKt$lastIndexOf$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$lastIndexOf$1);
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
            it = (ChannelIterator) channelsKt__DeprecatedKt$lastIndexOf$1.L$4;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$lastIndexOf$1.L$3;
            ref$IntRef = (Ref$IntRef) channelsKt__DeprecatedKt$lastIndexOf$1.L$2;
            ref$IntRef2 = (Ref$IntRef) channelsKt__DeprecatedKt$lastIndexOf$1.L$1;
            Object obj4 = channelsKt__DeprecatedKt$lastIndexOf$1.L$0;
            try {
                p83.b(obj3);
                if (!((Boolean) obj3).booleanValue()) {
                    k34 k34Var = k34.f23233a;
                    b.b(receiveChannel2, null);
                    return rp.b(ref$IntRef2.element);
                }
                if (pn1.a(obj4, it.next())) {
                    ref$IntRef2.element = ref$IntRef.element;
                }
                ref$IntRef.element++;
                obj2 = obj4;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$0 = obj2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$1 = ref$IntRef2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$2 = ref$IntRef;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$3 = receiveChannel2;
                channelsKt__DeprecatedKt$lastIndexOf$1.L$4 = it;
                channelsKt__DeprecatedKt$lastIndexOf$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$lastIndexOf$1);
                if (objA != objD) {
                    return objD;
                }
                obj4 = obj2;
                obj3 = objA;
                if (!((Boolean) obj3).booleanValue()) {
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
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #2 {all -> 0x0037, blocks: (B:13:0x0033, B:39:0x008f, B:41:0x0097), top: B:55:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x008b -> B:39:0x008f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object l(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$lastOrNull$1 channelsKt__DeprecatedKt$lastOrNull$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Object next;
        ChannelIterator channelIterator2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$lastOrNull$1) {
            channelsKt__DeprecatedKt$lastOrNull$1 = (ChannelsKt__DeprecatedKt$lastOrNull$1) o40Var;
            int i = channelsKt__DeprecatedKt$lastOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$lastOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$lastOrNull$1 = new ChannelsKt__DeprecatedKt$lastOrNull$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$lastOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$lastOrNull$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$lastOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$lastOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$lastOrNull$1.label = 1;
                Object objA2 = it.a(channelsKt__DeprecatedKt$lastOrNull$1);
                if (objA2 == objD) {
                    return objD;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objA2;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$lastOrNull$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$lastOrNull$1.L$0;
            try {
                p83.b(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$lastOrNull$1.L$2;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$lastOrNull$1.L$1;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$lastOrNull$1.L$0;
            try {
                p83.b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    receiveChannel = receiveChannel3;
                    channelsKt__DeprecatedKt$lastOrNull$1.L$0 = receiveChannel;
                    channelsKt__DeprecatedKt$lastOrNull$1.L$1 = channelIterator2;
                    channelsKt__DeprecatedKt$lastOrNull$1.L$2 = next;
                    channelsKt__DeprecatedKt$lastOrNull$1.label = 2;
                    objA = channelIterator2.a(channelsKt__DeprecatedKt$lastOrNull$1);
                    if (objA != objD) {
                        return objD;
                    }
                    receiveChannel3 = receiveChannel;
                    obj2 = next;
                    obj = objA;
                    if (!((Boolean) obj).booleanValue()) {
                        b.b(receiveChannel3, null);
                        return obj2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    b.b(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            b.b(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        channelsKt__DeprecatedKt$lastOrNull$1.L$0 = receiveChannel;
        channelsKt__DeprecatedKt$lastOrNull$1.L$1 = channelIterator2;
        channelsKt__DeprecatedKt$lastOrNull$1.L$2 = next;
        channelsKt__DeprecatedKt$lastOrNull$1.label = 2;
        objA = channelIterator2.a(channelsKt__DeprecatedKt$lastOrNull$1);
        if (objA != objD) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #3 {all -> 0x00bf, blocks: (B:40:0x00a4, B:42:0x00ac, B:36:0x008f, B:26:0x0063), top: B:61:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m(ReceiveChannel receiveChannel, Comparator comparator, o40 o40Var) {
        ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Comparator comparator2;
        Object next;
        Comparator comparator3;
        ChannelIterator channelIterator2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$maxWith$1) {
            channelsKt__DeprecatedKt$maxWith$1 = (ChannelsKt__DeprecatedKt$maxWith$1) o40Var;
            int i = channelsKt__DeprecatedKt$maxWith$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$maxWith$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$maxWith$1 = new ChannelsKt__DeprecatedKt$maxWith$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$maxWith$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$maxWith$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$maxWith$1.L$0 = comparator;
                channelsKt__DeprecatedKt$maxWith$1.L$1 = receiveChannel;
                channelsKt__DeprecatedKt$maxWith$1.L$2 = it;
                channelsKt__DeprecatedKt$maxWith$1.label = 1;
                Object objA2 = it.a(channelsKt__DeprecatedKt$maxWith$1);
                if (objA2 == objD) {
                    return objD;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objA2;
                comparator2 = comparator;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$maxWith$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$maxWith$1.L$1;
            comparator2 = (Comparator) channelsKt__DeprecatedKt$maxWith$1.L$0;
            try {
                p83.b(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$maxWith$1.L$3;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$maxWith$1.L$2;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$maxWith$1.L$1;
            comparator3 = (Comparator) channelsKt__DeprecatedKt$maxWith$1.L$0;
            try {
                p83.b(obj);
                ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$12 = channelsKt__DeprecatedKt$maxWith$1;
                Object obj3 = obj2;
                receiveChannel = receiveChannel3;
                Object obj4 = objD;
                ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$13 = channelsKt__DeprecatedKt$maxWith$12;
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    if (comparator3.compare(obj3, next) >= 0) {
                        next = obj3;
                    }
                    channelsKt__DeprecatedKt$maxWith$1 = channelsKt__DeprecatedKt$maxWith$13;
                    objD = obj4;
                    channelsKt__DeprecatedKt$maxWith$1.L$0 = comparator3;
                    channelsKt__DeprecatedKt$maxWith$1.L$1 = receiveChannel;
                    channelsKt__DeprecatedKt$maxWith$1.L$2 = channelIterator2;
                    channelsKt__DeprecatedKt$maxWith$1.L$3 = next;
                    channelsKt__DeprecatedKt$maxWith$1.label = 2;
                    objA = channelIterator2.a(channelsKt__DeprecatedKt$maxWith$1);
                    if (objA != objD) {
                        return objD;
                    }
                    channelsKt__DeprecatedKt$maxWith$12 = channelsKt__DeprecatedKt$maxWith$1;
                    obj3 = next;
                    obj = objA;
                    Object obj42 = objD;
                    ChannelsKt__DeprecatedKt$maxWith$1 channelsKt__DeprecatedKt$maxWith$132 = channelsKt__DeprecatedKt$maxWith$12;
                    if (!((Boolean) obj).booleanValue()) {
                        b.b(receiveChannel, null);
                        return obj3;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    b.b(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            b.b(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        comparator3 = comparator2;
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        channelsKt__DeprecatedKt$maxWith$1.L$0 = comparator3;
        channelsKt__DeprecatedKt$maxWith$1.L$1 = receiveChannel;
        channelsKt__DeprecatedKt$maxWith$1.L$2 = channelIterator2;
        channelsKt__DeprecatedKt$maxWith$1.L$3 = next;
        channelsKt__DeprecatedKt$maxWith$1.label = 2;
        objA = channelIterator2.a(channelsKt__DeprecatedKt$maxWith$1);
        if (objA != objD) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac A[Catch: all -> 0x00bf, TRY_LEAVE, TryCatch #3 {all -> 0x00bf, blocks: (B:40:0x00a4, B:42:0x00ac, B:36:0x008f, B:26:0x0063), top: B:61:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00a0 -> B:15:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object n(ReceiveChannel receiveChannel, Comparator comparator, o40 o40Var) {
        ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$1;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Comparator comparator2;
        Object next;
        Comparator comparator3;
        ChannelIterator channelIterator2;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$minWith$1) {
            channelsKt__DeprecatedKt$minWith$1 = (ChannelsKt__DeprecatedKt$minWith$1) o40Var;
            int i = channelsKt__DeprecatedKt$minWith$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$minWith$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$minWith$1 = new ChannelsKt__DeprecatedKt$minWith$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$minWith$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$minWith$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$minWith$1.L$0 = comparator;
                channelsKt__DeprecatedKt$minWith$1.L$1 = receiveChannel;
                channelsKt__DeprecatedKt$minWith$1.L$2 = it;
                channelsKt__DeprecatedKt$minWith$1.label = 1;
                Object objA2 = it.a(channelsKt__DeprecatedKt$minWith$1);
                if (objA2 == objD) {
                    return objD;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objA2;
                comparator2 = comparator;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$minWith$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$minWith$1.L$1;
            comparator2 = (Comparator) channelsKt__DeprecatedKt$minWith$1.L$0;
            try {
                p83.b(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = channelsKt__DeprecatedKt$minWith$1.L$3;
            channelIterator2 = (ChannelIterator) channelsKt__DeprecatedKt$minWith$1.L$2;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$minWith$1.L$1;
            comparator3 = (Comparator) channelsKt__DeprecatedKt$minWith$1.L$0;
            try {
                p83.b(obj);
                ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$12 = channelsKt__DeprecatedKt$minWith$1;
                Object obj3 = obj2;
                receiveChannel = receiveChannel3;
                Object obj4 = objD;
                ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$13 = channelsKt__DeprecatedKt$minWith$12;
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    if (comparator3.compare(obj3, next) <= 0) {
                        next = obj3;
                    }
                    channelsKt__DeprecatedKt$minWith$1 = channelsKt__DeprecatedKt$minWith$13;
                    objD = obj4;
                    channelsKt__DeprecatedKt$minWith$1.L$0 = comparator3;
                    channelsKt__DeprecatedKt$minWith$1.L$1 = receiveChannel;
                    channelsKt__DeprecatedKt$minWith$1.L$2 = channelIterator2;
                    channelsKt__DeprecatedKt$minWith$1.L$3 = next;
                    channelsKt__DeprecatedKt$minWith$1.label = 2;
                    objA = channelIterator2.a(channelsKt__DeprecatedKt$minWith$1);
                    if (objA != objD) {
                        return objD;
                    }
                    channelsKt__DeprecatedKt$minWith$12 = channelsKt__DeprecatedKt$minWith$1;
                    obj3 = next;
                    obj = objA;
                    Object obj42 = objD;
                    ChannelsKt__DeprecatedKt$minWith$1 channelsKt__DeprecatedKt$minWith$132 = channelsKt__DeprecatedKt$minWith$12;
                    if (!((Boolean) obj).booleanValue()) {
                        b.b(receiveChannel, null);
                        return obj3;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    b.b(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            b.b(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        comparator3 = comparator2;
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        channelsKt__DeprecatedKt$minWith$1.L$0 = comparator3;
        channelsKt__DeprecatedKt$minWith$1.L$1 = receiveChannel;
        channelsKt__DeprecatedKt$minWith$1.L$2 = channelIterator2;
        channelsKt__DeprecatedKt$minWith$1.L$3 = next;
        channelsKt__DeprecatedKt$minWith$1.label = 2;
        objA = channelIterator2.a(channelsKt__DeprecatedKt$minWith$1);
        if (objA != objD) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object o(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$none$1 channelsKt__DeprecatedKt$none$1;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$none$1) {
            channelsKt__DeprecatedKt$none$1 = (ChannelsKt__DeprecatedKt$none$1) o40Var;
            int i = channelsKt__DeprecatedKt$none$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$none$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$none$1 = new ChannelsKt__DeprecatedKt$none$1(o40Var);
            }
        }
        Object objA = channelsKt__DeprecatedKt$none$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$none$1.label;
        boolean z = true;
        try {
            if (i2 == 0) {
                p83.b(objA);
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$none$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$none$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$none$1);
                if (objA == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannel = (ReceiveChannel) channelsKt__DeprecatedKt$none$1.L$0;
                p83.b(objA);
            }
            if (((Boolean) objA).booleanValue()) {
                z = false;
            }
            Boolean boolA = rp.a(z);
            b.b(receiveChannel, null);
            return boolA;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096 A[Catch: all -> 0x004a, TRY_ENTER, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object p(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$single$1 channelsKt__DeprecatedKt$single$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        ReceiveChannel receiveChannel3;
        Object obj;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$single$1) {
            channelsKt__DeprecatedKt$single$1 = (ChannelsKt__DeprecatedKt$single$1) o40Var;
            int i = channelsKt__DeprecatedKt$single$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$single$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$single$1 = new ChannelsKt__DeprecatedKt$single$1(o40Var);
            }
        }
        Object obj2 = channelsKt__DeprecatedKt$single$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$single$1.label;
        if (i2 == 0) {
            p83.b(obj2);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$single$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$single$1.L$1 = it;
                channelsKt__DeprecatedKt$single$1.label = 1;
                Object objA = it.a(channelsKt__DeprecatedKt$single$1);
                if (objA == objD) {
                    return objD;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj2 = objA;
                if (((Boolean) obj2).booleanValue()) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$single$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$single$1.L$0;
            try {
                p83.b(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                Object next = channelIterator.next();
                channelsKt__DeprecatedKt$single$1.L$0 = receiveChannel2;
                channelsKt__DeprecatedKt$single$1.L$1 = next;
                channelsKt__DeprecatedKt$single$1.label = 2;
                Object objA2 = channelIterator.a(channelsKt__DeprecatedKt$single$1);
                if (objA2 == objD) {
                    return objD;
                }
                receiveChannel3 = receiveChannel2;
                obj2 = objA2;
                obj = next;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = channelsKt__DeprecatedKt$single$1.L$1;
            receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$single$1.L$0;
            try {
                p83.b(obj2);
            } catch (Throwable th4) {
                th = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    b.b(receiveChannel2, th);
                    throw th5;
                }
            }
        }
        if (((Boolean) obj2).booleanValue()) {
            throw new IllegalArgumentException("ReceiveChannel has more than one element.");
        }
        b.b(receiveChannel3, null);
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object q(ReceiveChannel receiveChannel, o40 o40Var) {
        ChannelsKt__DeprecatedKt$singleOrNull$1 channelsKt__DeprecatedKt$singleOrNull$1;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        ReceiveChannel receiveChannel3;
        Object obj;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$singleOrNull$1) {
            channelsKt__DeprecatedKt$singleOrNull$1 = (ChannelsKt__DeprecatedKt$singleOrNull$1) o40Var;
            int i = channelsKt__DeprecatedKt$singleOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$singleOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$singleOrNull$1 = new ChannelsKt__DeprecatedKt$singleOrNull$1(o40Var);
            }
        }
        Object obj2 = channelsKt__DeprecatedKt$singleOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$singleOrNull$1.label;
        if (i2 == 0) {
            p83.b(obj2);
            try {
                ChannelIterator it = receiveChannel.iterator();
                channelsKt__DeprecatedKt$singleOrNull$1.L$0 = receiveChannel;
                channelsKt__DeprecatedKt$singleOrNull$1.L$1 = it;
                channelsKt__DeprecatedKt$singleOrNull$1.label = 1;
                Object objA = it.a(channelsKt__DeprecatedKt$singleOrNull$1);
                if (objA == objD) {
                    return objD;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj2 = objA;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = channelsKt__DeprecatedKt$singleOrNull$1.L$1;
                receiveChannel3 = (ReceiveChannel) channelsKt__DeprecatedKt$singleOrNull$1.L$0;
                try {
                    p83.b(obj2);
                    if (((Boolean) obj2).booleanValue()) {
                        b.b(receiveChannel3, null);
                        return obj;
                    }
                    b.b(receiveChannel3, null);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    receiveChannel2 = receiveChannel3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        b.b(receiveChannel2, th);
                        throw th4;
                    }
                }
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$singleOrNull$1.L$1;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$singleOrNull$1.L$0;
            try {
                p83.b(obj2);
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        }
        if (!((Boolean) obj2).booleanValue()) {
            b.b(receiveChannel2, null);
            return null;
        }
        Object next = channelIterator.next();
        channelsKt__DeprecatedKt$singleOrNull$1.L$0 = receiveChannel2;
        channelsKt__DeprecatedKt$singleOrNull$1.L$1 = next;
        channelsKt__DeprecatedKt$singleOrNull$1.label = 2;
        Object objA2 = channelIterator.a(channelsKt__DeprecatedKt$singleOrNull$1);
        if (objA2 == objD) {
            return objD;
        }
        receiveChannel3 = receiveChannel2;
        obj2 = objA2;
        obj = next;
        if (((Boolean) obj2).booleanValue()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078 A[Catch: all -> 0x0053, TryCatch #1 {all -> 0x0053, blocks: (B:13:0x0034, B:28:0x0070, B:30:0x0078, B:33:0x008b, B:18:0x004f), top: B:44:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #1 {all -> 0x0053, blocks: (B:13:0x0034, B:28:0x0070, B:30:0x0078, B:33:0x008b, B:18:0x004f), top: B:44:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, qe3] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r7v0, types: [C extends qe3<? super E>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0088 -> B:14:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends qe3<? super E>> Object r(ReceiveChannel<? extends E> receiveChannel, C c2, o40<? super C> o40Var) {
        ChannelsKt__DeprecatedKt$toChannel$1 channelsKt__DeprecatedKt$toChannel$1;
        ChannelIterator<? extends E> it;
        ChannelIterator<? extends E> channelIterator;
        ?? r2;
        ?? r7;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$toChannel$1) {
            channelsKt__DeprecatedKt$toChannel$1 = (ChannelsKt__DeprecatedKt$toChannel$1) o40Var;
            int i = channelsKt__DeprecatedKt$toChannel$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$toChannel$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$toChannel$1 = new ChannelsKt__DeprecatedKt$toChannel$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$toChannel$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$toChannel$1.label;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$toChannel$1.L$2;
                boolean z = (C) ((ReceiveChannel) channelsKt__DeprecatedKt$toChannel$1.L$1);
                qe3 qe3Var = (qe3) channelsKt__DeprecatedKt$toChannel$1.L$0;
                p83.b(obj);
                r2 = qe3Var;
                c2 = z;
                if (((Boolean) obj).booleanValue()) {
                }
                throw th;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) channelsKt__DeprecatedKt$toChannel$1.L$2;
            boolean z2 = (C) ((ReceiveChannel) channelsKt__DeprecatedKt$toChannel$1.L$1);
            qe3 qe3Var2 = (qe3) channelsKt__DeprecatedKt$toChannel$1.L$0;
            p83.b(obj);
            ?? r22 = qe3Var2;
            ?? r72 = z2;
            it = channelIterator;
            receiveChannel = (ReceiveChannel<? extends E>) r72;
            r7 = (C) r22;
            channelsKt__DeprecatedKt$toChannel$1.L$0 = r7;
            channelsKt__DeprecatedKt$toChannel$1.L$1 = receiveChannel;
            channelsKt__DeprecatedKt$toChannel$1.L$2 = it;
            channelsKt__DeprecatedKt$toChannel$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$toChannel$1);
            if (objA == objD) {
                return objD;
            }
            ?? r5 = r7;
            boolean z3 = (C) receiveChannel;
            channelIterator = it;
            obj = objA;
            r2 = r5;
            c2 = z3;
            if (((Boolean) obj).booleanValue()) {
                k34 k34Var = k34.f23233a;
                b.b((ReceiveChannel) c2, null);
                return r2;
            }
            E next = channelIterator.next();
            channelsKt__DeprecatedKt$toChannel$1.L$0 = r2;
            channelsKt__DeprecatedKt$toChannel$1.L$1 = (Object) c2;
            channelsKt__DeprecatedKt$toChannel$1.L$2 = channelIterator;
            channelsKt__DeprecatedKt$toChannel$1.label = 2;
            Object objM = r2.m(next, channelsKt__DeprecatedKt$toChannel$1);
            r22 = r2;
            r72 = c2;
            if (objM == objD) {
                return objD;
            }
            it = channelIterator;
            receiveChannel = (ReceiveChannel<? extends E>) r72;
            r7 = (C) r22;
            channelsKt__DeprecatedKt$toChannel$1.L$0 = r7;
            channelsKt__DeprecatedKt$toChannel$1.L$1 = receiveChannel;
            channelsKt__DeprecatedKt$toChannel$1.L$2 = it;
            channelsKt__DeprecatedKt$toChannel$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$toChannel$1);
            if (objA == objD) {
            }
            try {
                throw th;
            } catch (Throwable th2) {
                b.b(c2, th);
                throw th2;
            }
        }
        p83.b(obj);
        try {
            it = receiveChannel.iterator();
            r7 = c2;
            channelsKt__DeprecatedKt$toChannel$1.L$0 = r7;
            channelsKt__DeprecatedKt$toChannel$1.L$1 = receiveChannel;
            channelsKt__DeprecatedKt$toChannel$1.L$2 = it;
            channelsKt__DeprecatedKt$toChannel$1.label = 1;
            objA = it.a(channelsKt__DeprecatedKt$toChannel$1);
            if (objA == objD) {
            }
        } catch (Throwable th3) {
            c2 = receiveChannel;
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object s(ReceiveChannel<? extends E> receiveChannel, C c2, o40<? super C> o40Var) {
        ChannelsKt__DeprecatedKt$toCollection$1 channelsKt__DeprecatedKt$toCollection$1;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        ChannelIterator it;
        ?? r7;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$toCollection$1) {
            channelsKt__DeprecatedKt$toCollection$1 = (ChannelsKt__DeprecatedKt$toCollection$1) o40Var;
            int i = channelsKt__DeprecatedKt$toCollection$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$toCollection$1.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$toCollection$1 = new ChannelsKt__DeprecatedKt$toCollection$1(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$toCollection$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$toCollection$1.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                r7 = c2;
                channelsKt__DeprecatedKt$toCollection$1.L$0 = r7;
                channelsKt__DeprecatedKt$toCollection$1.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$toCollection$1.L$2 = it;
                channelsKt__DeprecatedKt$toCollection$1.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$toCollection$1);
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
            it = (ChannelIterator) channelsKt__DeprecatedKt$toCollection$1.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$toCollection$1.L$1;
            Collection collection = (Collection) channelsKt__DeprecatedKt$toCollection$1.L$0;
            try {
                p83.b(obj);
                ?? r2 = collection;
                if (!((Boolean) obj).booleanValue()) {
                    r2.add(it.next());
                    r7 = r2;
                    channelsKt__DeprecatedKt$toCollection$1.L$0 = r7;
                    channelsKt__DeprecatedKt$toCollection$1.L$1 = receiveChannel2;
                    channelsKt__DeprecatedKt$toCollection$1.L$2 = it;
                    channelsKt__DeprecatedKt$toCollection$1.label = 1;
                    objA = it.a(channelsKt__DeprecatedKt$toCollection$1);
                    if (objA != objD) {
                        return objD;
                    }
                    r2 = r7;
                    obj = objA;
                    if (!((Boolean) obj).booleanValue()) {
                        k34 k34Var = k34.f23233a;
                        b.b(receiveChannel2, null);
                        return r2;
                    }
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x0077), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x0077), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <K, V, M extends Map<? super K, ? super V>> Object t(ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, M m, o40<? super M> o40Var) {
        ChannelsKt__DeprecatedKt$toMap$2 channelsKt__DeprecatedKt$toMap$2;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel2;
        Throwable th;
        ChannelIterator it;
        ?? r8;
        Object objA;
        if (o40Var instanceof ChannelsKt__DeprecatedKt$toMap$2) {
            channelsKt__DeprecatedKt$toMap$2 = (ChannelsKt__DeprecatedKt$toMap$2) o40Var;
            int i = channelsKt__DeprecatedKt$toMap$2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                channelsKt__DeprecatedKt$toMap$2.label = i - Integer.MIN_VALUE;
            } else {
                channelsKt__DeprecatedKt$toMap$2 = new ChannelsKt__DeprecatedKt$toMap$2(o40Var);
            }
        }
        Object obj = channelsKt__DeprecatedKt$toMap$2.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = channelsKt__DeprecatedKt$toMap$2.label;
        if (i2 == 0) {
            p83.b(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                r8 = m;
                channelsKt__DeprecatedKt$toMap$2.L$0 = r8;
                channelsKt__DeprecatedKt$toMap$2.L$1 = receiveChannel2;
                channelsKt__DeprecatedKt$toMap$2.L$2 = it;
                channelsKt__DeprecatedKt$toMap$2.label = 1;
                objA = it.a(channelsKt__DeprecatedKt$toMap$2);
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
            it = (ChannelIterator) channelsKt__DeprecatedKt$toMap$2.L$2;
            receiveChannel2 = (ReceiveChannel) channelsKt__DeprecatedKt$toMap$2.L$1;
            Map map = (Map) channelsKt__DeprecatedKt$toMap$2.L$0;
            try {
                p83.b(obj);
                ?? r2 = map;
                if (!((Boolean) obj).booleanValue()) {
                    Pair pair = (Pair) it.next();
                    r2.put(pair.getFirst(), pair.getSecond());
                    r8 = r2;
                    channelsKt__DeprecatedKt$toMap$2.L$0 = r8;
                    channelsKt__DeprecatedKt$toMap$2.L$1 = receiveChannel2;
                    channelsKt__DeprecatedKt$toMap$2.L$2 = it;
                    channelsKt__DeprecatedKt$toMap$2.label = 1;
                    objA = it.a(channelsKt__DeprecatedKt$toMap$2);
                    if (objA != objD) {
                        return objD;
                    }
                    r2 = r8;
                    obj = objA;
                    if (!((Boolean) obj).booleanValue()) {
                        k34 k34Var = k34.f23233a;
                        b.b(receiveChannel2, null);
                        return r2;
                    }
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
    }
}
