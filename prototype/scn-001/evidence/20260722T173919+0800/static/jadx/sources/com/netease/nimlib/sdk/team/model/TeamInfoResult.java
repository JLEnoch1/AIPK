package com.netease.nimlib.sdk.team.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface TeamInfoResult extends Serializable {
    int getCode();

    List<Long> getFailedTeamIdList();

    List<Team> getTeamInfoList();
}
