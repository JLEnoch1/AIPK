package defpackage;

import freemarker.template.utility.ClassUtil;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ap2 {
    public abstract String a();

    public abstract String b();

    public abstract boolean c();

    protected String d() {
        return "";
    }

    public final String toString() {
        String strD = d();
        StringBuilder sb = new StringBuilder();
        sb.append(b());
        sb.append("(mimeType=");
        sb.append(iq3.G(a()));
        sb.append(", class=");
        sb.append(ClassUtil.j(this, true));
        sb.append(strD.length() != 0 ? ", " : "");
        sb.append(strD);
        sb.append(")");
        return sb.toString();
    }
}
