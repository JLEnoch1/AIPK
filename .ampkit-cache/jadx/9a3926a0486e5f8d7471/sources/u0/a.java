package u0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f13672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List f13673b = new ArrayList();

    @Override // u0.c
    public b a() {
        if (this.f13672a == null) {
            this.f13672a = new b();
        }
        return this.f13672a;
    }

    @Override // u0.c
    public List b() {
        return this.f13673b;
    }

    @Override // u0.c
    public void c(b bVar) {
        this.f13672a = bVar;
        this.f13673b.clear();
    }

    protected int e(float f6, float f7) {
        return Math.max(1, (int) ((3.063052912151454d / Math.asin(f7 / f6)) + 0.5d));
    }

    protected int f() {
        return Math.round(this.f13672a.f13678e * 255.0f);
    }
}
