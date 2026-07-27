package io.sentry.protocol;

import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f22752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f22753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f22754c;
    private Integer d;
    private Map<String, Object> e;

    public static final class a implements xq1<g> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            g gVar = new g();
            kl2Var.beginObject();
            HashMap map = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "sdk_name":
                        gVar.f22752a = kl2Var.f0();
                        break;
                    case "version_patchlevel":
                        gVar.d = kl2Var.W();
                        break;
                    case "version_major":
                        gVar.f22753b = kl2Var.W();
                        break;
                    case "version_minor":
                        gVar.f22754c = kl2Var.W();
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
            gVar.e(map);
            return gVar;
        }
    }

    public void e(Map<String, Object> map) {
        this.e = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f22752a != null) {
            pl2Var.f(HianalyticsBaseData.SDK_NAME).h(this.f22752a);
        }
        if (this.f22753b != null) {
            pl2Var.f("version_major").j(this.f22753b);
        }
        if (this.f22754c != null) {
            pl2Var.f("version_minor").j(this.f22754c);
        }
        if (this.d != null) {
            pl2Var.f("version_patchlevel").j(this.d);
        }
        Map<String, Object> map = this.e;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.e.get(str));
            }
        }
        pl2Var.endObject();
    }
}
