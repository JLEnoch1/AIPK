package com.netease.nimlib.v2.a.b;

import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncState;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncType;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMDataSyncDetail;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMDataSyncDetail {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMDataSyncType f16843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V2NIMDataSyncState f16844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V2NIMError f16845c;

    public a(V2NIMDataSyncType v2NIMDataSyncType, V2NIMDataSyncState v2NIMDataSyncState) {
        this(v2NIMDataSyncType, v2NIMDataSyncState, null);
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMDataSyncDetail
    public V2NIMError getError() {
        return this.f16845c;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMDataSyncDetail
    public V2NIMDataSyncState getState() {
        return this.f16844b;
    }

    @Override // com.netease.nimlib.sdk.v2.auth.model.V2NIMDataSyncDetail
    public V2NIMDataSyncType getType() {
        return this.f16843a;
    }

    public String toString() {
        return "V2NIMDataSyncDetailImpl{type=" + this.f16843a + ", state=" + this.f16844b + ", error=" + this.f16845c + '}';
    }

    public a(V2NIMDataSyncType v2NIMDataSyncType, V2NIMDataSyncState v2NIMDataSyncState, V2NIMError v2NIMError) {
        this.f16843a = v2NIMDataSyncType;
        this.f16844b = v2NIMDataSyncState;
        this.f16845c = v2NIMError;
    }
}
