package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f19244a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ e f236a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f237a;

    j(String str, Context context, e eVar) {
        this.f237a = str;
        this.f19244a = context;
        this.f236a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strSubstring;
        if (TextUtils.isEmpty(this.f237a)) {
            return;
        }
        String[] strArrSplit = this.f237a.split(Constants.WAVE_SEPARATOR);
        int length = strArrSplit.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                strSubstring = "";
                break;
            }
            String str = strArrSplit[i];
            if (!TextUtils.isEmpty(str) && str.startsWith("token:")) {
                strSubstring = str.substring(str.indexOf(Constants.COLON_SEPARATOR) + 1);
                break;
            }
            i++;
        }
        if (TextUtils.isEmpty(strSubstring)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : receive incorrect token");
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : receive correct token");
        i.d(this.f19244a, this.f236a, strSubstring);
        i.m208a(this.f19244a);
    }
}
