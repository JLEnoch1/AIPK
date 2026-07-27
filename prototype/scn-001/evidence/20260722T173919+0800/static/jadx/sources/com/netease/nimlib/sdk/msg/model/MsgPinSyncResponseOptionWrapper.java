package com.netease.nimlib.sdk.msg.model;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public interface MsgPinSyncResponseOptionWrapper extends Serializable {
    ArrayList<MsgPinSyncResponseOption> getMsgPinInfoList();

    long getTime();

    boolean isChanged();
}
