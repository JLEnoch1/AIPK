package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
final class l10 implements y13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<y13> f23782a;

    public l10(List<y13> list) {
        this.f23782a = list;
    }

    @Override // defpackage.y13
    public Map<String, String> a(String str) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator<y13> it = this.f23782a.iterator();
        while (it.hasNext()) {
            concurrentHashMap.putAll(it.next().a(str));
        }
        return concurrentHashMap;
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
        Iterator<y13> it = this.f23782a.iterator();
        while (it.hasNext()) {
            String property = it.next().getProperty(str);
            if (property != null) {
                return property;
            }
        }
        return null;
    }
}
