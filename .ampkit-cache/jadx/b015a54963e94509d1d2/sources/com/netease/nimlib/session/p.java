package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.model.MsgPinSyncResponseOption;
import com.netease.nimlib.sdk.msg.model.MsgPinSyncResponseOptionWrapper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class p implements MsgPinSyncResponseOptionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f16722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<MsgPinSyncResponseOption> f16724c;

    public p(long j, boolean z, ArrayList<o> arrayList) {
        this.f16722a = j;
        this.f16723b = z;
        this.f16724c = new ArrayList<>(arrayList);
    }

    @Override // com.netease.nimlib.sdk.msg.model.MsgPinSyncResponseOptionWrapper
    public ArrayList<MsgPinSyncResponseOption> getMsgPinInfoList() {
        return this.f16724c;
    }

    @Override // com.netease.nimlib.sdk.msg.model.MsgPinSyncResponseOptionWrapper
    public long getTime() {
        return this.f16722a;
    }

    @Override // com.netease.nimlib.sdk.msg.model.MsgPinSyncResponseOptionWrapper
    public boolean isChanged() {
        return this.f16723b;
    }
}
