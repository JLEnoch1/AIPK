package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
abstract class d0 implements y13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Properties f19985b;

    protected d0(String str, Properties properties) {
        this.f19984a = (String) tl2.c(str, "prefix is required");
        this.f19985b = (Properties) tl2.c(properties, "properties are required");
    }

    @Override // defpackage.y13
    public Map<String, String> a(String str) {
        String str2 = this.f19984a + str + ".";
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f19985b.entrySet()) {
            if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                String str3 = (String) entry.getKey();
                if (str3.startsWith(str2)) {
                    map.put(str3.substring(str2.length()), kq3.f((String) entry.getValue(), "\""));
                }
            }
        }
        return map;
    }

    @Override // defpackage.y13
    public /* synthetic */ Long b(String str) {
        return x13.d(this, str);
    }

    @Override // defpackage.y13
    public /* synthetic */ Double c(String str) {
        return x13.b(this, str);
    }

    @Override // defpackage.y13
    public /* synthetic */ String d(String str, String str2) {
        return x13.e(this, str, str2);
    }

    @Override // defpackage.y13
    public /* synthetic */ List e(String str) {
        return x13.c(this, str);
    }

    @Override // defpackage.y13
    public /* synthetic */ Boolean f(String str) {
        return x13.a(this, str);
    }

    @Override // defpackage.y13
    public String getProperty(String str) {
        return kq3.f(this.f19985b.getProperty(this.f19984a + str), "\"");
    }

    protected d0(Properties properties) {
        this("", properties);
    }
}
