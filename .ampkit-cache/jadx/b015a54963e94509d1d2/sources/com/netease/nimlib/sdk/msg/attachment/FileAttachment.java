package com.netease.nimlib.sdk.msg.attachment;

import android.net.Uri;
import android.text.TextUtils;
import com.netease.nimlib.NimNosSceneKeyConstant;
import com.netease.nimlib.c;
import com.netease.nimlib.o.b.b;
import com.netease.nimlib.o.l;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.util.UriUtils;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class FileAttachment implements MsgAttachment {
    public static final String KEY_EXPIRE = "expire";
    public static final String KEY_EXT = "ext";
    public static final String KEY_FORCE_UPLOAD = "force_upload";
    public static final String KEY_MD5 = "md5";
    public static final String KEY_NAME = "name";
    public static final String KEY_PATH = "path";
    public static final String KEY_SCENE = "sen";
    public static final String KEY_SIZE = "size";
    public static final String KEY_URL = "url";
    public static final String KEY_V2_INTERNAL_UPLOAD_STATE = "KEY_V2_INTERNAL_UPLOAD_STATE";
    protected String displayName;
    private long expire;
    protected String extension;
    protected String md5;
    protected String path;
    protected long size;
    protected String url;
    protected String nosTokenSceneKey = NimNosSceneKeyConstant.NIM_DEFAULT_IM;
    protected boolean forceUpload = false;
    private boolean isUri = false;

    public FileAttachment() {
    }

    private void fromJson(String str) {
        JSONObject jSONObjectA = l.a(str);
        if (jSONObjectA == null) {
            return;
        }
        String strE = l.e(jSONObjectA, KEY_PATH);
        this.path = strE;
        if (UriUtils.isFileOrContentUri(UriUtils.string2Uri(strE))) {
            this.isUri = true;
        }
        this.md5 = l.e(jSONObjectA, KEY_MD5);
        this.url = l.e(jSONObjectA, "url");
        this.displayName = l.e(jSONObjectA, "name");
        this.size = l.b(jSONObjectA, "size");
        this.extension = l.e(jSONObjectA, "ext");
        setNosTokenSceneKey(l.e(jSONObjectA, KEY_SCENE));
        this.forceUpload = l.c(jSONObjectA, KEY_FORCE_UPLOAD);
        this.expire = l.b(jSONObjectA, KEY_EXPIRE);
        load(jSONObjectA);
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public long getExpire() {
        return this.expire;
    }

    public String getExtension() {
        return this.extension;
    }

    public String getFileName() {
        return this.isUri ? UriUtils.getFileNameFromUri(c.b(), UriUtils.string2Uri(this.path)) : !TextUtils.isEmpty(this.path) ? w.e(this.path) : TextUtils.isEmpty(this.md5) ? m.a(this.url) : this.md5;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getNosTokenSceneKey() {
        return this.nosTokenSceneKey;
    }

    public String getPath() {
        String pathForSave = getPathForSave();
        if (new File(pathForSave).exists()) {
            return pathForSave;
        }
        return null;
    }

    public String getPathForSave() {
        return (this.isUri || TextUtils.isEmpty(this.path)) ? com.netease.nimlib.o.b.c.a(getFileName(), storageType()) : this.path;
    }

    public long getSize() {
        return this.size;
    }

    public String getThumbPath() {
        String thumbPathForSave = getThumbPathForSave();
        if (new File(thumbPathForSave).exists()) {
            return thumbPathForSave;
        }
        return null;
    }

    public String getThumbPathForSave() {
        int iLastIndexOf;
        String fileName = getFileName();
        if (!TextUtils.isEmpty(fileName) && (iLastIndexOf = fileName.lastIndexOf(".")) >= 0 && iLastIndexOf < fileName.length() - 1) {
            fileName = fileName.substring(0, iLastIndexOf);
        }
        return com.netease.nimlib.o.b.c.a(fileName, b.TYPE_THUMB_IMAGE);
    }

    public Uri getUri() {
        if (this.isUri) {
            return UriUtils.string2Uri(this.path);
        }
        return null;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isForceUpload() {
        return this.forceUpload;
    }

    protected void load(JSONObject jSONObject) {
    }

    protected void save(JSONObject jSONObject) {
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setExtension(String str) {
        this.extension = str;
    }

    public void setForceUpload(boolean z) {
        this.forceUpload = z;
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setNosTokenSceneKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.nosTokenSceneKey = str;
    }

    public void setPath(String str) {
        this.path = str;
        this.isUri = UriUtils.isFileOrContentUri(str);
    }

    public void setSize(long j) {
        this.size = j;
    }

    public boolean setUri(Uri uri) {
        if (uri == null || !UriUtils.isFileOrContentUri(uri)) {
            return false;
        }
        this.isUri = true;
        this.path = uri.toString();
        return true;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    protected b storageType() {
        return b.TYPE_FILE;
    }

    @Override // com.netease.nimlib.sdk.msg.attachment.MsgAttachment
    public String toJson(boolean z) {
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            try {
                if (!TextUtils.isEmpty(this.path)) {
                    jSONObject.put(KEY_PATH, this.path);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (!TextUtils.isEmpty(this.md5)) {
            jSONObject.put(KEY_MD5, this.md5);
        }
        if (!TextUtils.isEmpty(this.displayName)) {
            jSONObject.put("name", this.displayName);
        }
        jSONObject.put("url", this.url);
        jSONObject.put("size", this.size);
        if (!TextUtils.isEmpty(this.extension)) {
            jSONObject.put("ext", this.extension);
        }
        if (!TextUtils.isEmpty(this.nosTokenSceneKey)) {
            jSONObject.put(KEY_SCENE, this.nosTokenSceneKey);
        }
        long j = this.expire;
        if (j > 0) {
            jSONObject.put(KEY_EXPIRE, j);
        }
        jSONObject.put(KEY_FORCE_UPLOAD, this.forceUpload);
        save(jSONObject);
        return jSONObject.toString();
    }

    public FileAttachment(String str) {
        fromJson(str);
    }
}
