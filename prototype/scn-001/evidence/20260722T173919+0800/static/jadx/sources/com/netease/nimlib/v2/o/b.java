package com.netease.nimlib.v2.o;

import com.netease.nimlib.sdk.v2.storage.V2NIMStorageScene;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMStorageScene {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17494b;

    public b(String str, long j) {
        this.f17493a = str;
        this.f17494b = j;
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageScene
    public long getExpireTime() {
        return this.f17494b;
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMStorageScene
    public String getSceneName() {
        return this.f17493a;
    }
}
