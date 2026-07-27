package com.netease.nimlib.session;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.msg.model.GetMessagesDynamicallyResult;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c implements GetMessagesDynamicallyResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<IMMessage> f16684b;

    public c(boolean z, @NonNull List<IMMessage> list) {
        this.f16683a = z;
        this.f16684b = list;
    }

    @Override // com.netease.nimlib.sdk.msg.model.GetMessagesDynamicallyResult
    public List<IMMessage> getMessages() {
        return this.f16684b;
    }

    @Override // com.netease.nimlib.sdk.msg.model.GetMessagesDynamicallyResult
    public boolean isReliable() {
        return this.f16683a;
    }
}
