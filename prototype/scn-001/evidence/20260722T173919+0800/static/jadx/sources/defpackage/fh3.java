package defpackage;

import defpackage.eh3;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class fh3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<eh3> f20801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f20802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f20803c;
    private Map<String, Object> d;

    public static final class a implements xq1<fh3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public fh3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            fh3 fh3Var = new fh3();
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "frames":
                        fh3Var.f20801a = kl2Var.j0(mf1Var, new eh3.a());
                        break;
                    case "registers":
                        fh3Var.f20802b = ny.c((Map) kl2Var.x0());
                        break;
                    case "snapshot":
                        fh3Var.f20803c = kl2Var.y();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            fh3Var.f(concurrentHashMap);
            kl2Var.endObject();
            return fh3Var;
        }
    }

    public fh3() {
    }

    public fh3(List<eh3> list) {
        this.f20801a = list;
    }

    public List<eh3> d() {
        return this.f20801a;
    }

    public void e(Boolean bool) {
        this.f20803c = bool;
    }

    public void f(Map<String, Object> map) {
        this.d = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f20801a != null) {
            pl2Var.f("frames").d(mf1Var, this.f20801a);
        }
        if (this.f20802b != null) {
            pl2Var.f("registers").d(mf1Var, this.f20802b);
        }
        if (this.f20803c != null) {
            pl2Var.f("snapshot").k(this.f20803c);
        }
        Map<String, Object> map = this.d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.d.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
