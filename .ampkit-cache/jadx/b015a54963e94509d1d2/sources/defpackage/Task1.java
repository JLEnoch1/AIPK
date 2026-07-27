package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Task1<TResult> {
    @NonNull
    public abstract Task1<TResult> a(@NonNull Executor executor, @NonNull gm2 gm2Var);

    @NonNull
    public abstract Task1<TResult> b(@NonNull hm2<TResult> hm2Var);

    @NonNull
    public abstract Task1<TResult> c(@NonNull Executor executor, @NonNull hm2<TResult> hm2Var);

    @NonNull
    public abstract Task1<TResult> d(@NonNull lm2 lm2Var);

    @NonNull
    public abstract Task1<TResult> e(@NonNull Executor executor, @NonNull lm2 lm2Var);

    @NonNull
    public abstract Task1<TResult> f(@NonNull bn2<? super TResult> bn2Var);

    @NonNull
    public abstract Task1<TResult> g(@NonNull Executor executor, @NonNull bn2<? super TResult> bn2Var);

    @NonNull
    public abstract <TContinuationResult> Task1<TContinuationResult> h(@NonNull n40<TResult, TContinuationResult> n40Var);

    @NonNull
    public abstract <TContinuationResult> Task1<TContinuationResult> i(@NonNull Executor executor, @NonNull n40<TResult, TContinuationResult> n40Var);

    @Nullable
    public abstract Exception j();

    public abstract TResult k();

    public abstract boolean l();

    public abstract boolean m();

    public abstract boolean n();

    @NonNull
    public abstract <TContinuationResult> Task1<TContinuationResult> o(@NonNull ar3<TResult, TContinuationResult> ar3Var);
}
