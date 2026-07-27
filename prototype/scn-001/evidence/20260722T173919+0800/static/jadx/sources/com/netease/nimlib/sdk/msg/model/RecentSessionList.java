package com.netease.nimlib.sdk.msg.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface RecentSessionList extends Serializable {
    List<RecentSession> getSessionList();

    boolean hasMore();
}
