package com.huawei.updatesdk.b.a.b;

import android.content.pm.PackageInfo;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.huawei.updatesdk.a.a.d.g;
import com.huawei.updatesdk.b.a.b.a;
import com.huawei.updatesdk.b.a.b.c;
import java.io.File;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f12800b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f12801a = new HashMap();

    private b() {
    }

    public static synchronized b a() {
        if (f12800b == null) {
            f12800b = new b();
        }
        return f12800b;
    }

    private static void a(a aVar) {
        a().f12801a.put(aVar.c(), aVar);
    }

    private static ArrayList<String> b(PackageInfo packageInfo) {
        ArraySet<String> arraySet;
        a aVar = new a();
        aVar.a(packageInfo.packageName);
        File file = new File(packageInfo.applicationInfo.sourceDir);
        if (!file.exists()) {
            return null;
        }
        aVar.a(file.lastModified());
        c.a aVarA = c.a(file);
        ArrayMap<String, ArraySet<PublicKey>> arrayMap = aVarA.f12802a;
        if (arrayMap == null || arrayMap.isEmpty() || (arraySet = aVarA.f12803b) == null || arraySet.isEmpty()) {
            a(aVar);
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        for (Map.Entry<String, ArraySet<PublicKey>> entry : aVarA.f12802a.entrySet()) {
            if (aVarA.f12803b.contains(entry.getKey())) {
                Iterator it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(g.a(((PublicKey) it.next()).getEncoded()));
                }
            }
        }
        a.C0484a c0484a = new a.C0484a();
        c0484a.a(arrayList);
        aVar.a(c0484a);
        a(aVar);
        return arrayList;
    }

    public List<String> a(PackageInfo packageInfo) {
        String str;
        if (packageInfo == null || (str = packageInfo.applicationInfo.sourceDir) == null) {
            return null;
        }
        long jLastModified = new File(str).lastModified();
        a aVar = a().f12801a.get(packageInfo.packageName);
        if (aVar == null || aVar.b() != jLastModified) {
            return b(packageInfo);
        }
        if (aVar.a() == null) {
            return null;
        }
        return aVar.a().a();
    }
}
