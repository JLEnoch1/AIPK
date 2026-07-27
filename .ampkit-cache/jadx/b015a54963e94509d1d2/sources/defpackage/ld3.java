package defpackage;

import defpackage.bh3;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes5.dex */
public final class ld3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<bh3> f23885c;
    private Set<String> d;
    private Map<String, Object> e;

    public static final class a implements xq1<ld3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ld3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            kl2Var.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "name":
                        strNextString = kl2Var.nextString();
                        break;
                    case "version":
                        strNextString2 = kl2Var.nextString();
                        break;
                    case "packages":
                        List listJ0 = kl2Var.j0(mf1Var, new bh3.a());
                        if (listJ0 == null) {
                            break;
                        } else {
                            arrayList.addAll(listJ0);
                            break;
                        }
                        break;
                    case "integrations":
                        List list = (List) kl2Var.x0();
                        if (list == null) {
                            break;
                        } else {
                            arrayList2.addAll(list);
                            break;
                        }
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        kl2Var.a0(mf1Var, map, strNextName);
                        break;
                }
            }
            kl2Var.endObject();
            if (strNextString == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                mf1Var.b(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strNextString2 == null) {
                IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
                mf1Var.b(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
                throw illegalStateException2;
            }
            ld3 ld3Var = new ld3(strNextString, strNextString2);
            ld3Var.f23885c = new CopyOnWriteArraySet(arrayList);
            ld3Var.d = new CopyOnWriteArraySet(arrayList2);
            ld3Var.j(map);
            return ld3Var;
        }
    }

    public ld3(String str, String str2) {
        this.f23883a = (String) tl2.c(str, "name is required.");
        this.f23884b = (String) tl2.c(str2, "version is required.");
    }

    public static ld3 l(ld3 ld3Var, String str, String str2) {
        tl2.c(str, "name is required.");
        tl2.c(str2, "version is required.");
        if (ld3Var == null) {
            return new ld3(str, str2);
        }
        ld3Var.i(str);
        ld3Var.k(str2);
        return ld3Var;
    }

    public void c(String str) {
        sg3.c().a(str);
    }

    public void d(String str, String str2) {
        sg3.c().b(str, str2);
    }

    public Set<String> e() {
        Set<String> set = this.d;
        return set != null ? set : sg3.c().d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ld3.class != obj.getClass()) {
            return false;
        }
        ld3 ld3Var = (ld3) obj;
        return this.f23883a.equals(ld3Var.f23883a) && this.f23884b.equals(ld3Var.f23884b);
    }

    public String f() {
        return this.f23883a;
    }

    public Set<bh3> g() {
        Set<bh3> set = this.f23885c;
        return set != null ? set : sg3.c().e();
    }

    public String h() {
        return this.f23884b;
    }

    public int hashCode() {
        return tl2.b(this.f23883a, this.f23884b);
    }

    public void i(String str) {
        this.f23883a = (String) tl2.c(str, "name is required.");
    }

    public void j(Map<String, Object> map) {
        this.e = map;
    }

    public void k(String str) {
        this.f23884b = (String) tl2.c(str, "version is required.");
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("name").h(this.f23883a);
        pl2Var.f("version").h(this.f23884b);
        Set<bh3> setG = g();
        Set<String> setE = e();
        if (!setG.isEmpty()) {
            pl2Var.f("packages").d(mf1Var, setG);
        }
        if (!setE.isEmpty()) {
            pl2Var.f("integrations").d(mf1Var, setE);
        }
        Map<String, Object> map = this.e;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.e.get(str));
            }
        }
        pl2Var.endObject();
    }
}
