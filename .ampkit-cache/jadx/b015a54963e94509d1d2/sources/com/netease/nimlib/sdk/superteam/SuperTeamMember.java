package com.netease.nimlib.sdk.superteam;

import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface SuperTeamMember extends Serializable {
    String getAccount();

    String getExtension();

    String getInvitorAccid();

    long getJoinTime();

    String getTeamNick();

    String getTid();

    TeamMemberType getType();

    long getUpdateTime();

    boolean isInTeam();

    boolean isMute();
}
