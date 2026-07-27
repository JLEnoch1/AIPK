package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class el implements nn2 {
    private Boolean g(String str) {
        Object objA = a(str);
        if (objA instanceof Boolean) {
            return (Boolean) objA;
        }
        return null;
    }

    private String i() {
        return (String) a("sql");
    }

    private List<Object> j() {
        return (List) a("arguments");
    }

    @Override // defpackage.nn2
    public boolean b() {
        return c("transactionId") && getTransactionId() == null;
    }

    @Override // defpackage.nn2
    public Boolean d() {
        return g("inTransaction");
    }

    @Override // defpackage.nn2
    public jo3 e() {
        return new jo3(i(), j());
    }

    @Override // defpackage.nn2
    public boolean f() {
        return Boolean.TRUE.equals(a("noResult"));
    }

    @Override // defpackage.nn2
    @Nullable
    public Integer getTransactionId() {
        return (Integer) a("transactionId");
    }

    public boolean h() {
        return Boolean.TRUE.equals(a("continueOnError"));
    }

    @NonNull
    public String toString() {
        return "" + getMethod() + " " + i() + " " + j();
    }
}
