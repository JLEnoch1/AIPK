package com.netease.nimlib.team;

import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamMember;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class TeamDBHelper {
    public static void clearAllTeams() {
        clearAllTeams(com.netease.nimlib.database.c.b());
    }

    public static void clearTeamMembers(String str) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.clearTeamMembers(str);
        } else {
            TeamDBHelperV1.clearTeamMembers(str);
        }
    }

    public static void deleteTeam(String str) {
        deleteTeam(str, com.netease.nimlib.database.c.b());
    }

    public static void deleteTeamMember(String str, String str2) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.deleteTeamMember(str, str2);
        } else {
            TeamDBHelperV1.deleteTeamMember(str, str2);
        }
    }

    public static void deleteTeamMemberDirect(String str, List<f> list) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.deleteTeamMemberDirect(str, list);
        } else {
            TeamDBHelperV1.deleteTeamMemberDirect(str, list);
        }
    }

    public static void deleteTeamMembers(String str, List<String> list) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.deleteTeamMembers(str, list);
        } else {
            TeamDBHelperV1.deleteTeamMembers(str, list);
        }
    }

    public static Set<String> getExistTeamIdById(Set<String> set) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.getExistTeamIdById(set) : TeamDBHelperV1.getExistTeamIdById(set);
    }

    public static long getMemberBits(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.getMemberBits(str) : TeamDBHelperV1.getMemberBits(str);
    }

    public static TeamMemberType getMemberType(String str, String str2) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.getMemberType(str, str2) : TeamDBHelperV1.getMemberType(str, str2);
    }

    public static void muteTeamMember(String str, String str2, boolean z) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.muteTeamMember(str, str2, z);
        } else {
            TeamDBHelperV1.muteTeamMember(str, str2, z);
        }
    }

    public static List<String> queryAllTeamId() {
        return queryAllTeamId(com.netease.nimlib.database.c.b());
    }

    public static ArrayList<Team> queryAllTeams() {
        return queryAllTeams(com.netease.nimlib.database.c.b());
    }

    public static Set<String> queryMemberAccountList(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberAccountList(str) : TeamDBHelperV1.queryMemberAccountList(str);
    }

    public static List<f> queryMemberByIds(String str, List<String> list) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberByIds(str, list) : TeamDBHelperV1.queryMemberByIds(str, list);
    }

    public static int queryMemberCount(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberCount(str) : TeamDBHelperV1.queryMemberCount(str);
    }

    public static ArrayList<f> queryMemberList(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberList(str) : TeamDBHelperV1.queryMemberList(str);
    }

    public static List<f> queryMemberListByAccids(String str, List<String> list) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberListByAccids(str, list) : TeamDBHelperV1.queryMemberListByAccids(str, list);
    }

    public static List<f> queryMemberListByServerTeamMembers(List<f> list) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberListByServerTeamMembers(list) : TeamDBHelperV1.queryMemberListByServerTeamMembers(list);
    }

    public static Map<String, f> queryMemberMapByAccids(String str, List<String> list) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberMapByAccids(str, list) : TeamDBHelperV1.queryMemberMapByAccids(str, list);
    }

    public static long queryMemberTimetag(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMemberTimetag(str) : TeamDBHelperV1.queryMemberTimetag(str);
    }

    public static ArrayList<TeamMember> queryMutedMemberList(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryMutedMemberList(str) : TeamDBHelperV1.queryMutedMemberList(str);
    }

    public static c queryTeam(String str) {
        return queryTeam(str, com.netease.nimlib.database.c.b());
    }

    public static int queryTeamCount() {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeamCount() : TeamDBHelperV1.queryTeamCount();
    }

    public static int queryTeamCountByType(TeamTypeEnum teamTypeEnum) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeamCountByType(teamTypeEnum) : TeamDBHelperV1.queryTeamCountByType(teamTypeEnum);
    }

    public static ArrayList<String> queryTeamIdByName(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeamIdByName(str) : TeamDBHelperV1.queryTeamIdByName(str);
    }

    public static ArrayList<Team> queryTeamListById(List<String> list) {
        return queryTeamListById(list, com.netease.nimlib.database.c.b());
    }

    public static ArrayList<Team> queryTeamListByType(TeamTypeEnum teamTypeEnum) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeamListByType(teamTypeEnum) : TeamDBHelperV1.queryTeamListByType(teamTypeEnum);
    }

    public static Map<String, c> queryTeamMapById(Collection<String> collection) {
        return TeamDBHelperV2.queryTeamMapById(collection, com.netease.nimlib.database.c.b());
    }

    public static f queryTeamMember(String str, String str2) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeamMember(str, str2) : TeamDBHelperV1.queryTeamMember(str, str2);
    }

    public static String queryTeamMemberNick(String str, String str2) {
        return TeamDBHelperV2.queryTeamMemberNick(str, str2);
    }

    public static String queryTeamName(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeamName(str) : TeamDBHelperV1.queryTeamName(str);
    }

    public static Map<String, Long> queryTeamTimeTagMapById(Collection<String> collection) {
        return TeamDBHelperV2.queryTeamTimeTagMapById(collection, com.netease.nimlib.database.c.b());
    }

    public static void quitTeam(String str) {
        quitTeam(str, com.netease.nimlib.database.c.b());
    }

    public static void refreshAllTeamMembers(String str, List<f> list, List<f> list2) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.refreshAllTeamMembers(str, list, list2);
        } else {
            TeamDBHelperV1.refreshAllTeamMembers(str, list, list2);
        }
    }

    public static void saveTeam(c cVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(cVar);
        saveTeams(arrayList);
    }

    public static void saveTeamMember(f fVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(fVar);
        saveTeamMembers(arrayList);
    }

    public static void saveTeamMembers(List<f> list) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.saveTeamMembers(list);
        } else {
            TeamDBHelperV1.saveTeamMembers(list);
        }
    }

    public static void saveTeams(List<c> list) {
        saveTeams(list, com.netease.nimlib.database.c.b());
    }

    public static List<Team> searchTeamsByKeyword(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.searchTeamsByKeyword(str) : TeamDBHelperV1.searchTeamsByKeyword(str);
    }

    public static void updateTeamMemberInvitor(String str, Map<String, String> map) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.updateTeamMemberInvitor(str, map);
        } else {
            TeamDBHelperV1.updateTeamMemberInvitor(str, map);
        }
    }

    public static void updateTeamMemberTimeTag(String str, long j) {
        updateTeamMemberTimeTag(com.netease.nimlib.database.c.b(), str, j);
    }

    public static void clearAllTeams(String str) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.clearAllTeams(str);
        } else {
            TeamDBHelperV1.clearAllTeams(str);
        }
    }

    public static void deleteTeam(String str, String str2) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.deleteTeam(str, str2);
        } else {
            TeamDBHelperV1.deleteTeam(str, str2);
        }
    }

    public static List<String> queryAllTeamId(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryAllTeamId(str) : TeamDBHelperV1.queryAllTeamId(str);
    }

    public static ArrayList<Team> queryAllTeams(String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryAllTeams(str) : TeamDBHelperV1.queryAllTeams(str);
    }

    public static c queryTeam(String str, String str2) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeam(str, str2) : TeamDBHelperV1.queryTeam(str, str2);
    }

    public static ArrayList<Team> queryTeamListById(List<String> list, String str) {
        return com.netease.nimlib.c.m() ? TeamDBHelperV2.queryTeamListById(list, str) : TeamDBHelperV1.queryTeamListById(list, str);
    }

    public static void quitTeam(String str, String str2) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.quitTeam(str, str2);
        } else {
            TeamDBHelperV1.quitTeam(str, str2);
        }
    }

    public static void saveTeams(List<c> list, String str) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.saveTeams(list, str);
        } else {
            TeamDBHelperV1.saveTeams(list, str);
        }
    }

    public static void updateTeamMemberTimeTag(String str, String str2, long j) {
        if (com.netease.nimlib.c.m()) {
            TeamDBHelperV2.updateTeamMemberTimeTag(str, str2, j);
        } else {
            TeamDBHelperV1.updateTeamMemberTimeTag(str, str2, j);
        }
    }

    public static int clearTeamMembers(boolean z, List<String> list) {
        if (com.netease.nimlib.c.m()) {
            return TeamDBHelperV2.clearTeamMembers(z, list);
        }
        return TeamDBHelperV1.clearTeamMembers(z, list);
    }
}
