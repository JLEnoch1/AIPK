package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, c> f12239a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f12240b = new Object();

    public static c a(GrsBaseInfo grsBaseInfo, Context context) {
        synchronized (f12240b) {
            int iUniqueCode = grsBaseInfo.uniqueCode();
            c cVar = f12239a.get(context.getPackageName() + iUniqueCode);
            if (cVar == null) {
                c cVar2 = new c(context, grsBaseInfo);
                f12239a.put(context.getPackageName() + iUniqueCode, cVar2);
                return cVar2;
            }
            if (cVar.a((Object) new c(grsBaseInfo))) {
                return cVar;
            }
            c cVar3 = new c(context, grsBaseInfo);
            f12239a.put(context.getPackageName() + iUniqueCode, cVar3);
            return cVar3;
        }
    }
}
