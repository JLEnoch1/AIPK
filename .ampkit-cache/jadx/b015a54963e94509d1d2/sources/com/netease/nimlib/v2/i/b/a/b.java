package com.netease.nimlib.v2.i.b.a;

import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAudioAttachment;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;

/* JADX INFO: loaded from: classes4.dex */
public class b extends d implements V2NIMMessageAudioAttachment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17271a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f17272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f17274c;
        private String d;
        private String e;
        private String f;
        private String g;
        private V2NIMMessageAttachmentUploadState h;
        private int i;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a b(String str) {
            this.f17273b = str;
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
            this.f17272a = str;
            return this;
        }

        public V2NIMMessageAudioAttachment b() {
            return new b(this.f17272a, this.f17274c, this.d, this.e, this.f, this.f17273b, this.g, this.h, this.i);
        }

        public a a(long j) {
            this.f17274c = j;
            return this;
        }

        public a a(int i) {
            this.i = i;
            return this;
        }
    }

    protected b(String str, long j, String str2, String str3, String str4, String str5, String str6, V2NIMMessageAttachmentUploadState v2NIMMessageAttachmentUploadState, int i) {
        super(str, j, str2, str3, str4, str5, str6, v2NIMMessageAttachmentUploadState);
        this.f17271a = i;
    }

    @Override // com.netease.nimlib.v2.i.b.a.d
    public String a(boolean z) {
        return com.netease.nimlib.v2.i.a.b.a((V2NIMMessageAudioAttachment) this, z);
    }

    @Override // com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAudioAttachment
    public int getDuration() {
        return this.f17271a;
    }

    @Override // com.netease.nimlib.v2.i.b.a.d, com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment
    public String getRaw() {
        return com.netease.nimlib.v2.i.a.b.a((V2NIMMessageAudioAttachment) this, false);
    }
}
