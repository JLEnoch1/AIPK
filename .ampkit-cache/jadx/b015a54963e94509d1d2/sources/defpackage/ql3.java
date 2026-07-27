package defpackage;

import com.facebook.datasource.AbstractDataSource;

/* JADX INFO: loaded from: classes3.dex */
public class ql3<T> extends AbstractDataSource<T> {
    private ql3() {
    }

    public static <T> ql3<T> q() {
        return new ql3<>();
    }

    @Override // com.facebook.datasource.AbstractDataSource
    public boolean k(Throwable th) {
        return super.k((Throwable) kz2.g(th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.datasource.AbstractDataSource
    public boolean setResult(T t, boolean z) {
        return super.setResult(kz2.g(t), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setResult(T t) {
        return super.setResult(kz2.g(t), true);
    }
}
