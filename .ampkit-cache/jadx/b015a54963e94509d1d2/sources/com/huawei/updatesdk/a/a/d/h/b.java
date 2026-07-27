package com.huawei.updatesdk.a.a.d.h;

import android.content.Context;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.huawei.updatesdk.a.b.c.c.b {
    private String abis_;
    private String deviceFeatures_;
    private int dpi_;
    private String preferLan_;

    /* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.b$b, reason: collision with other inner class name */
    public static class C0483b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f12770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<String> f12772c;
        private String[] d;
        private boolean e;

        public C0483b(Context context) {
            this.f12770a = context;
        }

        private String b() {
            ArrayList arrayList = new ArrayList(c.d(this.f12770a));
            Set<String> set = this.f12772c;
            if (set != null) {
                for (String str : set) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            return this.e ? com.huawei.updatesdk.a.a.d.e.a(c.a(arrayList, this.d), Constants.ACCEPT_TIME_SEPARATOR_SP) : com.huawei.updatesdk.a.a.d.e.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP);
        }

        public C0483b a(boolean z) {
            this.f12771b = z;
            return this;
        }

        public b a() {
            b bVar = new b();
            bVar.abis_ = com.huawei.updatesdk.a.a.d.e.a(c.f(), Constants.ACCEPT_TIME_SEPARATOR_SP);
            bVar.dpi_ = Integer.parseInt(c.f(this.f12770a));
            bVar.preferLan_ = b();
            if (this.f12771b) {
                bVar.deviceFeatures_ = c.a(this.f12770a);
            }
            return bVar;
        }
    }

    private b() {
    }
}
