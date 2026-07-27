package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__LimitKt$take$2$1<T> implements my0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref$IntRef f23579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f23580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ my0<T> f23581c;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__LimitKt$take$2$1(Ref$IntRef ref$IntRef, int i, my0<? super T> my0Var) {
        this.f23579a = ref$IntRef;
        this.f23580b = i;
        this.f23581c = my0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.my0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t, o40<? super k34> o40Var) {
        FlowKt__LimitKt$take$2$1$emit$1 flowKt__LimitKt$take$2$1$emit$1;
        if (o40Var instanceof FlowKt__LimitKt$take$2$1$emit$1) {
            flowKt__LimitKt$take$2$1$emit$1 = (FlowKt__LimitKt$take$2$1$emit$1) o40Var;
            int i = flowKt__LimitKt$take$2$1$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$take$2$1$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$take$2$1$emit$1 = new FlowKt__LimitKt$take$2$1$emit$1(this, o40Var);
            }
        }
        Object obj = flowKt__LimitKt$take$2$1$emit$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__LimitKt$take$2$1$emit$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                p83.b(obj);
                return k34.f23233a;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
            return k34.f23233a;
        }
        p83.b(obj);
        Ref$IntRef ref$IntRef = this.f23579a;
        int i3 = ref$IntRef.element + 1;
        ref$IntRef.element = i3;
        if (i3 < this.f23580b) {
            my0<T> my0Var = this.f23581c;
            flowKt__LimitKt$take$2$1$emit$1.label = 1;
            if (my0Var.emit(t, flowKt__LimitKt$take$2$1$emit$1) == objD) {
                return objD;
            }
            return k34.f23233a;
        }
        my0<T> my0Var2 = this.f23581c;
        flowKt__LimitKt$take$2$1$emit$1.label = 2;
        if (FlowKt__LimitKt.c(my0Var2, t, flowKt__LimitKt$take$2$1$emit$1) == objD) {
            return objD;
        }
        return k34.f23233a;
    }
}
