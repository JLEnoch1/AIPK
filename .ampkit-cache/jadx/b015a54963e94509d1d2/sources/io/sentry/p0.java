package io.sentry;

import defpackage.b90;
import defpackage.kl2;
import defpackage.ld3;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.t1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class p0 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mg3 f22725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ld3 f22726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t1 f22727c;
    private Date d;
    private Map<String, Object> e;

    public static final class a implements xq1<p0> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p0 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            mg3 mg3Var = null;
            ld3 ld3Var = null;
            t1 t1Var = null;
            Date dateE0 = null;
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "sdk":
                        ld3Var = (ld3) kl2Var.X(mf1Var, new ld3.a());
                        break;
                    case "trace":
                        t1Var = (t1) kl2Var.X(mf1Var, new t1.b());
                        break;
                    case "event_id":
                        mg3Var = (mg3) kl2Var.X(mf1Var, new mg3.a());
                        break;
                    case "sent_at":
                        dateE0 = kl2Var.E0(mf1Var);
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        kl2Var.a0(mf1Var, map, strNextName);
                        break;
                }
            }
            p0 p0Var = new p0(mg3Var, ld3Var, t1Var);
            p0Var.d(dateE0);
            p0Var.e(map);
            kl2Var.endObject();
            return p0Var;
        }
    }

    public p0(mg3 mg3Var, ld3 ld3Var) {
        this(mg3Var, ld3Var, null);
    }

    public mg3 a() {
        return this.f22725a;
    }

    public ld3 b() {
        return this.f22726b;
    }

    public t1 c() {
        return this.f22727c;
    }

    public void d(Date date) {
        this.d = date;
    }

    public void e(Map<String, Object> map) {
        this.e = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22725a != null) {
            pl2Var.f("event_id").d(mf1Var, this.f22725a);
        }
        if (this.f22726b != null) {
            pl2Var.f("sdk").d(mf1Var, this.f22726b);
        }
        if (this.f22727c != null) {
            pl2Var.f(AgooConstants.MESSAGE_TRACE).d(mf1Var, this.f22727c);
        }
        if (this.d != null) {
            pl2Var.f("sent_at").d(mf1Var, b90.g(this.d));
        }
        Map<String, Object> map = this.e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.e.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public p0(mg3 mg3Var, ld3 ld3Var, t1 t1Var) {
        this.f22725a = mg3Var;
        this.f22726b = ld3Var;
        this.f22727c = t1Var;
    }

    public p0(mg3 mg3Var) {
        this(mg3Var, null);
    }

    public p0() {
        this(new mg3());
    }
}
