package defpackage;

import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class bh3 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f2113c;

    public static final class a implements xq1<bh3> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public bh3 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            String strNextString = null;
            String strNextString2 = null;
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("name")) {
                    strNextString = kl2Var.nextString();
                } else if (strNextName.equals("version")) {
                    strNextString2 = kl2Var.nextString();
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            kl2Var.endObject();
            if (strNextString == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
                mf1Var.b(SentryLevel.ERROR, "Missing required field \"name\"", illegalStateException);
                throw illegalStateException;
            }
            if (strNextString2 != null) {
                bh3 bh3Var = new bh3(strNextString, strNextString2);
                bh3Var.a(map);
                return bh3Var;
            }
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
            mf1Var.b(SentryLevel.ERROR, "Missing required field \"version\"", illegalStateException2);
            throw illegalStateException2;
        }
    }

    public bh3(String str, String str2) {
        this.f2111a = (String) tl2.c(str, "name is required.");
        this.f2112b = (String) tl2.c(str2, "version is required.");
    }

    public void a(Map<String, Object> map) {
        this.f2113c = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bh3.class != obj.getClass()) {
            return false;
        }
        bh3 bh3Var = (bh3) obj;
        return Objects.equals(this.f2111a, bh3Var.f2111a) && Objects.equals(this.f2112b, bh3Var.f2112b);
    }

    public int hashCode() {
        return Objects.hash(this.f2111a, this.f2112b);
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("name").h(this.f2111a);
        pl2Var.f("version").h(this.f2112b);
        Map<String, Object> map = this.f2113c;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.f2113c.get(str));
            }
        }
        pl2Var.endObject();
    }
}
