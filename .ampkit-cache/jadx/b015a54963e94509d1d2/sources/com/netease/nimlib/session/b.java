package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.model.CollectInfo;
import com.netease.nimlib.sdk.msg.model.CollectInfoPage;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class b implements CollectInfoPage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<CollectInfo> f16682b;

    public b(long j, ArrayList<a> arrayList) {
        this.f16681a = j;
        this.f16682b = new ArrayList<>(arrayList);
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfoPage
    public ArrayList<CollectInfo> getCollectList() {
        return this.f16682b;
    }

    @Override // com.netease.nimlib.sdk.msg.model.CollectInfoPage
    public long getTotal() {
        return this.f16681a;
    }
}
