package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceipt;
import com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceiptDetail;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class m implements V2NIMTeamMessageReadReceiptDetail {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private V2NIMTeamMessageReadReceipt f17337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f17338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f17339c;

    public m(V2NIMTeamMessageReadReceipt v2NIMTeamMessageReadReceipt, List<String> list, List<String> list2) {
        this.f17337a = v2NIMTeamMessageReadReceipt;
        this.f17338b = list;
        this.f17339c = list2;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceiptDetail
    public List<String> getReadAccountList() {
        return this.f17338b;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceiptDetail
    public V2NIMTeamMessageReadReceipt getReadReceipt() {
        return this.f17337a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMTeamMessageReadReceiptDetail
    public List<String> getUnreadAccountList() {
        return this.f17339c;
    }
}
