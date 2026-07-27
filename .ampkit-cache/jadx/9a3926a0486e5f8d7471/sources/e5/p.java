package e5;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class p implements Cloneable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9824h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private File f9826l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9817a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f9818b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f9819c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f9820d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f9821e = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l f9822f = new l();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private m f9823g = new m();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f9827m = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f9825k = -1;

    public d a() {
        return this.f9820d;
    }

    public f b() {
        return this.f9821e;
    }

    public List c() {
        return this.f9817a;
    }

    public Object clone() {
        return super.clone();
    }

    public long d() {
        return this.f9825k;
    }

    public l e() {
        return this.f9822f;
    }

    public m f() {
        return this.f9823g;
    }

    public File g() {
        return this.f9826l;
    }

    public boolean h() {
        return this.f9824h;
    }

    public boolean i() {
        return this.f9827m;
    }

    public void j(d dVar) {
        this.f9820d = dVar;
    }

    public void k(f fVar) {
        this.f9821e = fVar;
    }

    public void l(boolean z5) {
        this.f9824h = z5;
    }

    public void m(long j6) {
        this.f9825k = j6;
    }

    public void n(l lVar) {
        this.f9822f = lVar;
    }

    public void o(m mVar) {
        this.f9823g = mVar;
    }

    public void p(boolean z5) {
        this.f9827m = z5;
    }

    public void q(File file) {
        this.f9826l = file;
    }
}
