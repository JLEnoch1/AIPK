package defpackage;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.umeng.analytics.pro.bt;
import defpackage.fh3;
import defpackage.z12;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class qf3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25544c;
    private Long d;
    private fh3 e;
    private z12 f;
    private Map<String, Object> g;

    public static final class a implements xq1<qf3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public qf3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            qf3 qf3Var = new qf3();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "thread_id":
                        qf3Var.d = kl2Var.Y();
                        break;
                    case "module":
                        qf3Var.f25544c = kl2Var.f0();
                        break;
                    case "type":
                        qf3Var.f25542a = kl2Var.f0();
                        break;
                    case "value":
                        qf3Var.f25543b = kl2Var.f0();
                        break;
                    case "mechanism":
                        qf3Var.f = (z12) kl2Var.X(mf1Var, new z12.a());
                        break;
                    case "stacktrace":
                        qf3Var.e = (fh3) kl2Var.X(mf1Var, new fh3.a());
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
            qf3Var.p(map);
            return qf3Var;
        }
    }

    public z12 g() {
        return this.f;
    }

    public String getType() {
        return this.f25542a;
    }

    public String h() {
        return this.f25544c;
    }

    public fh3 i() {
        return this.e;
    }

    public Long j() {
        return this.d;
    }

    public void k(z12 z12Var) {
        this.f = z12Var;
    }

    public void l(String str) {
        this.f25544c = str;
    }

    public void m(fh3 fh3Var) {
        this.e = fh3Var;
    }

    public void n(Long l) {
        this.d = l;
    }

    public void o(String str) {
        this.f25542a = str;
    }

    public void p(Map<String, Object> map) {
        this.g = map;
    }

    public void q(String str) {
        this.f25543b = str;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f25542a != null) {
            pl2Var.f("type").h(this.f25542a);
        }
        if (this.f25543b != null) {
            pl2Var.f("value").h(this.f25543b);
        }
        if (this.f25544c != null) {
            pl2Var.f(bt.e).h(this.f25544c);
        }
        if (this.d != null) {
            pl2Var.f(CrashHianalyticsData.THREAD_ID).j(this.d);
        }
        if (this.e != null) {
            pl2Var.f("stacktrace").d(mf1Var, this.e);
        }
        if (this.f != null) {
            pl2Var.f("mechanism").d(mf1Var, this.f);
        }
        Map<String, Object> map = this.g;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.g.get(str));
            }
        }
        pl2Var.endObject();
    }
}
