package w3;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f14525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f14526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f14527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f14529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14530g;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i6 = 0; i6 < length; i6++) {
            char c6 = (char) (bytes[i6] & 255);
            if (c6 == '?' && str.charAt(i6) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c6);
        }
        this.f14524a = sb.toString();
        this.f14525b = l.FORCE_NONE;
        this.f14526c = new StringBuilder(str.length());
        this.f14528e = -1;
    }

    private int h() {
        return this.f14524a.length() - this.f14530g;
    }

    public int a() {
        return this.f14526c.length();
    }

    public StringBuilder b() {
        return this.f14526c;
    }

    public char c() {
        return this.f14524a.charAt(this.f14527d);
    }

    public String d() {
        return this.f14524a;
    }

    public int e() {
        return this.f14528e;
    }

    public int f() {
        return h() - this.f14527d;
    }

    public k g() {
        return this.f14529f;
    }

    public boolean i() {
        return this.f14527d < h();
    }

    public void j() {
        this.f14528e = -1;
    }

    public void k() {
        this.f14529f = null;
    }

    public void l(com.google.zxing.f fVar, com.google.zxing.f fVar2) {
    }

    public void m(int i6) {
        this.f14530g = i6;
    }

    public void n(l lVar) {
        this.f14525b = lVar;
    }

    public void o(int i6) {
        this.f14528e = i6;
    }

    public void p() {
        q(a());
    }

    public void q(int i6) {
        k kVar = this.f14529f;
        if (kVar == null || i6 > kVar.a()) {
            this.f14529f = k.l(i6, this.f14525b, null, null, true);
        }
    }

    public void r(char c6) {
        this.f14526c.append(c6);
    }

    public void s(String str) {
        this.f14526c.append(str);
    }
}
