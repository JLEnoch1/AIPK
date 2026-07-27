package kotlinx.coroutines.flow;

import defpackage.cl1;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1<T> implements ly0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ly0 f23572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t31 f23573b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1$1, reason: invalid class name */
    @j90(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {113, 114}, m = "collect")
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(o40 o40Var) {
            super(o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(ly0 ly0Var, t31 t31Var) {
        this.f23572a = ly0Var;
        this.f23573b = t31Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ly0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(my0<? super T> my0Var, o40<? super k34> o40Var) {
        AnonymousClass1 anonymousClass1;
        FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1<T> flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
        if (o40Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) o40Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(o40Var);
            }
        }
        Object objF = anonymousClass1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            p83.b(objF);
            ly0 ly0Var = this.f23572a;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = my0Var;
            anonymousClass1.label = 1;
            objF = c.f(ly0Var, my0Var, anonymousClass1);
            if (objF == objD) {
                return objD;
            }
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(objF);
                return k34.f23233a;
            }
            my0Var = (my0) anonymousClass1.L$1;
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) anonymousClass1.L$0;
            p83.b(objF);
        }
        Throwable th = (Throwable) objF;
        if (th != null) {
            t31 t31Var = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.f23573b;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            cl1.c(6);
            Object objInvoke = t31Var.invoke(my0Var, th, anonymousClass1);
            cl1.c(7);
            if (objInvoke == objD) {
                return objD;
            }
        }
        return k34.f23233a;
    }
}
