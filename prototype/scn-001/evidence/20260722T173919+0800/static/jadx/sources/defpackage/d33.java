package defpackage;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.greendao.a;

/* JADX INFO: loaded from: classes4.dex */
public class d33<T> {
    public static boolean k;
    public static boolean l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qd4<T> f20007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f20008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f20009c;
    private final List<kq1<T, ?>> d;
    private final a<T, ?> e;
    private final String f;
    private Integer g;
    private Integer h;
    private boolean i;
    private String j;

    protected d33(a<T, ?> aVar) {
        this(aVar, ExifInterface.GPS_DIRECTION_TRUE);
    }

    private void b(StringBuilder sb, String str) {
        this.f20009c.clear();
        for (kq1<T, ?> kq1Var : this.d) {
            sb.append(" JOIN ");
            sb.append('\"');
            sb.append(kq1Var.f23693b.getTablename());
            sb.append('\"');
            sb.append(' ');
            sb.append(kq1Var.e);
            sb.append(" ON ");
            mo3.h(sb, kq1Var.f23692a, kq1Var.f23694c).append('=');
            mo3.h(sb, kq1Var.e, kq1Var.d);
        }
        boolean z = !this.f20007a.g();
        if (z) {
            sb.append(" WHERE ");
            this.f20007a.c(sb, str, this.f20009c);
        }
        for (kq1<T, ?> kq1Var2 : this.d) {
            if (!kq1Var2.f.g()) {
                if (z) {
                    sb.append(" AND ");
                } else {
                    sb.append(" WHERE ");
                    z = true;
                }
                kq1Var2.f.c(sb, kq1Var2.e, this.f20009c);
            }
        }
    }

    private int e(StringBuilder sb) {
        if (this.g == null) {
            return -1;
        }
        sb.append(" LIMIT ?");
        this.f20009c.add(this.g);
        return this.f20009c.size() - 1;
    }

    private int f(StringBuilder sb) {
        if (this.h == null) {
            return -1;
        }
        if (this.g == null) {
            throw new IllegalStateException("Offset cannot be set without limit");
        }
        sb.append(" OFFSET ?");
        this.f20009c.add(this.h);
        return this.f20009c.size() - 1;
    }

    private void g(String str) {
        if (k) {
            b70.a("Built SQL for query: " + str);
        }
        if (l) {
            b70.a("Values for query: " + this.f20009c);
        }
    }

    private StringBuilder i() {
        StringBuilder sb = new StringBuilder(mo3.l(this.e.getTablename(), this.f, this.e.getAllColumns(), this.i));
        b(sb, this.f);
        StringBuilder sb2 = this.f20008b;
        if (sb2 != null && sb2.length() > 0) {
            sb.append(" ORDER BY ");
            sb.append((CharSequence) this.f20008b);
        }
        return sb;
    }

    public static <T2> d33<T2> j(a<T2, ?> aVar) {
        return new d33<>(aVar);
    }

    public rd4 a(rd4 rd4Var, rd4 rd4Var2, rd4... rd4VarArr) {
        return this.f20007a.f(" AND ", rd4Var, rd4Var2, rd4VarArr);
    }

    public c33<T> c() {
        StringBuilder sbI = i();
        int iE = e(sbI);
        int iF = f(sbI);
        String string = sbI.toString();
        g(string);
        return c33.c(this.e, string, this.f20009c.toArray(), iE, iF);
    }

    public h50<T> d() {
        StringBuilder sb = new StringBuilder(mo3.m(this.e.getTablename(), this.f));
        b(sb, this.f);
        String string = sb.toString();
        g(string);
        return h50.d(this.e, string, this.f20009c.toArray());
    }

    public long h() {
        return d().c();
    }

    public d33<T> k(int i) {
        this.g = Integer.valueOf(i);
        return this;
    }

    public List<T> l() {
        return c().f();
    }

    public d33<T> m(int i) {
        this.h = Integer.valueOf(i);
        return this;
    }

    public T n() {
        return c().g();
    }

    public d33<T> o(rd4 rd4Var, rd4... rd4VarArr) {
        this.f20007a.a(rd4Var, rd4VarArr);
        return this;
    }

    protected d33(a<T, ?> aVar, String str) {
        this.e = aVar;
        this.f = str;
        this.f20009c = new ArrayList();
        this.d = new ArrayList();
        this.f20007a = new qd4<>(aVar, str);
        this.j = " COLLATE NOCASE";
    }
}
