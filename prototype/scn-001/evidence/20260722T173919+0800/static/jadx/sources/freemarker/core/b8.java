package freemarker.core;

import defpackage.bo0;
import defpackage.qu3;
import freemarker.template.TemplateException;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class b8 extends w7 {
    private f5 j;
    Map k;
    private volatile transient SoftReference l;

    b8(f5 f5Var, Map map, x7 x7Var) {
        this.j = f5Var;
        this.k = map;
        n0(x7Var);
    }

    private List p0() {
        List list;
        SoftReference softReference = this.l;
        if (softReference != null && (list = (List) softReference.get()) != null) {
            return list;
        }
        List listB = v6.b(this.k);
        this.l = new SoftReference(listB);
        return listB;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        Map map;
        qu3 qu3VarG3 = environment.g3(this.j);
        if (qu3VarG3 == null) {
            throw new UnexpectedTypeException(this.j, this.j.K(environment), "transform", new Class[]{qu3.class}, environment);
        }
        Map map2 = this.k;
        if (map2 == null || map2.isEmpty()) {
            map = bo0.f2195a;
        } else {
            map = new HashMap();
            for (Map.Entry entry : this.k.entrySet()) {
                map.put((String) entry.getKey(), ((f5) entry.getValue()).K(environment));
            }
        }
        environment.a4(L(), qu3VarG3, map);
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        sb.append(' ');
        sb.append(this.j);
        if (this.k != null) {
            for (Map.Entry entry : p0()) {
                sb.append(' ');
                sb.append(entry.getKey());
                sb.append('=');
                k8.a(sb, (f5) entry.getValue());
            }
        }
        if (z) {
            sb.append(">");
            sb.append(N());
            sb.append("</");
            sb.append(q());
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // freemarker.core.w7
    boolean f0() {
        return true;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#transform";
    }

    @Override // freemarker.core.z7
    int s() {
        Map map = this.k;
        return (map != null ? map.size() * 2 : 0) + 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.K;
        }
        int i2 = i - 1;
        if (i2 < this.k.size() * 2) {
            return i2 % 2 == 0 ? h7.C : h7.D;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        int i2;
        if (i == 0) {
            return this.j;
        }
        Map map = this.k;
        if (map == null || i - 1 >= map.size() * 2) {
            throw new IndexOutOfBoundsException();
        }
        Map.Entry entry = (Map.Entry) p0().get(i2 / 2);
        return i2 % 2 == 0 ? entry.getKey() : entry.getValue();
    }
}
