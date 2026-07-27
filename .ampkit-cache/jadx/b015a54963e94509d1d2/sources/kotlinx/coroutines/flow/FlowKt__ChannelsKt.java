package kotlinx.coroutines.flow;

import defpackage.bw;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__ChannelsKt {
    public static final <T> Object b(my0<? super T> my0Var, ReceiveChannel<? extends T> receiveChannel, o40<? super k34> o40Var) {
        Object objC = c(my0Var, receiveChannel, true, o40Var);
        return objC == kotlin.coroutines.intrinsics.b.d() ? objC : k34.f23233a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:18:0x004b), top: B:46:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:13:0x0032, B:27:0x006f, B:29:0x0075, B:35:0x0084, B:36:0x0085, B:18:0x004b), top: B:46:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v0, types: [my0, my0<? super T>] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, my0] */
    /* JADX WARN: Type inference failed for: r8v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0095 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(my0<? super T> my0Var, ReceiveChannel<? extends T> receiveChannel, boolean z, o40<? super k34> o40Var) {
        FlowKt__ChannelsKt$emitAllImpl$1 flowKt__ChannelsKt$emitAllImpl$1;
        Object objT;
        ?? r8;
        ?? r82;
        ?? r6;
        if (o40Var instanceof FlowKt__ChannelsKt$emitAllImpl$1) {
            flowKt__ChannelsKt$emitAllImpl$1 = (FlowKt__ChannelsKt$emitAllImpl$1) o40Var;
            int i = flowKt__ChannelsKt$emitAllImpl$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ChannelsKt$emitAllImpl$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ChannelsKt$emitAllImpl$1 = new FlowKt__ChannelsKt$emitAllImpl$1(o40Var);
            }
        }
        Object obj = flowKt__ChannelsKt$emitAllImpl$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ChannelsKt$emitAllImpl$1.label;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z2 = (my0<? super T>) flowKt__ChannelsKt$emitAllImpl$1.Z$0;
                receiveChannel = (ReceiveChannel) flowKt__ChannelsKt$emitAllImpl$1.L$1;
                my0 my0Var2 = (my0) flowKt__ChannelsKt$emitAllImpl$1.L$0;
                p83.b(obj);
                objT = ((bw) obj).k();
                my0Var = z2;
                r8 = my0Var2;
                if (!bw.i(objT)) {
                }
                throw th;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z3 = (my0<? super T>) flowKt__ChannelsKt$emitAllImpl$1.Z$0;
            receiveChannel = (ReceiveChannel) flowKt__ChannelsKt$emitAllImpl$1.L$1;
            my0 my0Var3 = (my0) flowKt__ChannelsKt$emitAllImpl$1.L$0;
            p83.b(obj);
            ?? r62 = z3;
            ?? r83 = my0Var3;
            ?? r5 = r83;
            r82 = r62;
            r6 = (my0<? super T>) r5;
            try {
                flowKt__ChannelsKt$emitAllImpl$1.L$0 = r6;
                flowKt__ChannelsKt$emitAllImpl$1.L$1 = receiveChannel;
                flowKt__ChannelsKt$emitAllImpl$1.Z$0 = r82;
                flowKt__ChannelsKt$emitAllImpl$1.label = 1;
                objT = receiveChannel.t(flowKt__ChannelsKt$emitAllImpl$1);
            } catch (Throwable th2) {
                ?? r52 = r82;
                th = th2;
                my0Var = r52 == true ? 1 : 0;
            }
            if (objT == objD) {
                return objD;
            }
            ?? r53 = r82;
            r8 = r6;
            my0Var = (my0<? super T>) (r53 == true ? 1 : 0 ? 1 : 0);
            if (!bw.i(objT)) {
                Throwable thE = bw.e(objT);
                if (thE != null) {
                    throw thE;
                }
                if (my0Var != 0) {
                    kotlinx.coroutines.channels.b.b(receiveChannel, null);
                }
                return k34.f23233a;
            }
            Object objG = bw.g(objT);
            flowKt__ChannelsKt$emitAllImpl$1.L$0 = r8;
            flowKt__ChannelsKt$emitAllImpl$1.L$1 = receiveChannel;
            flowKt__ChannelsKt$emitAllImpl$1.Z$0 = (boolean) my0Var;
            flowKt__ChannelsKt$emitAllImpl$1.label = 2;
            Object objEmit = r8.emit(objG, flowKt__ChannelsKt$emitAllImpl$1);
            r62 = my0Var;
            r83 = r8;
            if (objEmit == objD) {
                return objD;
            }
            ?? r54 = r83;
            r82 = r62;
            r6 = (my0<? super T>) r54;
            flowKt__ChannelsKt$emitAllImpl$1.L$0 = r6;
            flowKt__ChannelsKt$emitAllImpl$1.L$1 = receiveChannel;
            flowKt__ChannelsKt$emitAllImpl$1.Z$0 = r82;
            flowKt__ChannelsKt$emitAllImpl$1.label = 1;
            objT = receiveChannel.t(flowKt__ChannelsKt$emitAllImpl$1);
            if (objT == objD) {
            }
            try {
                throw th;
            } catch (Throwable th3) {
                if (my0Var != 0) {
                    kotlinx.coroutines.channels.b.b(receiveChannel, th);
                }
                throw th3;
            }
        }
        p83.b(obj);
        c.n(my0Var);
        r6 = my0Var;
        r82 = z;
        flowKt__ChannelsKt$emitAllImpl$1.L$0 = r6;
        flowKt__ChannelsKt$emitAllImpl$1.L$1 = receiveChannel;
        flowKt__ChannelsKt$emitAllImpl$1.Z$0 = r82;
        flowKt__ChannelsKt$emitAllImpl$1.label = 1;
        objT = receiveChannel.t(flowKt__ChannelsKt$emitAllImpl$1);
        if (objT == objD) {
        }
    }
}
