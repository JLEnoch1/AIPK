package e4;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f9733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9735d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9732a = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9736e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9737f = 0;

    public d(b bVar) {
        this.f9733b = bVar;
    }

    public void a(int i6, e eVar) {
        this.f9732a.add(i6, eVar);
        this.f9734c = this.f9734c + eVar.f() + eVar.g();
        this.f9735d = Math.max(this.f9735d, eVar.i() + eVar.h());
    }

    public void b(e eVar) {
        a(this.f9732a.size(), eVar);
    }

    public boolean c(e eVar) {
        return (this.f9734c + eVar.f()) + eVar.g() <= this.f9733b.d();
    }

    public int d() {
        return this.f9734c;
    }

    public int e() {
        return this.f9737f;
    }

    public int f() {
        return this.f9736e;
    }

    public int g() {
        return this.f9735d;
    }

    public List h() {
        return this.f9732a;
    }

    public int i() {
        return this.f9733b.f() == 0 ? this.f9737f : this.f9736e;
    }

    public int j() {
        return this.f9733b.f() == 0 ? this.f9736e : this.f9737f;
    }

    public void k(int i6) {
        this.f9734c = i6;
    }

    public void l(int i6) {
        this.f9737f = i6;
    }

    public void m(int i6) {
        this.f9736e = i6;
    }

    public void n(int i6) {
        this.f9735d = i6;
    }
}
