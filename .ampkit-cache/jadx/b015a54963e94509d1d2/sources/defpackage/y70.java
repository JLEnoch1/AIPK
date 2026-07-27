package defpackage;

import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface y70<T> {
    boolean a();

    @Nullable
    Throwable b();

    void c(c80<T> c80Var, Executor executor);

    boolean close();

    boolean d();

    float getProgress();

    @Nullable
    T getResult();

    boolean isFinished();
}
