package com.netease.nimlib.sdk.msg.attachment;

import com.netease.nimlib.o.l;
import com.netease.nimlib.session.j;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NotificationAttachmentWithExtension extends NotificationAttachment {
    public static final String TAG_ATTACH = "attach";
    protected Map<String, Object> extension;

    public Map<String, Object> getExtension() {
        return this.extension;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.NotificationAttachment
    public void parse(JSONObject jSONObject) {
        if (jSONObject.has(TAG_ATTACH)) {
            this.extension = j.b(l.e(jSONObject, TAG_ATTACH));
        }
    }
}
