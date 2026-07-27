package com.netease.nimflutter.services;

import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import defpackage.pn1;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class CustomAttachment implements V2NIMMessageAttachment {
    private final Map<String, Object> attach;

    public CustomAttachment(Map<String, ? extends Object> map) {
        pn1.f(map, NotificationAttachmentWithExtension.TAG_ATTACH);
        this.attach = map;
    }

    public final Map<String, Object> getAttach() {
        return this.attach;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        String string = new JSONObject(this.attach).toString();
        pn1.e(string, "JSONObject(attach).toString()");
        return string;
    }
}
