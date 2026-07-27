package defpackage;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class dj1 extends fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f20189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final cj1 f20190b;

    public dj1(String str, @Nullable cj1 cj1Var) {
        this.f20190b = cj1Var;
        l(str);
    }

    @Override // defpackage.fl, defpackage.f13
    public void h(String str, String str2, boolean z) {
        cj1 cj1Var = this.f20190b;
        if (cj1Var != null) {
            cj1Var.a(this.f20189a, ej1.a(str2), z);
        }
    }

    public void l(String str) {
        this.f20189a = str;
    }
}
