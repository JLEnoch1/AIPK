package com.xiaomi.mipush.sdk;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.bg;
import com.xiaomi.push.service.bc;

/* JADX INFO: loaded from: classes5.dex */
class aq extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ an f19226a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aq(an anVar, Handler handler) {
        super(handler);
        this.f19226a = anVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        an anVar = this.f19226a;
        anVar.f214a = Integer.valueOf(bc.a(anVar.f210a).a());
        if (this.f19226a.f214a.intValue() != 0) {
            this.f19226a.f210a.getContentResolver().unregisterContentObserver(this);
            if (bg.b(this.f19226a.f210a)) {
                this.f19226a.m186c();
            }
        }
    }
}
