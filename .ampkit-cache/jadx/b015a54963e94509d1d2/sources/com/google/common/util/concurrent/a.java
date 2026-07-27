package com.google.common.util.concurrent;

import com.google.common.util.concurrent.e;
import com.google.errorprone.annotations.ForOverride;
import defpackage.gv1;
import defpackage.nz2;
import defpackage.o31;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
abstract class a<I, O, F, T> extends e.a<O> implements Runnable {

    @CheckForNull
    gv1<? extends I> h;

    @CheckForNull
    F i;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    private static final class C0469a<I, O> extends a<I, O, o31<? super I, ? extends O>, O> {
        C0469a(gv1<? extends I> gv1Var, o31<? super I, ? extends O> o31Var) {
            super(gv1Var, o31Var);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public O H(o31<? super I, ? extends O> o31Var, I i) {
            return o31Var.apply(i);
        }

        @Override // com.google.common.util.concurrent.a
        void setResult(O o) {
            C(o);
        }
    }

    a(gv1<? extends I> gv1Var, F f) {
        this.h = (gv1) nz2.p(gv1Var);
        this.i = (F) nz2.p(f);
    }

    static <I, O> gv1<O> G(gv1<I> gv1Var, o31<? super I, ? extends O> o31Var, Executor executor) {
        nz2.p(o31Var);
        C0469a c0469a = new C0469a(gv1Var, o31Var);
        gv1Var.addListener(c0469a, l.b(executor, c0469a));
        return c0469a;
    }

    @ForOverride
    abstract T H(F f, I i) throws Exception;

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void n() {
        y(this.h);
        this.h = null;
        this.i = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        gv1<? extends I> gv1Var = this.h;
        F f = this.i;
        if ((isCancelled() | (gv1Var == null)) || (f == null)) {
            return;
        }
        this.h = null;
        if (gv1Var.isCancelled()) {
            E(gv1Var);
            return;
        }
        try {
            try {
                Object objH = H(f, f.a(gv1Var));
                this.i = null;
                setResult(objH);
            } catch (Throwable th) {
                try {
                    D(th);
                } finally {
                    this.i = null;
                }
            }
        } catch (Error e) {
            D(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e2) {
            D(e2);
        } catch (ExecutionException e3) {
            D(e3.getCause());
        }
    }

    @ForOverride
    abstract void setResult(T t);

    @Override // com.google.common.util.concurrent.AbstractFuture
    @CheckForNull
    protected String z() {
        String string;
        gv1<? extends I> gv1Var = this.h;
        F f = this.i;
        String strZ = super.z();
        if (gv1Var != null) {
            String strValueOf = String.valueOf(gv1Var);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 16);
            sb.append("inputFuture=[");
            sb.append(strValueOf);
            sb.append("], ");
            string = sb.toString();
        } else {
            string = "";
        }
        if (f == null) {
            if (strZ == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strZ.length() != 0 ? strValueOf2.concat(strZ) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(f);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 11 + strValueOf3.length());
        sb2.append(string);
        sb2.append("function=[");
        sb2.append(strValueOf3);
        sb2.append("]");
        return sb2.toString();
    }
}
