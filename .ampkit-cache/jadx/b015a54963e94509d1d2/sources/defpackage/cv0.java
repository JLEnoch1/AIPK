package defpackage;

import android.net.Uri;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class cv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w20<io0> f19947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c13 f19948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19949c = 0;
    private int d;

    @Nullable
    private lr e;

    public cv0(w20<io0> w20Var, c13 c13Var) {
        this.f19947a = w20Var;
        this.f19948b = c13Var;
    }

    public w20<io0> a() {
        return this.f19947a;
    }

    public String b() {
        return this.f19948b.getId();
    }

    public long c() {
        return this.f19949c;
    }

    public f13 d() {
        return this.f19948b.e();
    }

    public int e() {
        return this.d;
    }

    @Nullable
    public lr f() {
        return this.e;
    }

    public Uri g() {
        return this.f19948b.c().o();
    }

    public c13 getContext() {
        return this.f19948b;
    }

    public void h(long j) {
        this.f19949c = j;
    }
}
