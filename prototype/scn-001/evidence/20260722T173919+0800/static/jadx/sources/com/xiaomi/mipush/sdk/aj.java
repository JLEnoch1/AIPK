package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.l;
import com.xiaomi.push.bh;

/* JADX INFO: loaded from: classes5.dex */
public class aj {
    public static AbstractPushManager a(Context context, e eVar) {
        return b(context, eVar);
    }

    private static AbstractPushManager b(Context context, e eVar) {
        l.a aVarM212a = l.m212a(eVar);
        if (aVarM212a == null || TextUtils.isEmpty(aVarM212a.f19247a) || TextUtils.isEmpty(aVarM212a.f19248b)) {
            return null;
        }
        return (AbstractPushManager) bh.a(aVarM212a.f19247a, aVarM212a.f19248b, context);
    }
}
