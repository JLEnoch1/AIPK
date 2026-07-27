package defpackage;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes4.dex */
public class gs3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m80 f21638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f21639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f21640c;
    private final String[] d;
    private p80 e;
    private p80 f;
    private p80 g;
    private p80 h;
    private p80 i;
    private volatile String j;
    private volatile String k;
    private volatile String l;

    public gs3(m80 m80Var, String str, String[] strArr, String[] strArr2) {
        this.f21638a = m80Var;
        this.f21639b = str;
        this.f21640c = strArr;
        this.d = strArr2;
    }

    public p80 a() {
        if (this.i == null) {
            this.i = this.f21638a.f(mo3.i(this.f21639b));
        }
        return this.i;
    }

    public p80 b() {
        if (this.h == null) {
            p80 p80VarF = this.f21638a.f(mo3.j(this.f21639b, this.d));
            synchronized (this) {
                if (this.h == null) {
                    this.h = p80VarF;
                }
            }
            if (this.h != p80VarF) {
                p80VarF.close();
            }
        }
        return this.h;
    }

    public p80 c() {
        if (this.f == null) {
            p80 p80VarF = this.f21638a.f(mo3.k("INSERT OR REPLACE INTO ", this.f21639b, this.f21640c));
            synchronized (this) {
                if (this.f == null) {
                    this.f = p80VarF;
                }
            }
            if (this.f != p80VarF) {
                p80VarF.close();
            }
        }
        return this.f;
    }

    public p80 d() {
        if (this.e == null) {
            p80 p80VarF = this.f21638a.f(mo3.k("INSERT INTO ", this.f21639b, this.f21640c));
            synchronized (this) {
                if (this.e == null) {
                    this.e = p80VarF;
                }
            }
            if (this.e != p80VarF) {
                p80VarF.close();
            }
        }
        return this.e;
    }

    public String e() {
        if (this.j == null) {
            this.j = mo3.l(this.f21639b, ExifInterface.GPS_DIRECTION_TRUE, this.f21640c, false);
        }
        return this.j;
    }

    public String f() {
        if (this.k == null) {
            StringBuilder sb = new StringBuilder(e());
            sb.append("WHERE ");
            mo3.e(sb, ExifInterface.GPS_DIRECTION_TRUE, this.d);
            this.k = sb.toString();
        }
        return this.k;
    }

    public String g() {
        if (this.l == null) {
            this.l = e() + "WHERE ROWID=?";
        }
        return this.l;
    }

    public p80 h() {
        if (this.g == null) {
            p80 p80VarF = this.f21638a.f(mo3.n(this.f21639b, this.f21640c, this.d));
            synchronized (this) {
                if (this.g == null) {
                    this.g = p80VarF;
                }
            }
            if (this.g != p80VarF) {
                p80VarF.close();
            }
        }
        return this.g;
    }
}
