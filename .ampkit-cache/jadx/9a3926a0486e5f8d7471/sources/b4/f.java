package b4;

import com.google.zxing.qrcode.decoder.h;
import com.google.zxing.qrcode.decoder.j;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f3160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.zxing.qrcode.decoder.f f3161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f3162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3163d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f3164e;

    public static boolean b(int i6) {
        return i6 >= 0 && i6 < 8;
    }

    public b a() {
        return this.f3164e;
    }

    public void c(com.google.zxing.qrcode.decoder.f fVar) {
        this.f3161b = fVar;
    }

    public void d(int i6) {
        this.f3163d = i6;
    }

    public void e(b bVar) {
        this.f3164e = bVar;
    }

    public void f(h hVar) {
        this.f3160a = hVar;
    }

    public void g(j jVar) {
        this.f3162c = jVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f3160a);
        sb.append("\n ecLevel: ");
        sb.append(this.f3161b);
        sb.append("\n version: ");
        sb.append(this.f3162c);
        sb.append("\n maskPattern: ");
        sb.append(this.f3163d);
        if (this.f3164e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f3164e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
