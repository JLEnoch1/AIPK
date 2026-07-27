package b2;

import java.util.List;
import q2.f0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f3065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3066b;

    public d(i iVar, List list) {
        this.f3065a = iVar;
        this.f3066b = list;
    }

    @Override // b2.i
    public f0.a a(e eVar) {
        return new u1.d(this.f3065a.a(eVar), this.f3066b);
    }

    @Override // b2.i
    public f0.a b() {
        return new u1.d(this.f3065a.b(), this.f3066b);
    }
}
