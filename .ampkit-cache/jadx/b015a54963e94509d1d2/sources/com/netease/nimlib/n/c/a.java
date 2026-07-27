package com.netease.nimlib.n.c;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class a extends d {
    public a(com.netease.nimlib.n.b.b bVar, com.netease.nimlib.push.packet.a aVar, int i, String str) {
        a(Integer.valueOf(bVar.a()));
        if (aVar != null) {
            b(((int) aVar.j()) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + ((int) aVar.k()));
            b(Integer.valueOf(i));
            d(((int) aVar.l()) + "");
            c(str);
        }
    }

    public static a a(com.netease.nimlib.n.b.b bVar, com.netease.nimlib.push.packet.a aVar, int i, String str) {
        a aVar2 = new a(bVar, aVar, i, str);
        aVar2.a();
        return aVar2;
    }
}
