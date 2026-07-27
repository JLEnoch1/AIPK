package io.sentry;

import androidx.core.app.NotificationCompat;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class w1 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final mg3 f22802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f22803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22804c;
    private String d;
    private Map<String, Object> e;

    public static final class a implements xq1<w1> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public w1 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            mg3 mg3VarA = null;
            String strF0 = null;
            String strF02 = null;
            String strF03 = null;
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "comments":
                        strF03 = kl2Var.f0();
                        break;
                    case "name":
                        strF0 = kl2Var.f0();
                        break;
                    case "email":
                        strF02 = kl2Var.f0();
                        break;
                    case "event_id":
                        mg3VarA = new mg3.a().a(kl2Var, mf1Var);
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
            if (mg3VarA != null) {
                w1 w1Var = new w1(mg3VarA, strF0, strF02, strF03);
                w1Var.a(map);
                return w1Var;
            }
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"event_id\"");
            mf1Var.b(SentryLevel.ERROR, "Missing required field \"event_id\"", illegalStateException);
            throw illegalStateException;
        }
    }

    public w1(mg3 mg3Var, String str, String str2, String str3) {
        this.f22802a = mg3Var;
        this.f22803b = str;
        this.f22804c = str2;
        this.d = str3;
    }

    public void a(Map<String, Object> map) {
        this.e = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("event_id");
        this.f22802a.serialize(pl2Var, mf1Var);
        if (this.f22803b != null) {
            pl2Var.f("name").h(this.f22803b);
        }
        if (this.f22804c != null) {
            pl2Var.f(NotificationCompat.CATEGORY_EMAIL).h(this.f22804c);
        }
        if (this.d != null) {
            pl2Var.f("comments").h(this.d);
        }
        Map<String, Object> map = this.e;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.e.get(str));
            }
        }
        pl2Var.endObject();
    }

    public String toString() {
        return "UserFeedback{eventId=" + this.f22802a + ", name='" + this.f22803b + "', email='" + this.f22804c + "', comments='" + this.d + "'}";
    }
}
