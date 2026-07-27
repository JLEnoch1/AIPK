package kotlinx.coroutines.flow.internal;

import defpackage.g13;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.qe3;
import defpackage.s31;
import defpackage.uk2;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1", f = "Combine.kt", l = {92}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1$second$1 extends SuspendLambda implements s31<g13<? super Object>, o40<? super k34>, Object> {
    final /* synthetic */ ly0<Object> $flow2;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$second$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g13<Object> f23626a;

        AnonymousClass1(g13<Object> g13Var) {
            this.f23626a = g13Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.my0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(Object obj, o40<? super k34> o40Var) {
            CombineKt$zipImpl$1$1$second$1$1$emit$1 combineKt$zipImpl$1$1$second$1$1$emit$1;
            if (o40Var instanceof CombineKt$zipImpl$1$1$second$1$1$emit$1) {
                combineKt$zipImpl$1$1$second$1$1$emit$1 = (CombineKt$zipImpl$1$1$second$1$1$emit$1) o40Var;
                int i = combineKt$zipImpl$1$1$second$1$1$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    combineKt$zipImpl$1$1$second$1$1$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    combineKt$zipImpl$1$1$second$1$1$emit$1 = new CombineKt$zipImpl$1$1$second$1$1$emit$1(this, o40Var);
                }
            }
            Object obj2 = combineKt$zipImpl$1$1$second$1$1$emit$1.result;
            Object objD = kotlin.coroutines.intrinsics.b.d();
            int i2 = combineKt$zipImpl$1$1$second$1$1$emit$1.label;
            if (i2 == 0) {
                p83.b(obj2);
                qe3<Object> channel = this.f23626a.getChannel();
                if (obj == null) {
                    obj = uk2.f26819a;
                }
                combineKt$zipImpl$1$1$second$1$1$emit$1.label = 1;
                if (channel.m(obj, combineKt$zipImpl$1$1$second$1$1$emit$1) == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj2);
            }
            return k34.f23233a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CombineKt$zipImpl$1$1$second$1(ly0<Object> ly0Var, o40<? super CombineKt$zipImpl$1$1$second$1> o40Var) {
        super(2, o40Var);
        this.$flow2 = ly0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        CombineKt$zipImpl$1$1$second$1 combineKt$zipImpl$1$1$second$1 = new CombineKt$zipImpl$1$1$second$1(this.$flow2, o40Var);
        combineKt$zipImpl$1$1$second$1.L$0 = obj;
        return combineKt$zipImpl$1$1$second$1;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(g13<Object> g13Var, o40<? super k34> o40Var) {
        return ((CombineKt$zipImpl$1$1$second$1) create(g13Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(g13<? super Object> g13Var, o40<? super k34> o40Var) {
        return invoke2((g13<Object>) g13Var, o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            g13 g13Var = (g13) this.L$0;
            ly0<Object> ly0Var = this.$flow2;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(g13Var);
            this.label = 1;
            if (ly0Var.collect(anonymousClass1, this) == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return k34.f23233a;
    }
}
