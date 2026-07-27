package com.netease.nimlib.ipc;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.ipc.cp.provider.AbsContentProvider;

/* JADX INFO: loaded from: classes4.dex */
public class NIMContentProvider extends AbsContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f15204a = new c();

    public static String a() {
        com.netease.nimlib.log.c.b.a.d("NIMContentProvider", "getProviderAuthoritySuffix " + com.netease.nimlib.c.n());
        return com.netease.nimlib.c.n() ? ".ipc.provider.v2" : ".ipc.provider";
    }

    @Override // com.netease.nimlib.ipc.cp.provider.AbsContentProvider
    public com.netease.nimlib.ipc.cp.b.b a(Context context, String str) {
        if (TextUtils.equals("NIM", str)) {
            return this.f15204a;
        }
        return null;
    }
}
