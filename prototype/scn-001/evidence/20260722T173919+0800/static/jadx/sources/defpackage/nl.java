package defpackage;

import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class nl extends bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, Object> f24589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f24590b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f24591c;

    public class a implements on2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f24593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f24594c;
        Object d;

        public a() {
        }

        @Override // defpackage.on2
        public void error(String str, String str2, Object obj) {
            this.f24593b = str;
            this.f24594c = str2;
            this.d = obj;
        }

        @Override // defpackage.on2
        public void success(Object obj) {
            this.f24592a = obj;
        }
    }

    public nl(Map<String, Object> map, boolean z) {
        this.f24589a = map;
        this.f24591c = z;
    }

    @Override // defpackage.nn2
    public <T> T a(String str) {
        return (T) this.f24589a.get(str);
    }

    @Override // defpackage.nn2
    public boolean c(String str) {
        return this.f24589a.containsKey(str);
    }

    @Override // defpackage.el, defpackage.nn2
    public boolean f() {
        return this.f24591c;
    }

    @Override // defpackage.nn2
    public String getMethod() {
        return (String) this.f24589a.get("method");
    }

    @Override // defpackage.bl
    public on2 k() {
        return this.f24590b;
    }

    public Map<String, Object> l() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("code", this.f24590b.f24593b);
        map2.put("message", this.f24590b.f24594c);
        map2.put("data", this.f24590b.d);
        map.put("error", map2);
        return map;
    }

    public Map<String, Object> m() {
        HashMap map = new HashMap();
        map.put("result", this.f24590b.f24592a);
        return map;
    }

    public void n(MethodChannel.Result result) {
        a aVar = this.f24590b;
        result.error(aVar.f24593b, aVar.f24594c, aVar.d);
    }

    public void o(List<Map<String, Object>> list) {
        if (f()) {
            return;
        }
        list.add(l());
    }

    public void p(List<Map<String, Object>> list) {
        if (f()) {
            return;
        }
        list.add(m());
    }
}
