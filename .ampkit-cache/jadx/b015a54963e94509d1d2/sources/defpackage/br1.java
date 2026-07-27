package defpackage;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class br1 extends zq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedTreeMap<String, zq1> f2227a = new LinkedTreeMap<>();

    public Set<Map.Entry<String, zq1>> entrySet() {
        return this.f2227a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof br1) && ((br1) obj).f2227a.equals(this.f2227a));
    }

    public int hashCode() {
        return this.f2227a.hashCode();
    }

    public void o(String str, zq1 zq1Var) {
        LinkedTreeMap<String, zq1> linkedTreeMap = this.f2227a;
        if (zq1Var == null) {
            zq1Var = ar1.f1900a;
        }
        linkedTreeMap.put(str, zq1Var);
    }

    public void p(String str, Number number) {
        o(str, number == null ? ar1.f1900a : new lr1(number));
    }

    public void s(String str, String str2) {
        o(str, str2 == null ? ar1.f1900a : new lr1(str2));
    }

    public zq1 t(String str) {
        return this.f2227a.get(str);
    }

    public boolean u(String str) {
        return this.f2227a.containsKey(str);
    }
}
