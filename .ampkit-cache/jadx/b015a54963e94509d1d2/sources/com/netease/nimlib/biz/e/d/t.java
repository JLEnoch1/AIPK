package com.netease.nimlib.biz.e.d;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"3"})
public class t extends com.netease.nimlib.biz.e.a implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14632c = 0;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        String strC = com.netease.nimlib.push.packet.c.d.a(fVar).c(5);
        if (strC == null || strC.length() <= 0) {
            return null;
        }
        this.f14632c = new JSONObject(strC).optInt("logUploadType", 0);
        return null;
    }

    @Override // com.netease.nimlib.biz.e.d.m
    public int a() {
        return this.f14632c;
    }
}
