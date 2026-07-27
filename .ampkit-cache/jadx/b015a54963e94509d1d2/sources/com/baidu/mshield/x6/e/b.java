package com.baidu.mshield.x6.e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.x6.EngineImpl;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f5667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.baidu.mshield.x6.b.b f5668b;

    public b(Context context) {
        this.f5667a = context;
        this.f5668b = new com.baidu.mshield.x6.b.b(this.f5667a);
    }

    public void a() {
        try {
            String strR = this.f5668b.r();
            String propertyByType = EngineImpl.getInstance(this.f5667a).getPropertyByType("arid");
            TextUtils.isEmpty("");
            if (TextUtils.isEmpty(propertyByType)) {
                propertyByType = "";
            }
            if (TextUtils.isEmpty(strR)) {
                String strA = com.baidu.mshield.b.f.e.a("" + propertyByType);
                if (!TextUtils.isEmpty(strA)) {
                    this.f5668b.c(strA);
                }
            } else {
                String strA2 = com.baidu.mshield.b.f.e.a("" + propertyByType);
                if (!TextUtils.equals(strR, strA2)) {
                    this.f5668b.c(strA2);
                    h.a(this.f5667a).a(3, true);
                }
            }
            this.f5668b.c(true);
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }
}
