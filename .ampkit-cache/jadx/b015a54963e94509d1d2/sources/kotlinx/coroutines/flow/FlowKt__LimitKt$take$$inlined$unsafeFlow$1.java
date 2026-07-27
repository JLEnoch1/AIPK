package kotlinx.coroutines.flow;

import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.py0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__LimitKt$take$$inlined$unsafeFlow$1<T> implements ly0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ly0 f23577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f23578b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1$1, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", l = {115}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(o40 o40Var) {
            super(o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__LimitKt$take$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__LimitKt$take$$inlined$unsafeFlow$1(ly0 ly0Var, int i) {
        this.f23577a = ly0Var;
        this.f23578b = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, my0, my0<? super T>] */
    /* JADX WARN: Type inference failed for: r7v1, types: [my0] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // defpackage.ly0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(my0<? super T> my0Var, o40<? super k34> o40Var) {
        AnonymousClass1 anonymousClass1;
        if (o40Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) o40Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(o40Var);
            }
        }
        Object obj = anonymousClass1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                p83.b(obj);
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ly0 ly0Var = this.f23577a;
                FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1 = new FlowKt__LimitKt$take$2$1(ref$IntRef, this.f23578b, my0Var);
                anonymousClass1.L$0 = my0Var;
                anonymousClass1.label = 1;
                Object objCollect = ly0Var.collect(flowKt__LimitKt$take$2$1, anonymousClass1);
                my0Var = objCollect;
                if (objCollect == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z = (my0<? super T>) ((my0) anonymousClass1.L$0);
                p83.b(obj);
                my0Var = z;
            }
        } catch (AbortFlowException e) {
            py0.a(e, my0Var);
        }
        return k34.f23233a;
    }
}
