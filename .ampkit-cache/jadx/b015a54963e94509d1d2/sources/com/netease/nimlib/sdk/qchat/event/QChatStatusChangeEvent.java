package com.netease.nimlib.sdk.qchat.event;

import com.netease.nimlib.sdk.StatusCode;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatStatusChangeEvent extends Serializable {
    StatusCode getStatus();
}
