package com.netease.nimlib.j.b;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.session.j;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f15270b;

    public a(String str, String str2, HashMap<String, Object> map, String str3) {
        c cVar = new c();
        this.f15270b = cVar;
        cVar.a(1, str2);
        if (!TextUtils.isEmpty(str)) {
            this.f15270b.a(2, str);
        }
        String strA = j.a(map);
        if (!TextUtils.isEmpty(strA)) {
            this.f15270b.a(4, strA);
        }
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        this.f15270b.a(3, str3);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f15270b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 6;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 19;
    }
}
