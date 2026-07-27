package defpackage;

import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class xx<T> extends c0<yx<T>> {
    private xx(b13<yx<T>> b13Var, hi3 hi3Var, s63 s63Var) {
        super(b13Var, hi3Var, s63Var);
    }

    public static <T> y70<yx<T>> y(b13<yx<T>> b13Var, hi3 hi3Var, s63 s63Var) {
        if (z21.d()) {
            z21.a("CloseableProducerToDataSourceAdapter#create");
        }
        xx xxVar = new xx(b13Var, hi3Var, s63Var);
        if (z21.d()) {
            z21.b();
        }
        return xxVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void w(yx<T> yxVar, int i) {
        super.w(yx.r(yxVar), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.datasource.AbstractDataSource
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void e(yx<T> yxVar) {
        yx.w(yxVar);
    }

    @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
    @Nullable
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public yx<T> getResult() {
        return yx.r((yx) super.getResult());
    }
}
