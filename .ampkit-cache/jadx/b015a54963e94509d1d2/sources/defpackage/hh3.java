package defpackage;

import com.baidu.location.LocationConst;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.fh3;
import io.sentry.h1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class hh3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f21866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f21867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f21868c;
    private String d;
    private Boolean e;
    private Boolean f;
    private Boolean g;
    private Boolean h;
    private fh3 i;
    private Map<String, h1> j;
    private Map<String, Object> k;

    public static final class a implements xq1<hh3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public hh3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            hh3 hh3Var = new hh3();
            kl2Var.beginObject();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "daemon":
                        hh3Var.g = kl2Var.y();
                        break;
                    case "priority":
                        hh3Var.f21867b = kl2Var.W();
                        break;
                    case "held_locks":
                        Map mapW0 = kl2Var.w0(mf1Var, new h1.a());
                        if (mapW0 == null) {
                            break;
                        } else {
                            hh3Var.j = new HashMap(mapW0);
                            break;
                        }
                        break;
                    case "id":
                        hh3Var.f21866a = kl2Var.Y();
                        break;
                    case "main":
                        hh3Var.h = kl2Var.y();
                        break;
                    case "name":
                        hh3Var.f21868c = kl2Var.f0();
                        break;
                    case "state":
                        hh3Var.d = kl2Var.f0();
                        break;
                    case "crashed":
                        hh3Var.e = kl2Var.y();
                        break;
                    case "current":
                        hh3Var.f = kl2Var.y();
                        break;
                    case "stacktrace":
                        hh3Var.i = (fh3) kl2Var.X(mf1Var, new fh3.a());
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            hh3Var.A(concurrentHashMap);
            kl2Var.endObject();
            return hh3Var;
        }
    }

    public void A(Map<String, Object> map) {
        this.k = map;
    }

    public Map<String, h1> k() {
        return this.j;
    }

    public Long l() {
        return this.f21866a;
    }

    public String m() {
        return this.f21868c;
    }

    public fh3 n() {
        return this.i;
    }

    public Boolean o() {
        return this.f;
    }

    public Boolean p() {
        return this.h;
    }

    public void q(Boolean bool) {
        this.e = bool;
    }

    public void r(Boolean bool) {
        this.f = bool;
    }

    public void s(Boolean bool) {
        this.g = bool;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f21866a != null) {
            pl2Var.f("id").j(this.f21866a);
        }
        if (this.f21867b != null) {
            pl2Var.f(RemoteMessageConst.Notification.PRIORITY).j(this.f21867b);
        }
        if (this.f21868c != null) {
            pl2Var.f("name").h(this.f21868c);
        }
        if (this.d != null) {
            pl2Var.f(LocationConst.HDYawConst.KEY_HD_YAW_STATE).h(this.d);
        }
        if (this.e != null) {
            pl2Var.f("crashed").k(this.e);
        }
        if (this.f != null) {
            pl2Var.f("current").k(this.f);
        }
        if (this.g != null) {
            pl2Var.f("daemon").k(this.g);
        }
        if (this.h != null) {
            pl2Var.f("main").k(this.h);
        }
        if (this.i != null) {
            pl2Var.f("stacktrace").d(mf1Var, this.i);
        }
        if (this.j != null) {
            pl2Var.f("held_locks").d(mf1Var, this.j);
        }
        Map<String, Object> map = this.k;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.k.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void t(Map<String, h1> map) {
        this.j = map;
    }

    public void u(Long l) {
        this.f21866a = l;
    }

    public void v(Boolean bool) {
        this.h = bool;
    }

    public void w(String str) {
        this.f21868c = str;
    }

    public void x(Integer num) {
        this.f21867b = num;
    }

    public void y(fh3 fh3Var) {
        this.i = fh3Var;
    }

    public void z(String str) {
        this.d = str;
    }
}
