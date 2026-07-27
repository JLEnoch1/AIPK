package q;

import q.f;

/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12900m;

    public g(m mVar) {
        super(mVar);
        this.f12892e = mVar instanceof j ? f.a.HORIZONTAL_DIMENSION : f.a.VERTICAL_DIMENSION;
    }

    @Override // q.f
    public void d(int i6) {
        if (this.f12897j) {
            return;
        }
        this.f12897j = true;
        this.f12894g = i6;
        for (d dVar : this.f12898k) {
            dVar.a(dVar);
        }
    }
}
