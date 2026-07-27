package e5;

/* JADX INFO: loaded from: classes.dex */
public class a extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f5.b f9752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f9753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f5.a f9754e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f5.d f9755f;

    public a() {
        b(b5.c.AES_EXTRA_DATA_RECORD);
        this.f9751b = 7;
        this.f9752c = f5.b.TWO;
        this.f9753d = "AE";
        this.f9754e = f5.a.KEY_STRENGTH_256;
        this.f9755f = f5.d.DEFLATE;
    }

    public f5.a c() {
        return this.f9754e;
    }

    public f5.b d() {
        return this.f9752c;
    }

    public f5.d e() {
        return this.f9755f;
    }

    public int f() {
        return this.f9751b;
    }

    public String g() {
        return this.f9753d;
    }

    public void h(f5.a aVar) {
        this.f9754e = aVar;
    }

    public void i(f5.b bVar) {
        this.f9752c = bVar;
    }

    public void j(f5.d dVar) {
        this.f9755f = dVar;
    }

    public void k(int i6) {
        this.f9751b = i6;
    }

    public void l(String str) {
        this.f9753d = str;
    }
}
