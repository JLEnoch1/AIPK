package defpackage;

import defpackage.da4;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class aa4 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<da4> f1216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, Object> f1217c;

    public static final class a implements xq1<aa4> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public aa4 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            kl2Var.beginObject();
            String strF0 = null;
            List listJ0 = null;
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                String strNextName = kl2Var.nextName();
                strNextName.hashCode();
                if (strNextName.equals("rendering_system")) {
                    strF0 = kl2Var.f0();
                } else if (strNextName.equals("windows")) {
                    listJ0 = kl2Var.j0(mf1Var, new da4.a());
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    kl2Var.a0(mf1Var, map, strNextName);
                }
            }
            kl2Var.endObject();
            aa4 aa4Var = new aa4(strF0, listJ0);
            aa4Var.a(map);
            return aa4Var;
        }
    }

    public aa4(String str, List<da4> list) {
        this.f1215a = str;
        this.f1216b = list;
    }

    public void a(Map<String, Object> map) {
        this.f1217c = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f1215a != null) {
            pl2Var.f("rendering_system").h(this.f1215a);
        }
        if (this.f1216b != null) {
            pl2Var.f("windows").d(mf1Var, this.f1216b);
        }
        Map<String, Object> map = this.f1217c;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.f1217c.get(str));
            }
        }
        pl2Var.endObject();
    }
}
