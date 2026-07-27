package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.ai;
import com.xiaomi.push.hf;
import com.xiaomi.push.hs;
import com.xiaomi.push.ie;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
final class p extends ai.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19251a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ie f238a;

    p(ie ieVar, Context context) {
        this.f238a = ieVar;
        this.f19251a = context;
    }

    @Override // com.xiaomi.push.ai.a
    /* JADX INFO: renamed from: a */
    public String mo263a() {
        return AgooConstants.REPORT_ENCRYPT_FAIL;
    }

    @Override // java.lang.Runnable
    public void run() {
        ie ieVar = this.f238a;
        if (ieVar != null) {
            ieVar.a(com.xiaomi.push.service.at.a());
            an.a(this.f19251a.getApplicationContext()).a(this.f238a, hf.Notification, true, (hs) null, true);
        }
    }
}
