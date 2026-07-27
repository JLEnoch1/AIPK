package cn.sharesdk.framework.utils.QRCodeUtil.a;

import cn.sharesdk.framework.utils.QRCodeUtil.i;
import cn.sharesdk.framework.utils.QRCodeUtil.n;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f2828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cn.sharesdk.framework.utils.QRCodeUtil.f f2829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private n f2830c;
    private int d = -1;
    private b e;

    public static boolean b(int i) {
        return i >= 0 && i < 8;
    }

    public b a() {
        return this.e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f2828a);
        sb.append("\n ecLevel: ");
        sb.append(this.f2829b);
        sb.append("\n version: ");
        sb.append(this.f2830c);
        sb.append("\n maskPattern: ");
        sb.append(this.d);
        if (this.e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public void a(i iVar) {
        this.f2828a = iVar;
    }

    public void a(cn.sharesdk.framework.utils.QRCodeUtil.f fVar) {
        this.f2829b = fVar;
    }

    public void a(n nVar) {
        this.f2830c = nVar;
    }

    public void a(int i) {
        this.d = i;
    }

    public void a(b bVar) {
        this.e = bVar;
    }
}
