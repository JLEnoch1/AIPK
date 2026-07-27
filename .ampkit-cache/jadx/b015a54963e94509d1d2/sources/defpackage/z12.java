package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class z12 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient Thread f28593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28595c;
    private String d;
    private Boolean e;
    private Map<String, Object> f;
    private Map<String, Object> g;
    private Boolean h;
    private Map<String, Object> i;

    public static final class a implements xq1<z12> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public z12 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            z12 z12Var = new z12();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "description":
                        z12Var.f28595c = kl2Var.f0();
                        break;
                    case "data":
                        z12Var.g = ny.c((Map) kl2Var.x0());
                        break;
                    case "meta":
                        z12Var.f = ny.c((Map) kl2Var.x0());
                        break;
                    case "type":
                        z12Var.f28594b = kl2Var.f0();
                        break;
                    case "handled":
                        z12Var.e = kl2Var.y();
                        break;
                    case "synthetic":
                        z12Var.h = kl2Var.y();
                        break;
                    case "help_link":
                        z12Var.d = kl2Var.f0();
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
            z12Var.k(map);
            return z12Var;
        }
    }

    public z12() {
        this(null);
    }

    public String getType() {
        return this.f28594b;
    }

    public Boolean h() {
        return this.e;
    }

    public void i(Boolean bool) {
        this.e = bool;
    }

    public void j(String str) {
        this.f28594b = str;
    }

    public void k(Map<String, Object> map) {
        this.i = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f28594b != null) {
            pl2Var.f("type").h(this.f28594b);
        }
        if (this.f28595c != null) {
            pl2Var.f("description").h(this.f28595c);
        }
        if (this.d != null) {
            pl2Var.f("help_link").h(this.d);
        }
        if (this.e != null) {
            pl2Var.f("handled").k(this.e);
        }
        if (this.f != null) {
            pl2Var.f("meta").d(mf1Var, this.f);
        }
        if (this.g != null) {
            pl2Var.f("data").d(mf1Var, this.g);
        }
        if (this.h != null) {
            pl2Var.f("synthetic").k(this.h);
        }
        Map<String, Object> map = this.i;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.i.get(str));
            }
        }
        pl2Var.endObject();
    }

    public z12(Thread thread) {
        this.f28593a = thread;
    }
}
