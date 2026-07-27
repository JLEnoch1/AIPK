package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.auth.enums.V2NIMKickedOfflineReason;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientType;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {26}, b = {"9"})
public class b extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMLoginClientType f17415c;
    private V2NIMKickedOfflineReason d;
    private String e;
    private int f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f17415c = V2NIMLoginClientType.typeOfValue(fVar.f());
        this.d = V2NIMKickedOfflineReason.typeOfValue(fVar.f());
        this.e = fVar.e();
        this.f = fVar.f();
        return null;
    }

    public V2NIMKickedOfflineReason b() {
        return this.d;
    }

    public String c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }

    @Override // com.netease.nimlib.biz.e.a
    public String toString() {
        return "V2BeKickOutNotify{clientType=" + this.f17415c + ", kickReason=" + this.d + ", kickDescription='" + this.e + "', customClientType=" + this.f + '}';
    }

    public V2NIMLoginClientType a() {
        return this.f17415c;
    }
}
