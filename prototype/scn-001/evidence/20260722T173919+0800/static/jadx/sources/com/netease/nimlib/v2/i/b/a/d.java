package com.netease.nimlib.v2.i.b.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.o.m;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;
import com.netease.nimlib.sdk.v2.storage.V2NIMStorageSceneConfig;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class d implements V2NIMMessageFileAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17280c;
    private String d;
    private final String e;
    private final String f;
    private final String g;
    private V2NIMMessageAttachmentUploadState h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f17282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17283c;
        private String d;
        private String e;
        private String f;
        private String g;
        private V2NIMMessageAttachmentUploadState h;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a b(String str) {
            this.f = str;
            return this;
        }

        public a c(String str) {
            this.f17283c = str;
            return this;
        }

        public a d(String str) {
            this.d = str;
            return this;
        }

        public a e(String str) {
            this.e = str;
            return this;
        }

        public a f(String str) {
            this.g = str;
            return this;
        }

        public a a(String str) {
            this.f17281a = str;
            return this;
        }

        public d b() {
            return new d(this.f17281a, this.f17282b, this.f17283c, this.d, this.e, this.f, this.g, this.h);
        }

        public a a(long j) {
            this.f17282b = j;
            return this;
        }
    }

    protected d(String str, long j, String str2, String str3, String str4, String str5, String str6, V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState) {
        this.f17278a = str;
        if (j <= 0 && !TextUtils.isEmpty(getPath())) {
            j = new File(str).length();
        }
        this.f17279b = j;
        if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(getPath())) {
            str2 = m.b(str);
        }
        this.f17280c = str2;
        this.d = str3;
        if (TextUtils.isEmpty(str4) && !TextUtils.isEmpty(getPath())) {
            str4 = w.d(getPath());
        }
        this.e = str4;
        if (TextUtils.isEmpty(str5) && !TextUtils.isEmpty(getPath())) {
            str5 = new File(str).getName();
        }
        this.f = str5;
        this.g = TextUtils.isEmpty(str6) ? V2NIMStorageSceneConfig.DEFAULT_IM.getSceneName() : str6;
        this.h = v2NIMMessageAttachmentUploadState == null ? V2NIMMessageAttachmentUploadState.V2NIM_MESSAGE_ATTACHMENT_UPLOAD_STATE_UNKNOWN : v2NIMMessageAttachmentUploadState;
    }

    public void a(V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState) {
        this.h = v2NIMMessageAttachmentUploadState;
    }

    public void b(String str) {
        this.f17278a = str;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    public String getExt() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    public String getMd5() {
        return this.f17280c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    public String getName() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    public String getPath() {
        return this.f17278a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return com.netease.nimlib.v2.i.a.b.b(this, false);
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    @NonNull
    public String getSceneName() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    public long getSize() {
        return this.f17279b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    public V2NIMMessageAttachmentUploadState getUploadState() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageFileAttachment
    public String getUrl() {
        return this.d;
    }

    public String toString() {
        return "V2NIMMessageFileAttachment{getAttachment=" + getRaw() + '}';
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(long j) {
        this.f17279b = j;
    }

    public String a(boolean z) {
        return com.netease.nimlib.v2.i.a.b.b(this, z);
    }
}
