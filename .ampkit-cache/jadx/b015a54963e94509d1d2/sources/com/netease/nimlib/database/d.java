package com.netease.nimlib.database;

import android.content.Context;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.database.a.b {
    public d(Context context, String str, String str2, boolean z) throws IllegalAccessException, InstantiationException {
        super((com.netease.nimlib.database.a.a) (z ? com.netease.nimlib.database.encrypt.b.class : com.netease.nimlib.database.plain.c.class).newInstance());
        a(context, a(str, z), str2, e.b(), e.a());
    }

    public static String a(String str, boolean z) {
        Object[] objArr = new Object[3];
        objArr[0] = com.netease.nimlib.c.d() + HXBridgeUtil.SPLIT_MARK + str;
        objArr[1] = "msg.db";
        objArr[2] = z ? ".enc" : "";
        return String.format("%s/%s%s", objArr);
    }
}
