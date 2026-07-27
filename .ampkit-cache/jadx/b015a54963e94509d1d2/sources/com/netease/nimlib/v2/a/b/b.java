package com.netease.nimlib.v2.a.b;

import com.netease.nimlib.sdk.v2.auth.enums.V2NIMKickedOfflineReason;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientType;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMKickedOfflineDetail {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMKickedOfflineReason f16846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V2NIMLoginClientType f16848c;
    private final int d;

    public b(V2NIMKickedOfflineReason v2NIMKickedOfflineReason, String str, V2NIMLoginClientType v2NIMLoginClientType, int i) {
        this.f16846a = v2NIMKickedOfflineReason;
        this.f16847b = str;
        this.f16848c = v2NIMLoginClientType;
        this.d = i;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail
    public V2NIMLoginClientType getClientType() {
        return this.f16848c;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail
    public Integer getCustomClientType() {
        return Integer.valueOf(this.d);
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail
    public V2NIMKickedOfflineReason getReason() {
        return this.f16846a;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail
    public String getReasonDesc() {
        return this.f16847b;
    }

    public String toString() {
        return "V2NIMKickedOfflineDetailImpl{reason=" + this.f16846a + ", reasonDesc='" + this.f16847b + "', clientType=" + this.f16848c + ", customClientType=" + this.d + '}';
    }
}
