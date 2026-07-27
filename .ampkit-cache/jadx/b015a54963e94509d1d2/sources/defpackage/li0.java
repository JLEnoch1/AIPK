package defpackage;

import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class li0 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Long f23924c;
    private Map<String, Object> d;

    public static final class a implements xq1<li0> {
        private Exception c(String str, mf1 mf1Var) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            mf1Var.b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public li0 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            String strF0 = null;
            String strF02 = null;
            Long lY = null;
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "quantity":
                        lY = kl2Var.Y();
                        break;
                    case "reason":
                        strF0 = kl2Var.f0();
                        break;
                    case "category":
                        strF02 = kl2Var.f0();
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
            if (strF0 == null) {
                throw c(MediationConstant.KEY_REASON, mf1Var);
            }
            if (strF02 == null) {
                throw c("category", mf1Var);
            }
            if (lY == null) {
                throw c("quantity", mf1Var);
            }
            li0 li0Var = new li0(strF0, strF02, lY);
            li0Var.d(map);
            return li0Var;
        }
    }

    public li0(String str, String str2, Long l) {
        this.f23922a = str;
        this.f23923b = str2;
        this.f23924c = l;
    }

    public String a() {
        return this.f23923b;
    }

    public Long b() {
        return this.f23924c;
    }

    public String c() {
        return this.f23922a;
    }

    public void d(Map<String, Object> map) {
        this.d = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f(MediationConstant.KEY_REASON).h(this.f23922a);
        pl2Var.f("category").h(this.f23923b);
        pl2Var.f("quantity").j(this.f23924c);
        Map<String, Object> map = this.d;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.d.get(str));
            }
        }
        pl2Var.endObject();
    }

    public String toString() {
        return "DiscardedEvent{reason='" + this.f23922a + "', category='" + this.f23923b + "', quantity=" + this.f23924c + '}';
    }
}
