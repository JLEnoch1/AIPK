package kotlinx.coroutines.channels;

import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.q0;
import defpackage.qe3;
import defpackage.up0;
import defpackage.z33;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes5.dex */
public final class TickerChannelsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007d -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(long j, long j2, qe3<? super k34> qe3Var, o40<? super k34> o40Var) {
        TickerChannelsKt$fixedDelayTicker$1 tickerChannelsKt$fixedDelayTicker$1;
        qe3<? super k34> qe3Var2;
        if (o40Var instanceof TickerChannelsKt$fixedDelayTicker$1) {
            tickerChannelsKt$fixedDelayTicker$1 = (TickerChannelsKt$fixedDelayTicker$1) o40Var;
            int i = tickerChannelsKt$fixedDelayTicker$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                tickerChannelsKt$fixedDelayTicker$1.label = i - Integer.MIN_VALUE;
            } else {
                tickerChannelsKt$fixedDelayTicker$1 = new TickerChannelsKt$fixedDelayTicker$1(o40Var);
            }
        }
        Object obj = tickerChannelsKt$fixedDelayTicker$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = tickerChannelsKt$fixedDelayTicker$1.label;
        if (i2 == 0) {
            p83.b(obj);
            tickerChannelsKt$fixedDelayTicker$1.L$0 = qe3Var;
            tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
            tickerChannelsKt$fixedDelayTicker$1.label = 1;
            if (DelayKt.b(j2, tickerChannelsKt$fixedDelayTicker$1) == objD) {
                return objD;
            }
        } else if (i2 == 1) {
            j = tickerChannelsKt$fixedDelayTicker$1.J$0;
            qe3Var = (qe3) tickerChannelsKt$fixedDelayTicker$1.L$0;
            p83.b(obj);
        } else if (i2 == 2) {
            j = tickerChannelsKt$fixedDelayTicker$1.J$0;
            qe3Var2 = (qe3) tickerChannelsKt$fixedDelayTicker$1.L$0;
            p83.b(obj);
            tickerChannelsKt$fixedDelayTicker$1.L$0 = qe3Var2;
            tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
            tickerChannelsKt$fixedDelayTicker$1.label = 3;
            if (DelayKt.b(j, tickerChannelsKt$fixedDelayTicker$1) == objD) {
                return objD;
            }
            qe3Var = qe3Var2;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = tickerChannelsKt$fixedDelayTicker$1.J$0;
            qe3Var2 = (qe3) tickerChannelsKt$fixedDelayTicker$1.L$0;
            p83.b(obj);
            qe3Var = qe3Var2;
        }
        k34 k34Var = k34.f23233a;
        tickerChannelsKt$fixedDelayTicker$1.L$0 = qe3Var;
        tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
        tickerChannelsKt$fixedDelayTicker$1.label = 2;
        if (qe3Var.m(k34Var, tickerChannelsKt$fixedDelayTicker$1) != objD) {
            return objD;
        }
        qe3Var2 = qe3Var;
        tickerChannelsKt$fixedDelayTicker$1.L$0 = qe3Var2;
        tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
        tickerChannelsKt$fixedDelayTicker$1.label = 3;
        if (DelayKt.b(j, tickerChannelsKt$fixedDelayTicker$1) == objD) {
        }
        qe3Var = qe3Var2;
        k34 k34Var2 = k34.f23233a;
        tickerChannelsKt$fixedDelayTicker$1.L$0 = qe3Var;
        tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
        tickerChannelsKt$fixedDelayTicker$1.label = 2;
        if (qe3Var.m(k34Var2, tickerChannelsKt$fixedDelayTicker$1) != objD) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Path cross not found for [B:32:0x00c7, B:38:0x00ea], limit reached: 41 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00e3 -> B:18:0x0052). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00fc -> B:18:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(long j, long j2, qe3<? super k34> qe3Var, o40<? super k34> o40Var) {
        TickerChannelsKt$fixedPeriodTicker$1 tickerChannelsKt$fixedPeriodTicker$1;
        qe3 qe3Var2;
        long j3;
        long j4;
        long jD;
        long j5;
        long j6;
        qe3 qe3Var3;
        long jC;
        long jC2;
        k34 k34Var;
        if (o40Var instanceof TickerChannelsKt$fixedPeriodTicker$1) {
            tickerChannelsKt$fixedPeriodTicker$1 = (TickerChannelsKt$fixedPeriodTicker$1) o40Var;
            int i = tickerChannelsKt$fixedPeriodTicker$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                tickerChannelsKt$fixedPeriodTicker$1.label = i - Integer.MIN_VALUE;
            } else {
                tickerChannelsKt$fixedPeriodTicker$1 = new TickerChannelsKt$fixedPeriodTicker$1(o40Var);
            }
        }
        Object obj = tickerChannelsKt$fixedPeriodTicker$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = tickerChannelsKt$fixedPeriodTicker$1.label;
        if (i2 == 0) {
            p83.b(obj);
            q0.a();
            long jNanoTime = System.nanoTime() + up0.d(j2);
            qe3Var2 = qe3Var;
            tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var2;
            j3 = j;
            tickerChannelsKt$fixedPeriodTicker$1.J$0 = j3;
            tickerChannelsKt$fixedPeriodTicker$1.J$1 = jNanoTime;
            tickerChannelsKt$fixedPeriodTicker$1.label = 1;
            if (DelayKt.b(j2, tickerChannelsKt$fixedPeriodTicker$1) == objD) {
                return objD;
            }
            j4 = jNanoTime;
        } else if (i2 == 1) {
            j4 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
            long j7 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
            qe3 qe3Var4 = (qe3) tickerChannelsKt$fixedPeriodTicker$1.L$0;
            p83.b(obj);
            qe3Var2 = qe3Var4;
            j3 = j7;
        } else if (i2 == 2) {
            j6 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
            j5 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
            qe3Var3 = (qe3) tickerChannelsKt$fixedPeriodTicker$1.L$0;
            p83.b(obj);
            q0.a();
            long jNanoTime2 = System.nanoTime();
            jC = z33.c(j5 - jNanoTime2, 0L);
            if (jC == 0) {
            }
            jC2 = up0.c(jC);
            tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var3;
            tickerChannelsKt$fixedPeriodTicker$1.J$0 = j5;
            tickerChannelsKt$fixedPeriodTicker$1.J$1 = j6;
            tickerChannelsKt$fixedPeriodTicker$1.label = 4;
            if (DelayKt.b(jC2, tickerChannelsKt$fixedPeriodTicker$1) == objD) {
            }
            long j8 = j6;
            j4 = j5;
            jD = j8;
            qe3Var2 = qe3Var3;
            long j9 = j4 + jD;
            k34Var = k34.f23233a;
            tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var2;
            tickerChannelsKt$fixedPeriodTicker$1.J$0 = j9;
            tickerChannelsKt$fixedPeriodTicker$1.J$1 = jD;
            tickerChannelsKt$fixedPeriodTicker$1.label = 2;
            if (qe3Var2.m(k34Var, tickerChannelsKt$fixedPeriodTicker$1) != objD) {
            }
        } else {
            if (i2 != 3 && i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j6 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
            j5 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
            qe3Var3 = (qe3) tickerChannelsKt$fixedPeriodTicker$1.L$0;
            p83.b(obj);
            long j82 = j6;
            j4 = j5;
            jD = j82;
            qe3Var2 = qe3Var3;
            long j92 = j4 + jD;
            k34Var = k34.f23233a;
            tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var2;
            tickerChannelsKt$fixedPeriodTicker$1.J$0 = j92;
            tickerChannelsKt$fixedPeriodTicker$1.J$1 = jD;
            tickerChannelsKt$fixedPeriodTicker$1.label = 2;
            if (qe3Var2.m(k34Var, tickerChannelsKt$fixedPeriodTicker$1) != objD) {
                return objD;
            }
            qe3Var3 = qe3Var2;
            j6 = jD;
            j5 = j92;
            q0.a();
            long jNanoTime22 = System.nanoTime();
            jC = z33.c(j5 - jNanoTime22, 0L);
            if (jC == 0 || j6 == 0) {
                jC2 = up0.c(jC);
                tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var3;
                tickerChannelsKt$fixedPeriodTicker$1.J$0 = j5;
                tickerChannelsKt$fixedPeriodTicker$1.J$1 = j6;
                tickerChannelsKt$fixedPeriodTicker$1.label = 4;
                if (DelayKt.b(jC2, tickerChannelsKt$fixedPeriodTicker$1) == objD) {
                    return objD;
                }
            } else {
                long j10 = j6 - ((jNanoTime22 - j5) % j6);
                j5 = jNanoTime22 + j10;
                long jC3 = up0.c(j10);
                tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var3;
                tickerChannelsKt$fixedPeriodTicker$1.J$0 = j5;
                tickerChannelsKt$fixedPeriodTicker$1.J$1 = j6;
                tickerChannelsKt$fixedPeriodTicker$1.label = 3;
                if (DelayKt.b(jC3, tickerChannelsKt$fixedPeriodTicker$1) == objD) {
                    return objD;
                }
            }
            long j822 = j6;
            j4 = j5;
            jD = j822;
            qe3Var2 = qe3Var3;
            long j922 = j4 + jD;
            k34Var = k34.f23233a;
            tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var2;
            tickerChannelsKt$fixedPeriodTicker$1.J$0 = j922;
            tickerChannelsKt$fixedPeriodTicker$1.J$1 = jD;
            tickerChannelsKt$fixedPeriodTicker$1.label = 2;
            if (qe3Var2.m(k34Var, tickerChannelsKt$fixedPeriodTicker$1) != objD) {
            }
        }
        jD = up0.d(j3);
        long j9222 = j4 + jD;
        k34Var = k34.f23233a;
        tickerChannelsKt$fixedPeriodTicker$1.L$0 = qe3Var2;
        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j9222;
        tickerChannelsKt$fixedPeriodTicker$1.J$1 = jD;
        tickerChannelsKt$fixedPeriodTicker$1.label = 2;
        if (qe3Var2.m(k34Var, tickerChannelsKt$fixedPeriodTicker$1) != objD) {
        }
    }
}
