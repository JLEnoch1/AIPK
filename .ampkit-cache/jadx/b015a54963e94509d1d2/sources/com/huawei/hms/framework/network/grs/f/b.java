package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, b> f12250b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f12251a;

    public b(Context context, GrsBaseInfo grsBaseInfo, boolean z) {
        a(context, z);
        f12250b.put(context.getPackageName() + grsBaseInfo.uniqueCode(), this);
    }

    public static b a(String str, GrsBaseInfo grsBaseInfo) {
        return f12250b.get(str + grsBaseInfo.uniqueCode());
    }

    public static void a(Context context, GrsBaseInfo grsBaseInfo) {
        com.huawei.hms.framework.network.grs.local.model.a aVarA;
        b bVarA = a(context.getPackageName(), grsBaseInfo);
        if (bVarA == null || (aVarA = bVarA.a()) == null) {
            return;
        }
        Logger.i("LocalManagerProxy", "appGrs is not null and clear services.");
        aVarA.a();
    }

    public com.huawei.hms.framework.network.grs.local.model.a a() {
        return this.f12251a.a();
    }

    public String a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z) {
        return this.f12251a.a(context, aVar, grsBaseInfo, str, str2, z);
    }

    public Map<String, String> a(Context context, com.huawei.hms.framework.network.grs.e.a aVar, GrsBaseInfo grsBaseInfo, String str, boolean z) {
        return this.f12251a.a(context, aVar, grsBaseInfo, str, z);
    }

    public void a(Context context, boolean z) {
        d dVar = new d(context, z);
        this.f12251a = dVar;
        if (dVar.c()) {
            return;
        }
        this.f12251a = new c(context, z);
    }

    public void a(GrsBaseInfo grsBaseInfo) {
        this.f12251a.a(grsBaseInfo);
    }

    public Set<String> b() {
        return this.f12251a.b();
    }
}
