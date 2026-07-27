package com.netease.nimlib.v2.d.a;

import com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendAddApplicationStatus;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMFriendAddApplication {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17126c;
    private final String d;
    private final String e;
    private final V2NIMFriendAddApplicationStatus f;
    private final long g;
    private final long h;
    private final boolean i;

    private a() {
        this(null, null, null, null, null, 0L, false, null, -1L);
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication
    public String getApplicantAccountId() {
        return this.f17124a;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication
    public String getOperatorAccountId() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication
    public String getPostscript() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication
    public String getRecipientAccountId() {
        return this.f17125b;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication
    public V2NIMFriendAddApplicationStatus getStatus() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication
    public long getTimestamp() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication
    public boolean isRead() {
        return this.i;
    }

    public String toString() {
        return "V2NIMFriendAddApplicationImpl{applicantAccountId='" + this.f17124a + "', recipientAccountId='" + this.f17125b + "', messageServerId='" + this.f17126c + "', operatorAccountId='" + this.d + "', postscript='" + this.e + "', status=" + this.f + ", timestamp=" + this.g + ", messageId=" + this.h + ", read=" + this.i + '}';
    }

    public a(String str, String str2, String str3, String str4, V2NIMFriendAddApplicationStatus v2NIMFriendAddApplicationStatus, long j, boolean z, String str5, long j2) {
        this.f17124a = str;
        this.f17125b = str2;
        this.d = str3;
        this.f17126c = str5;
        this.e = str4;
        this.f = v2NIMFriendAddApplicationStatus;
        this.g = j;
        this.h = j2;
        this.i = z;
    }
}
