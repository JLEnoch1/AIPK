package com.netease.nimlib.qchat.a;

import android.content.Context;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.database.a.b {
    public b(Context context, String str, String str2, boolean z) throws IllegalAccessException, InstantiationException {
        super((com.netease.nimlib.database.a.a) (z ? com.netease.nimlib.database.encrypt.b.class : com.netease.nimlib.database.plain.c.class).newInstance(), str);
        a(context, a(str, z), str2, c.a(), 2);
    }

    public static String a(String str, boolean z) {
        Object[] objArr = new Object[3];
        objArr[0] = com.netease.nimlib.c.d() + HXBridgeUtil.SPLIT_MARK + str;
        objArr[1] = "qchat_message_cache.db";
        objArr[2] = z ? ".enc" : "";
        return String.format("%s/%s%s", objArr);
    }
}
