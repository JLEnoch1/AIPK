package com.netease.nimlib.sdk.msg.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface GetMessagesDynamicallyResult {
    List<IMMessage> getMessages();

    boolean isReliable();
}
