package com.netease.nimlib.v2.i.b.a;

import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMMessageAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17270a;

    public a(String str) {
        this.f17270a = str;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return this.f17270a;
    }
}
