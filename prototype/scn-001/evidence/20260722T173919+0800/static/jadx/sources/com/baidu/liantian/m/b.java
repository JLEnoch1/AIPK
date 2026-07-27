package com.baidu.liantian.m;

import android.content.Context;
import android.util.Log;
import com.baidu.liantian.j.c;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.baidu.liantian.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f4005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f4006b;

    @Override // com.baidu.liantian.j.b
    public final void a(Context context, c cVar) {
        this.f4005a = context;
        a aVar = new a();
        this.f4006b = aVar;
        aVar.f4004c = null;
        aVar.d = null;
        aVar.e = null;
        try {
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            aVar.f4003b = cls;
            aVar.f4002a = cls.newInstance();
        } catch (Exception e) {
            Log.d("IdentifierManager", "reflect exception!", e);
        }
        try {
            aVar.f4004c = aVar.f4003b.getMethod("getOAID", Context.class);
        } catch (Exception e2) {
            Log.d("IdentifierManager", "reflect exception!", e2);
        }
        try {
            aVar.d = aVar.f4003b.getMethod("getVAID", Context.class);
        } catch (Exception e3) {
            Log.d("IdentifierManager", "reflect exception!", e3);
        }
        try {
            aVar.e = aVar.f4003b.getMethod("getAAID", Context.class);
        } catch (Exception e4) {
            Log.d("IdentifierManager", "reflect exception!", e4);
        }
    }

    @Override // com.baidu.liantian.j.b
    public final String b() {
        a aVar = this.f4006b;
        return aVar.a(this.f4005a, aVar.f4004c);
    }
}
