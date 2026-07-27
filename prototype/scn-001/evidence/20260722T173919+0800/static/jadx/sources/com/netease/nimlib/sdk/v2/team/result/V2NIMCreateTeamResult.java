package com.netease.nimlib.sdk.v2.team.result;

import com.netease.nimlib.sdk.v2.team.model.V2NIMTeam;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMCreateTeamResult {
    List<String> getFailedList();

    V2NIMTeam getTeam();
}
