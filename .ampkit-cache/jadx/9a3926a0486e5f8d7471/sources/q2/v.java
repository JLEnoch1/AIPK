package q2;

import q2.a0;

/* JADX INFO: loaded from: classes.dex */
public final class v extends a0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f13115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i0 f13116c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13117d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13119f;

    public v(String str) {
        this(str, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // q2.a0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public u b(a0.f fVar) {
        u uVar = new u(this.f13115b, this.f13117d, this.f13118e, this.f13119f, fVar);
        i0 i0Var = this.f13116c;
        if (i0Var != null) {
            uVar.i(i0Var);
        }
        return uVar;
    }

    public v(String str, i0 i0Var) {
        this(str, i0Var, 8000, 8000, false);
    }

    public v(String str, i0 i0Var, int i6, int i7, boolean z5) {
        this.f13115b = com.google.android.exoplayer2.util.a.d(str);
        this.f13116c = i0Var;
        this.f13117d = i6;
        this.f13118e = i7;
        this.f13119f = z5;
    }
}
