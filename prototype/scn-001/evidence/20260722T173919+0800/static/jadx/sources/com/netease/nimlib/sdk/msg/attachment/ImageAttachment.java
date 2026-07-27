package com.netease.nimlib.sdk.msg.attachment;

import com.netease.nimlib.o.b.b;
import com.netease.nimlib.o.l;
import com.netease.nimlib.session.j;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ImageAttachment extends FileAttachment {
    public static final String KEY_HEIGHT = "h";
    public static final String KEY_WIDTH = "w";
    private int height;
    private int width;

    public ImageAttachment() {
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

    public boolean isHdImage() {
        return false;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected void load(JSONObject jSONObject) {
        this.width = l.a(jSONObject, "w");
        this.height = l.a(jSONObject, "h");
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected void save(JSONObject jSONObject) {
        l.a(jSONObject, "w", this.width);
        l.a(jSONObject, "h", this.height);
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.FileAttachment
    protected b storageType() {
        return b.TYPE_IMAGE;
    }

    public ImageAttachment(String str) {
        super(str);
    }
}
