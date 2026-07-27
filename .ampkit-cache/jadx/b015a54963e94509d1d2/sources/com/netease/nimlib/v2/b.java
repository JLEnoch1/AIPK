package com.netease.nimlib.v2;

import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncLevel;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncState;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMDataSyncType;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMDataSyncDetail;
import com.netease.nimlib.sdk.v2.auth.model.V2NIMKickedOfflineDetail;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f16889b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    EnumMap<V2NIMDataSyncType, com.netease.nimlib.v2.a.b.a> f16890a = new EnumMap<>(V2NIMDataSyncType.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMKickedOfflineDetail f16891c;

    public static b a() {
        return f16889b;
    }

    public synchronized V2NIMKickedOfflineDetail b() {
        return this.f16891c;
    }

    public synchronized List<V2NIMDataSyncDetail> c() {
        if (g() == V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGOUT) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(this.f16890a.values());
        V2NIMDataSyncLevel v2NIMDataSyncLevelL = com.netease.nimlib.push.h.k().l();
        HashSet<V2NIMDataSyncType> hashSet = new HashSet();
        if (v2NIMDataSyncLevelL == null || v2NIMDataSyncLevelL == V2NIMDataSyncLevel.V2NIM_DATA_SYNC_TYPE_LEVEL_FULL) {
            hashSet.addAll(Arrays.asList(V2NIMDataSyncType.values()));
        } else {
            hashSet.add(V2NIMDataSyncType.V2NIM_DATA_SYNC_MAIN);
        }
        hashSet.remove(V2NIMDataSyncType.V2NIM_DATA_SYNC_UNKNOWN);
        for (V2NIMDataSyncType v2NIMDataSyncType : hashSet) {
            if (!this.f16890a.containsKey(v2NIMDataSyncType)) {
                arrayList.add(new com.netease.nimlib.v2.a.b.a(v2NIMDataSyncType, V2NIMDataSyncState.V2NIM_DATA_SYNC_STATE_WAITING));
            }
        }
        return arrayList;
    }

    public void d() {
        this.f16890a.clear();
    }

    public synchronized void a(V2NIMKickedOfflineDetail v2NIMKickedOfflineDetail) {
        this.f16891c = v2NIMKickedOfflineDetail;
    }

    public synchronized void a(V2NIMDataSyncType v2NIMDataSyncType, V2NIMDataSyncState v2NIMDataSyncState, V2NIMError v2NIMError) {
        this.f16890a.put(v2NIMDataSyncType, new com.netease.nimlib.v2.a.b.a(v2NIMDataSyncType, v2NIMDataSyncState, v2NIMError));
    }
}
