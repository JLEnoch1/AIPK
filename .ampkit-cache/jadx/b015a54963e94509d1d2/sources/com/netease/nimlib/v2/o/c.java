package com.netease.nimlib.v2.o;

import com.netease.nimlib.sdk.v2.storage.V2NIMUploadFileParams;
import com.netease.nimlib.sdk.v2.storage.V2NIMUploadFileTask;

/* JADX INFO: loaded from: classes4.dex */
public class c implements V2NIMUploadFileTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMUploadFileParams f17496b;

    public c() {
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMUploadFileTask
    public String getTaskId() {
        return this.f17495a;
    }

    @Override // com.netease.nimlib.sdk.v2.storage.V2NIMUploadFileTask
    public V2NIMUploadFileParams getUploadParams() {
        return this.f17496b;
    }

    public c(String str, V2NIMUploadFileParams v2NIMUploadFileParams) {
        this.f17495a = str;
        this.f17496b = v2NIMUploadFileParams;
    }
}
