package defpackage;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.a;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class tb1 {
    private String h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private rq0 f26442a = rq0.g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LongSerializationPolicy f26443b = LongSerializationPolicy.DEFAULT;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private fv0 f26444c = FieldNamingPolicy.IDENTITY;
    private final Map<Type, tl1<?>> d = new HashMap();
    private final List<o14> e = new ArrayList();
    private final List<o14> f = new ArrayList();
    private boolean g = false;
    private int i = 2;
    private int j = 2;
    private boolean k = false;
    private boolean l = false;
    private boolean m = true;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;

    private void a(String str, int i, int i2, List<o14> list) {
        ie0 ie0Var;
        ie0 ie0Var2;
        ie0 ie0Var3;
        if (str != null && !"".equals(str.trim())) {
            ie0Var = new ie0(Date.class, str);
            ie0Var2 = new ie0(Timestamp.class, str);
            ie0Var3 = new ie0(java.sql.Date.class, str);
        } else {
            if (i == 2 || i2 == 2) {
                return;
            }
            ie0 ie0Var4 = new ie0(Date.class, i, i2);
            ie0 ie0Var5 = new ie0(Timestamp.class, i, i2);
            ie0 ie0Var6 = new ie0(java.sql.Date.class, i, i2);
            ie0Var = ie0Var4;
            ie0Var2 = ie0Var5;
            ie0Var3 = ie0Var6;
        }
        list.add(q14.b(Date.class, ie0Var));
        list.add(q14.b(Timestamp.class, ie0Var2));
        list.add(q14.b(java.sql.Date.class, ie0Var3));
    }

    public sb1 b() {
        List<o14> arrayList = new ArrayList<>(this.e.size() + this.f.size() + 3);
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.h, this.i, this.j, arrayList);
        return new sb1(this.f26442a, this.f26444c, this.d, this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.f26443b, this.h, this.i, this.j, this.e, this.f, arrayList);
    }

    public tb1 c() {
        this.k = true;
        return this;
    }

    public tb1 d(Type type, Object obj) {
        boolean z = obj instanceof sr1;
        a.a(z || (obj instanceof yq1) || (obj instanceof tl1) || (obj instanceof n14));
        if (obj instanceof tl1) {
            this.d.put(type, (tl1) obj);
        }
        if (z || (obj instanceof yq1)) {
            this.e.add(v04.b(a.get(type), obj));
        }
        if (obj instanceof n14) {
            this.e.add(q14.a(a.get(type), (n14) obj));
        }
        return this;
    }

    public tb1 e() {
        this.l = true;
        return this;
    }
}
