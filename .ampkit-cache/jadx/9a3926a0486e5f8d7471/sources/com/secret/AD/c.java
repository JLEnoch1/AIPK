package com.secret.AD;

import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.Server.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean[] f6031a;

    public static ArrayList a(int i6) {
        ArrayList arrayList = new ArrayList();
        if (!b(i6)) {
            return arrayList;
        }
        for (g.a aVar : MainApplication.f6868r.k().ads) {
            if (aVar.type == i6) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static boolean b(int i6) {
        MainApplication mainApplication = MainApplication.f6868r;
        if (mainApplication == null || mainApplication.k() == null || MainApplication.f6868r.k().ads == null) {
            return false;
        }
        if (f6031a == null) {
            f6031a = new boolean[10];
            for (g.a aVar : MainApplication.f6868r.k().ads) {
                f6031a[aVar.type] = true;
            }
        }
        return f6031a[i6];
    }
}
