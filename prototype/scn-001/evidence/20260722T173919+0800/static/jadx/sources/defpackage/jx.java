package defpackage;

import defpackage.li0;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class jx implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f23184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<li0> f23185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f23186c;

    public static final class a implements xq1<jx> {
        private Exception c(String str, mf1 mf1Var) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            mf1Var.b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public jx a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            ArrayList arrayList = new ArrayList();
            kl2Var.beginObject();
            Date dateE0 = null;
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("discarded_events")) {
                    arrayList.addAll(kl2Var.j0(mf1Var, new li0.a()));
                } else if (strNextName.equals("timestamp")) {
                    dateE0 = kl2Var.E0(mf1Var);
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            kl2Var.endObject();
            if (dateE0 == null) {
                throw c("timestamp", mf1Var);
            }
            if (arrayList.isEmpty()) {
                throw c("discarded_events", mf1Var);
            }
            jx jxVar = new jx(dateE0, arrayList);
            jxVar.b(map);
            return jxVar;
        }
    }

    public jx(Date date, List<li0> list) {
        this.f23184a = date;
        this.f23185b = list;
    }

    public List<li0> a() {
        return this.f23185b;
    }

    public void b(Map<String, Object> map) {
        this.f23186c = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("timestamp").h(b90.g(this.f23184a));
        pl2Var.f("discarded_events").d(mf1Var, this.f23185b);
        Map<String, Object> map = this.f23186c;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.f23186c.get(str));
            }
        }
        pl2Var.endObject();
    }
}
