package com.netease.nimlib.v2.i.b.a;

import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageImageAttachment;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;

/* JADX INFO: loaded from: classes4.dex */
public class e extends d implements V2NIMMessageImageAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17285b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17288c;
        private String d;
        private String e;
        private String f;
        private String g;
        private V2NIMMessageAttachmentUploadState h;
        private int i;
        private int j;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a b(String str) {
            this.f17287b = str;
            return this;
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a d(String str) {
            this.e = str;
            return this;
        }

        public a e(String str) {
            this.f = str;
            return this;
        }

        public a f(String str) {
            this.g = str;
            return this;
        }

        public a a(String str) {
            this.f17286a = str;
            return this;
        }

        public a b(int i) {
            this.j = i;
            return this;
        }

        public a a(long j) {
            this.f17288c = j;
            return this;
        }

        public V2NIMMessageImageAttachment b() {
            return new e(this.f17286a, this.f17288c, this.d, this.e, this.f, this.f17287b, this.g, this.h, this.i, this.j);
        }

        public a a(int i) {
            this.i = i;
            return this;
        }
    }

    protected e(String str, long j, String str2, String str3, String str4, String str5, String str6, V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState, int i, int i2) {
        super(str, j, str2, str3, str4, str5, str6, v2NIMMessageAttachmentUploadState);
        this.f17284a = i;
        this.f17285b = i2;
    }

    @Override // com.netease.nimlib.v2.i.b.a.d
    public String a(boolean z) {
        return com.netease.nimlib.v2.i.a.b.a((V2NIMMessageImageAttachment) this, z);
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageImageAttachment
    public int getHeight() {
        return this.f17285b;
    }

    @Override // com.netease.nimlib.v2.i.b.a.d, com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return com.netease.nimlib.v2.i.a.b.a((V2NIMMessageImageAttachment) this, false);
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageImageAttachment
    public int getWidth() {
        return this.f17284a;
    }
}
