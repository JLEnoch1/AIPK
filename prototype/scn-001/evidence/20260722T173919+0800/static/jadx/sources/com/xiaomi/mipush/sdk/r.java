package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.di;
import com.xiaomi.push.hf;
import com.xiaomi.push.hs;
import com.xiaomi.push.ie;

/* JADX INFO: loaded from: classes5.dex */
public class r implements di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19253a;

    public r(Context context) {
        this.f19253a = context;
    }

    @Override // com.xiaomi.push.di
    public String a() {
        return b.m189a(this.f19253a).d();
    }

    @Override // com.xiaomi.push.di
    public void a(ie ieVar, hf hfVar, hs hsVar) {
        an.a(this.f19253a).a(ieVar, hfVar, hsVar);
    }
}
