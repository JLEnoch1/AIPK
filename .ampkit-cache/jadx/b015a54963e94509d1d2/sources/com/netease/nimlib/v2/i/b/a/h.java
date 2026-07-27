package com.netease.nimlib.v2.i.b.a;

import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;

/* JADX INFO: loaded from: classes4.dex */
public class h extends d implements V2NIMMessageVideoAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17297c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17300c;
        private String d;
        private String e;
        private String f;
        private String g;
        private V2NIMMessageAttachmentUploadState h;
        private int i;
        private int j;
        private int k;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a b(String str) {
            this.f17299b = str;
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
            this.f17298a = str;
            return this;
        }

        public a b(int i) {
            this.k = i;
            return this;
        }

        public a c(int i) {
            this.i = i;
            return this;
        }

        public a a(long j) {
            this.f17300c = j;
            return this;
        }

        public V2NIMMessageVideoAttachment b() {
            return new h(this.f17298a, this.f17300c, this.d, this.e, this.f, this.f17299b, this.g, this.h, this.i, this.j, this.k);
        }

        public a a(int i) {
            this.j = i;
            return this;
        }
    }

    protected h(String str, long j, String str2, String str3, String str4, String str5, String str6, V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState, int i, int i2, int i3) {
        super(str, j, str2, str3, str4, str5, str6, v2NIMMessageAttachmentUploadState);
        this.f17295a = i;
        this.f17296b = i2;
        this.f17297c = i3;
    }

    @Override // com.netease.nimlib.v2.i.b.a.d
    public String a(boolean z) {
        return com.netease.nimlib.v2.i.a.b.a((V2NIMMessageVideoAttachment) this, z);
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment
    public int getDuration() {
        return this.f17295a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment
    public int getHeight() {
        return this.f17297c;
    }

    @Override // com.netease.nimlib.v2.i.b.a.d, com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return com.netease.nimlib.v2.i.a.b.a((V2NIMMessageVideoAttachment) this, false);
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageVideoAttachment
    public int getWidth() {
        return this.f17296b;
    }
}
