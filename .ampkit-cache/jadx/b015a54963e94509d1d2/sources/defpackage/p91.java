package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class p91 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25170c;
    private Map<String, Object> d;

    public static final class a implements xq1<p91> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p91 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            p91 p91Var = new p91();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "region":
                        p91Var.f25170c = kl2Var.f0();
                        break;
                    case "city":
                        p91Var.f25168a = kl2Var.f0();
                        break;
                    case "country_code":
                        p91Var.f25169b = kl2Var.f0();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            p91Var.e(concurrentHashMap);
            kl2Var.endObject();
            return p91Var;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static p91 d(Map<String, Object> map) {
        p91 p91Var = new p91();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            key.hashCode();
            byte b2 = -1;
            switch (key.hashCode()) {
                case -934795532:
                    if (key.equals("region")) {
                        b2 = 0;
                    }
                    break;
                case 3053931:
                    if (key.equals("city")) {
                        b2 = 1;
                    }
                    break;
                case 1481071862:
                    if (key.equals("country_code")) {
                        b2 = 2;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                    p91Var.f25170c = value instanceof String ? (String) value : null;
                    break;
                case 1:
                    p91Var.f25168a = value instanceof String ? (String) value : null;
                    break;
                case 2:
                    p91Var.f25169b = value instanceof String ? (String) value : null;
                    break;
            }
        }
        return p91Var;
    }

    public void e(Map<String, Object> map) {
        this.d = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.f25168a != null) {
            pl2Var.f("city").h(this.f25168a);
        }
        if (this.f25169b != null) {
            pl2Var.f("country_code").h(this.f25169b);
        }
        if (this.f25170c != null) {
            pl2Var.f("region").h(this.f25170c);
        }
        Map<String, Object> map = this.d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.d.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }
}
