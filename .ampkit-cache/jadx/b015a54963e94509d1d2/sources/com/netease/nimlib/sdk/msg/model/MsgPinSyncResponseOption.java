package com.netease.nimlib.sdk.msg.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface MsgPinSyncResponseOption extends Serializable {
    MessageKey getKey();

    MsgPinOption getPinOption();
}
