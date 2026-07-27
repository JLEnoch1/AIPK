package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class hv6<TResult> extends Task1<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f22006a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qo6 f22007b = new qo6();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22008c;
    private volatile boolean d;

    @Nullable
    private Object e;
    private Exception f;

    hv6() {
    }

    private final void u() {
        mz2.o(this.f22008c, "Task is not yet complete");
    }

    private final void v() {
        if (this.d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void w() {
        if (this.f22008c) {
            throw DuplicateTaskCompletionException.of(this);
        }
    }

    private final void x() {
        synchronized (this.f22006a) {
            if (this.f22008c) {
                this.f22007b.b(this);
            }
        }
    }

    @Override // defpackage.Task1
    @NonNull
    public final Task1<TResult> a(@NonNull Executor executor, @NonNull gm2 gm2Var) {
        this.f22007b.a(new i66(executor, gm2Var));
        x();
        return this;
    }

    @Override // defpackage.Task1
    @NonNull
    public final Task1<TResult> b(@NonNull hm2<TResult> hm2Var) {
        this.f22007b.a(new ua6(rs3.f26003a, hm2Var));
        x();
        return this;
    }

    @Override // defpackage.Task1
    @NonNull
    public final Task1<TResult> c(@NonNull Executor executor, @NonNull hm2<TResult> hm2Var) {
        this.f22007b.a(new ua6(executor, hm2Var));
        x();
        return this;
    }

    @Override // defpackage.Task1
    @NonNull
    public final Task1<TResult> d(@NonNull lm2 lm2Var) {
        e(rs3.f26003a, lm2Var);
        return this;
    }

    @Override // defpackage.Task1
    @NonNull
    public final Task1<TResult> e(@NonNull Executor executor, @NonNull lm2 lm2Var) {
        this.f22007b.a(new cf6(executor, lm2Var));
        x();
        return this;
    }

    @Override // defpackage.Task1
    @NonNull
    public final Task1<TResult> f(@NonNull bn2<? super TResult> bn2Var) {
        g(rs3.f26003a, bn2Var);
        return this;
    }

    @Override // defpackage.Task1
    @NonNull
    public final Task1<TResult> g(@NonNull Executor executor, @NonNull bn2<? super TResult> bn2Var) {
        this.f22007b.a(new kj6(executor, bn2Var));
        x();
        return this;
    }

    @Override // defpackage.Task1
    @NonNull
    public final <TContinuationResult> Task1<TContinuationResult> h(@NonNull n40<TResult, TContinuationResult> n40Var) {
        return i(rs3.f26003a, n40Var);
    }

    @Override // defpackage.Task1
    @NonNull
    public final <TContinuationResult> Task1<TContinuationResult> i(@NonNull Executor executor, @NonNull n40<TResult, TContinuationResult> n40Var) {
        hv6 hv6Var = new hv6();
        this.f22007b.a(new xx5(executor, n40Var, hv6Var));
        x();
        return hv6Var;
    }

    @Override // defpackage.Task1
    @Nullable
    public final Exception j() {
        Exception exc;
        synchronized (this.f22006a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.Task1
    public final TResult k() {
        TResult tresult;
        synchronized (this.f22006a) {
            u();
            v();
            Exception exc = this.f;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            tresult = (TResult) this.e;
        }
        return tresult;
    }

    @Override // defpackage.Task1
    public final boolean l() {
        return this.d;
    }

    @Override // defpackage.Task1
    public final boolean m() {
        boolean z;
        synchronized (this.f22006a) {
            z = this.f22008c;
        }
        return z;
    }

    @Override // defpackage.Task1
    public final boolean n() {
        boolean z;
        synchronized (this.f22006a) {
            z = false;
            if (this.f22008c && !this.d && this.f == null) {
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.Task1
    @NonNull
    public final <TContinuationResult> Task1<TContinuationResult> o(@NonNull ar3<TResult, TContinuationResult> ar3Var) {
        Executor executor = rs3.f26003a;
        hv6 hv6Var = new hv6();
        this.f22007b.a(new bm6(executor, ar3Var, hv6Var));
        x();
        return hv6Var;
    }

    public final void p(@NonNull Exception exc) {
        mz2.l(exc, "Exception must not be null");
        synchronized (this.f22006a) {
            w();
            this.f22008c = true;
            this.f = exc;
        }
        this.f22007b.b(this);
    }

    public final void q(@Nullable Object obj) {
        synchronized (this.f22006a) {
            w();
            this.f22008c = true;
            this.e = obj;
        }
        this.f22007b.b(this);
    }

    public final boolean r() {
        synchronized (this.f22006a) {
            if (this.f22008c) {
                return false;
            }
            this.f22008c = true;
            this.d = true;
            this.f22007b.b(this);
            return true;
        }
    }

    public final boolean s(@NonNull Exception exc) {
        mz2.l(exc, "Exception must not be null");
        synchronized (this.f22006a) {
            if (this.f22008c) {
                return false;
            }
            this.f22008c = true;
            this.f = exc;
            this.f22007b.b(this);
            return true;
        }
    }

    public final boolean t(@Nullable Object obj) {
        synchronized (this.f22006a) {
            if (this.f22008c) {
                return false;
            }
            this.f22008c = true;
            this.e = obj;
            this.f22007b.b(this);
            return true;
        }
    }
}
