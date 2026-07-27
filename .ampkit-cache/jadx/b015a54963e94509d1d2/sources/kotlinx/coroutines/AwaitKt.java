package kotlinx.coroutines;

import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.wp1;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class AwaitKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Collection<? extends wp1> collection, o40<? super k34> o40Var) {
        AwaitKt$joinAll$3 awaitKt$joinAll$3;
        Iterator it;
        if (o40Var instanceof AwaitKt$joinAll$3) {
            awaitKt$joinAll$3 = (AwaitKt$joinAll$3) o40Var;
            int i = awaitKt$joinAll$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$3.label = i - Integer.MIN_VALUE;
            } else {
                awaitKt$joinAll$3 = new AwaitKt$joinAll$3(o40Var);
            }
        }
        Object obj = awaitKt$joinAll$3.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = awaitKt$joinAll$3.label;
        if (i2 == 0) {
            p83.b(obj);
            it = collection.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) awaitKt$joinAll$3.L$0;
            p83.b(obj);
        }
        while (it.hasNext()) {
            wp1 wp1Var = (wp1) it.next();
            awaitKt$joinAll$3.L$0 = it;
            awaitKt$joinAll$3.label = 1;
            if (wp1Var.g(awaitKt$joinAll$3) == objD) {
                return objD;
            }
        }
        return k34.f23233a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(wp1[] wp1VarArr, o40<? super k34> o40Var) {
        AwaitKt$joinAll$1 awaitKt$joinAll$1;
        int i;
        wp1[] wp1VarArr2;
        int length;
        if (o40Var instanceof AwaitKt$joinAll$1) {
            awaitKt$joinAll$1 = (AwaitKt$joinAll$1) o40Var;
            int i2 = awaitKt$joinAll$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awaitKt$joinAll$1.label = i2 - Integer.MIN_VALUE;
            } else {
                awaitKt$joinAll$1 = new AwaitKt$joinAll$1(o40Var);
            }
        }
        Object obj = awaitKt$joinAll$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i3 = awaitKt$joinAll$1.label;
        if (i3 == 0) {
            p83.b(obj);
            i = 0;
            wp1VarArr2 = wp1VarArr;
            length = wp1VarArr.length;
            if (i < length) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            length = awaitKt$joinAll$1.I$1;
            i = awaitKt$joinAll$1.I$0;
            wp1[] wp1VarArr3 = (wp1[]) awaitKt$joinAll$1.L$0;
            p83.b(obj);
            wp1VarArr2 = wp1VarArr3;
            i++;
            if (i < length) {
                wp1 wp1Var = wp1VarArr2[i];
                awaitKt$joinAll$1.L$0 = wp1VarArr2;
                awaitKt$joinAll$1.I$0 = i;
                awaitKt$joinAll$1.I$1 = length;
                awaitKt$joinAll$1.label = 1;
                if (wp1Var.g(awaitKt$joinAll$1) == objD) {
                    return objD;
                }
                i++;
                if (i < length) {
                    return k34.f23233a;
                }
            }
        }
    }
}
