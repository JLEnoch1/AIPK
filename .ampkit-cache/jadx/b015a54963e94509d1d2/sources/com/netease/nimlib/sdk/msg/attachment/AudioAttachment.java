package com.netease.nimlib.sdk.msg.attachment;

import com.netease.nimlib.o.b.b;
import com.netease.nimlib.o.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AudioAttachment extends FileAttachment {
    public static final String KEY_DURATION = "dur";
    private boolean autoTransform;
    private long duration;
    private String text;

    public AudioAttachment() {
    }

    public boolean getAutoTransform() {
        return this.autoTransform;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getText() {
        return this.text;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected void load(JSONObject jSONObject) {
        this.duration = l.a(jSONObject, "dur");
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected void save(JSONObject jSONObject) {
        l.a(jSONObject, "dur", this.duration);
    }

    public void setAutoTransform(boolean z) {
        this.autoTransform = z;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setText(String str) {
        this.text = str;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected b storageType() {
        return b.TYPE_AUDIO;
    }

    public AudioAttachment(String str) {
        super(str);
    }
}
