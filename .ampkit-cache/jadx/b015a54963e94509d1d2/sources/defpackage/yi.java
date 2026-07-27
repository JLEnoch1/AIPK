package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
final class yi extends p50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f28418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ox f28419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ox f28420c;
    private final String d;

    yi(Context context, ox oxVar, ox oxVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f28418a = context;
        if (oxVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f28419b = oxVar;
        if (oxVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f28420c = oxVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    @Override // defpackage.p50
    public Context b() {
        return this.f28418a;
    }

    @Override // defpackage.p50
    @NonNull
    public String c() {
        return this.d;
    }

    @Override // defpackage.p50
    public ox d() {
        return this.f28420c;
    }

    @Override // defpackage.p50
    public ox e() {
        return this.f28419b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p50)) {
            return false;
        }
        p50 p50Var = (p50) obj;
        return this.f28418a.equals(p50Var.b()) && this.f28419b.equals(p50Var.e()) && this.f28420c.equals(p50Var.d()) && this.d.equals(p50Var.c());
    }

    public int hashCode() {
        return ((((((this.f28418a.hashCode() ^ 1000003) * 1000003) ^ this.f28419b.hashCode()) * 1000003) ^ this.f28420c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f28418a + ", wallClock=" + this.f28419b + ", monotonicClock=" + this.f28420c + ", backendName=" + this.d + "}";
    }
}
