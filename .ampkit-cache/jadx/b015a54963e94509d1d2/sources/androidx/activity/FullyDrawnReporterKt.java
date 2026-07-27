package androidx.activity;

import defpackage.cl1;
import defpackage.e31;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class FullyDrawnReporterKt {

    /* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1, reason: invalid class name */
    @j90(c = "androidx.activity.FullyDrawnReporterKt", f = "FullyDrawnReporter.kt", l = {185}, m = "reportWhenComplete")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(o40<? super AnonymousClass1> o40Var) {
            super(o40Var);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FullyDrawnReporterKt.reportWhenComplete(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, k34] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object reportWhenComplete(FullyDrawnReporter fullyDrawnReporter, e31<? super o40<? super k34>, ? extends Object> e31Var, o40<? super k34> o40Var) {
        AnonymousClass1 anonymousClass1;
        FullyDrawnReporter fullyDrawnReporter2;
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
        Object objD = b.d();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                p83.b(obj);
                fullyDrawnReporter.addReporter();
                if (fullyDrawnReporter.isFullyDrawnReported()) {
                    return k34.f23233a;
                }
                anonymousClass1.L$0 = fullyDrawnReporter;
                anonymousClass1.label = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (e31Var.invoke(anonymousClass1) == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) anonymousClass1.L$0;
                p83.b(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            cl1.b(1);
            fullyDrawnReporter2.removeReporter();
            cl1.a(1);
            fullyDrawnReporter = k34.f23233a;
            return fullyDrawnReporter;
        } catch (Throwable th) {
            cl1.b(1);
            fullyDrawnReporter.removeReporter();
            cl1.a(1);
            throw th;
        }
    }

    private static final Object reportWhenComplete$$forInline(FullyDrawnReporter fullyDrawnReporter, e31<? super o40<? super k34>, ? extends Object> e31Var, o40<? super k34> o40Var) {
        fullyDrawnReporter.addReporter();
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return k34.f23233a;
        }
        try {
            e31Var.invoke(o40Var);
            cl1.b(1);
            fullyDrawnReporter.removeReporter();
            cl1.a(1);
            return k34.f23233a;
        } catch (Throwable th) {
            cl1.b(1);
            fullyDrawnReporter.removeReporter();
            cl1.a(1);
            throw th;
        }
    }
}
