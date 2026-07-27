package com.netease.nimlib.sdk.msg.attachment;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface MsgAttachmentParser extends Serializable {
    MsgAttachment parse(String str);
}
