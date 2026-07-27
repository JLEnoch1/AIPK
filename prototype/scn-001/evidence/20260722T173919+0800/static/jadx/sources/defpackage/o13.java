package defpackage;

import defpackage.p13;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class o13 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, Object> f24702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection<p13> f24704c;

    public static final class a implements xq1<o13> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o13 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            o13 o13Var = new o13();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("values")) {
                    List listJ0 = kl2Var.j0(mf1Var, new p13.a());
                    if (listJ0 != null) {
                        o13Var.f24704c = listJ0;
                    }
                } else if (strNextName.equals("unit")) {
                    String strF0 = kl2Var.f0();
                    if (strF0 != null) {
                        o13Var.f24703b = strF0;
                    }
                } else {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                }
            }
            o13Var.c(concurrentHashMap);
            kl2Var.endObject();
            return o13Var;
        }
    }

    public o13() {
        this("unknown", new ArrayList());
    }

    public void c(Map<String, Object> map) {
        this.f24702a = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o13.class != obj.getClass()) {
            return false;
        }
        o13 o13Var = (o13) obj;
        return tl2.a(this.f24702a, o13Var.f24702a) && this.f24703b.equals(o13Var.f24703b) && new ArrayList(this.f24704c).equals(new ArrayList(o13Var.f24704c));
    }

    public int hashCode() {
        return tl2.b(this.f24702a, this.f24703b, this.f24704c);
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("unit").d(mf1Var, this.f24703b);
        pl2Var.f("values").d(mf1Var, this.f24704c);
        Map<String, Object> map = this.f24702a;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f24702a.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public o13(String str, Collection<p13> collection) {
        this.f24703b = str;
        this.f24704c = collection;
    }
}
