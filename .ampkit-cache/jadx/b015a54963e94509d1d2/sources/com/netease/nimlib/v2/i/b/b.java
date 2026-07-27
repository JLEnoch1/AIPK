package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMCollection;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17303c;
    private final String d;
    private final long e;
    private final long f;
    private final String g;

    public b(long j, int i, String str, String str2, long j2, long j3, String str3) {
        this.f17301a = j;
        this.f17302b = i;
        this.f17303c = str;
        this.d = str2;
        this.e = j2;
        this.f = j3;
        this.g = str3;
    }

    public long a() {
        return this.f17301a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMCollection
    public String getCollectionData() {
        return this.f17303c;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMCollection
    public String getCollectionId() {
        long j = this.f17301a;
        return j == 0 ? "" : String.valueOf(j);
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMCollection
    public int getCollectionType() {
        return this.f17302b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMCollection
    public long getCreateTime() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMCollection
    public String getServerExtension() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMCollection
    public String getUniqueId() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMCollection
    public long getUpdateTime() {
        return this.f;
    }

    public String toString() {
        return "V2NIMCollectionImpl{collectionId=" + this.f17301a + ", collectionType=" + this.f17302b + ", collectionData='" + this.f17303c + "', serverExtension='" + this.d + "', createTime=" + this.e + ", updateTime=" + this.f + '}';
    }

    public static b a(com.netease.nimlib.session.a aVar) {
        if (aVar == null) {
            return null;
        }
        return new b(aVar.getId(), aVar.getType(), aVar.getData(), aVar.getExt(), aVar.getCreateTime(), aVar.getUpdateTime(), aVar.getUniqueId());
    }
}
