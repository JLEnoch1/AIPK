package com.netease.nimlib.sdk.msg.attachment;

import com.netease.nimlib.o.b.b;
import com.netease.nimlib.o.l;
import com.netease.nimlib.session.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoAttachment extends FileAttachment {
    public static final String KEY_DURATION = "dur";
    public static final String KEY_HEIGHT = "h";
    public static final String KEY_WIDTH = "w";
    private long duration;
    private int height;
    private int width;

    public VideoAttachment() {
    }

    public long getDuration() {
        return this.duration;
    }

    public int getHeight() {
        return this.height;
    }

    public String getThumbUrl() {
        return j.a(this, getUrl());
    }

    public int getWidth() {
        return this.width;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected void load(JSONObject jSONObject) {
        this.width = l.a(jSONObject, "w");
        this.height = l.a(jSONObject, "h");
        this.duration = l.a(jSONObject, "dur");
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected void save(JSONObject jSONObject) {
        l.a(jSONObject, "w", this.width);
        l.a(jSONObject, "h", this.height);
        l.a(jSONObject, "dur", this.duration);
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected b storageType() {
        return b.TYPE_VIDEO;
    }

    public VideoAttachment(String str) {
        super(str);
    }
}
