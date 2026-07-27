package defpackage;

import defpackage.rd4;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.a;

/* JADX INFO: loaded from: classes4.dex */
class qd4<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<T, ?> f25527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<rd4> f25528b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25529c;

    qd4(a<T, ?> aVar, String str) {
        this.f25527a = aVar;
        this.f25529c = str;
    }

    void a(rd4 rd4Var, rd4... rd4VarArr) {
        d(rd4Var);
        this.f25528b.add(rd4Var);
        for (rd4 rd4Var2 : rd4VarArr) {
            d(rd4Var2);
            this.f25528b.add(rd4Var2);
        }
    }

    void b(StringBuilder sb, List<Object> list, rd4 rd4Var) {
        d(rd4Var);
        rd4Var.b(sb, this.f25529c);
        rd4Var.a(list);
    }

    void c(StringBuilder sb, String str, List<Object> list) {
        ListIterator<rd4> listIterator = this.f25528b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb.append(" AND ");
            }
            rd4 next = listIterator.next();
            next.b(sb, str);
            next.a(list);
        }
    }

    void d(rd4 rd4Var) {
        if (rd4Var instanceof rd4.b) {
            e(((rd4.b) rd4Var).d);
        }
    }

    void e(a23 a23Var) {
        a<T, ?> aVar = this.f25527a;
        if (aVar != null) {
            a23[] properties = aVar.getProperties();
            int length = properties.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (a23Var == properties[i]) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                return;
            }
            throw new DaoException("Property '" + a23Var.f1158c + "' is not part of " + this.f25527a);
        }
    }

    rd4 f(String str, rd4 rd4Var, rd4 rd4Var2, rd4... rd4VarArr) {
        StringBuilder sb = new StringBuilder("(");
        ArrayList arrayList = new ArrayList();
        b(sb, arrayList, rd4Var);
        sb.append(str);
        b(sb, arrayList, rd4Var2);
        for (rd4 rd4Var3 : rd4VarArr) {
            sb.append(str);
            b(sb, arrayList, rd4Var3);
        }
        sb.append(')');
        return new rd4.c(sb.toString(), arrayList.toArray());
    }

    boolean g() {
        return this.f25528b.isEmpty();
    }
}
