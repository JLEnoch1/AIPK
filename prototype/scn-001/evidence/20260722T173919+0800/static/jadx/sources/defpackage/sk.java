package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class sk<T> implements c80<T> {
    @Override // defpackage.c80
    public void b(y70<T> y70Var) {
        boolean zIsFinished = y70Var.isFinished();
        try {
            f(y70Var);
        } finally {
            if (zIsFinished) {
                y70Var.close();
            }
        }
    }

    @Override // defpackage.c80
    public void c(y70<T> y70Var) {
        try {
            e(y70Var);
        } finally {
            y70Var.close();
        }
    }

    @Override // defpackage.c80
    public void d(y70<T> y70Var) {
    }

    protected abstract void e(y70<T> y70Var);

    protected abstract void f(y70<T> y70Var);
}
