package com.netease.nimlib.team;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamMember;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.MsgDBHelperB;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class TeamDBHelperV1 {
    private static final String MEMBER_COLUMNS = "tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time";
    private static final String TAG = "TeamDBHelper";
    private static final String TEAM_COLUMNS = "id, name, creator, type, level, valid_flag, count, member_tt, introduce, announcement, config, timetag, extension, create_time, join_mode, member_flag, ext_server, bits, icon, be_invite_mode, invite_mode, update_tinfo_mode, update_custom_mode, all_mute";
    private static final String TEAM_MEMBER_TABLE = "tuser";

    public static void clearAllTeams() {
        clearAllTeams(com.netease.nimlib.database.c.b());
    }

    public static void clearTeamMembers(String str) {
        l.a(str, 0L);
        database().a("update tuser set valid='0' where tid='" + com.netease.nimlib.database.a.c.a(str) + "'");
        StringBuilder sb = new StringBuilder();
        sb.append("clear team  member, tid is ");
        sb.append(str);
        com.netease.nimlib.log.c.b.a.d(TAG, sb.toString());
    }

    private static final com.netease.nimlib.database.b database() {
        return com.netease.nimlib.database.f.a().f();
    }

    public static void deleteTeam(String str) {
        deleteTeam(str, com.netease.nimlib.database.c.b());
    }

    public static void deleteTeamMember(String str, String str2) {
        database().a("update tuser set valid='0' where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(str2) + "'");
        com.netease.nimlib.log.c.b.a.d(TAG, String.format("delete team member tid: %s, account: %s", str, str2));
    }

    public static void deleteTeamMemberDirect(String str, List<f> list) {
        String str2 = "DELETE FROM tuser WHERE tid='" + com.netease.nimlib.database.a.c.a(str) + "' AND (";
        StringBuilder sb = new StringBuilder();
        for (f fVar : list) {
            if (sb.length() != 0) {
                sb.append(" OR account='");
            } else {
                sb.append(" account='");
            }
            sb.append(com.netease.nimlib.database.a.c.a(fVar.getAccount()) + "'");
            if (sb.length() > 10000) {
                sb.append(")");
                database().a(str2 + ((Object) sb));
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            sb.append(")");
            database().a(str2 + ((Object) sb));
        }
        com.netease.nimlib.log.c.b.a.d(TAG, String.format("delete team member direct tid: %s, memberList: %s", str, com.netease.nimlib.o.f.f(list)));
    }

    public static void deleteTeamMembers(String str, List<String> list) {
        com.netease.nimlib.database.b bVarDatabase;
        if (TextUtils.isEmpty(str) || com.netease.nimlib.o.f.c((Collection) list) || (bVarDatabase = database()) == null) {
            return;
        }
        bVarDatabase.f();
        try {
            for (String str2 : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("valid", (Integer) 0);
                bVarDatabase.a(TEAM_MEMBER_TABLE, contentValues, "tid=? and account=?", new String[]{str, str2});
            }
            bVarDatabase.h();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static Set<String> getExistTeamIdById(Set<String> set) {
        HashSet hashSet = new HashSet();
        if (com.netease.nimlib.o.f.c((Collection) set)) {
            return hashSet;
        }
        int size = set.size();
        com.netease.nimlib.log.b.L("getExistTeamIdById idSet = " + set);
        if (size <= 200) {
            getExistTeamIdById(set, hashSet);
        } else {
            int i = size / 200;
            int i2 = size % 200;
            ArrayList arrayList = new ArrayList(set);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * 200;
                int i5 = i4 + 200;
                List listSubList = arrayList.subList(i4, i5);
                com.netease.nimlib.log.b.a("getExistTeamIdById for i = %d,fromIndex = %d,toIndex = %d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
                getExistTeamIdById(listSubList, hashSet);
            }
            if (i2 > 0) {
                int i6 = i * 200;
                int i7 = i2 + i6;
                List listSubList2 = arrayList.subList(i6, i7);
                com.netease.nimlib.log.b.a("getExistTeamIdById lastFromIndex = %d,lastToIndex = %d", Integer.valueOf(i6), Integer.valueOf(i7));
                getExistTeamIdById(listSubList2, hashSet);
            }
        }
        com.netease.nimlib.log.b.L("getExistTeamIdById result = " + hashSet);
        return hashSet;
    }

    public static long getMemberBits(String str) {
        Cursor cursorB = database().b("SELECT bits FROM tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(com.netease.nimlib.e.b()) + "'");
        if (cursorB != null) {
            j = cursorB.moveToNext() ? cursorB.getLong(0) : 0L;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return j;
    }

    public static TeamMemberType getMemberType(String str, String str2) {
        Cursor cursorB = database().b("SELECT type FROM tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(str2) + "'");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return TeamMemberType.typeOfValue(i);
    }

    public static String getTeamMemberJsonStringByAccids(String str, List<String> list) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return new JSONArray().toString();
        }
        String str2 = "SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time FROM tuser WHERE tid = ? AND account IN (" + MsgDBHelperB.repeatPlaceholders(list.size()) + ")";
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.addAll(list);
        Cursor cursorA = database().a(str2, (String[]) arrayList.toArray(new String[0]));
        if (cursorA == null) {
            return new JSONArray().toString();
        }
        JSONArray jSONArrayFromCursorToJsonArray = MsgDBHelper.fromCursorToJsonArray(cursorA);
        cursorA.close();
        return jSONArrayFromCursorToJsonArray.toString();
    }

    private static void insertBatchTeamMembers(List<f> list) {
        try {
            try {
                database().f();
                for (f fVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AgooConstants.MESSAGE_BODY_GROUP, fVar.getTid());
                    contentValues.put("account", fVar.getAccount());
                    contentValues.put("type", Integer.valueOf(fVar.getType().getValue()));
                    contentValues.put("nick", fVar.getTeamNick());
                    contentValues.put("bits", Long.valueOf(fVar.a()));
                    contentValues.put("join_time", Long.valueOf(fVar.getJoinTime()));
                    contentValues.put("valid", Integer.valueOf(fVar.b()));
                    contentValues.put("custom", fVar.c());
                    contentValues.put(MuteMemberAttachment.TAG_MUTE, Integer.valueOf(fVar.isMute() ? 1 : 0));
                    contentValues.put("invitor_accid", fVar.getInvitorAccid());
                    contentValues.put("update_time", Long.valueOf(fVar.getUpdateTime()));
                    database().b(TEAM_MEMBER_TABLE, null, contentValues);
                }
                database().h();
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "insertBatchTeamMembers " + com.netease.nimlib.o.f.f(list), e);
            }
        } finally {
            database().g();
        }
    }

    private static f memberFromCursor(Cursor cursor) {
        f fVar = new f();
        fVar.a(cursor.getString(0));
        fVar.b(cursor.getString(1));
        fVar.a(cursor.getInt(2));
        fVar.c(cursor.getString(3));
        fVar.a(cursor.getLong(4));
        fVar.b(cursor.getLong(5));
        fVar.b(cursor.getInt(6));
        fVar.e(cursor.getString(7));
        fVar.c(cursor.getInt(8));
        fVar.d(cursor.getString(9));
        fVar.c(cursor.getLong(10));
        if (fVar.getUpdateTime() == 0) {
            fVar.c(fVar.getJoinTime());
        }
        return fVar;
    }

    public static void muteTeamMember(String str, String str2, boolean z) {
        database().a("update tuser set mute='" + (z ? 1 : 0) + "' where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(str2) + "'");
        com.netease.nimlib.log.c.b.a.d(TAG, String.format("mute team member, tid=%s, account=%s, mute=%s", str, str2, Boolean.valueOf(z)));
    }

    public static List<String> queryAllTeamId() {
        return queryAllTeamId(com.netease.nimlib.database.c.b());
    }

    public static ArrayList<Team> queryAllTeams() {
        return queryAllTeams(com.netease.nimlib.database.c.b());
    }

    public static Set<String> queryMemberAccountList(String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorB = database().b("SELECT account from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and valid='1' ORDER BY join_time ASC");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                hashSet.add(cursorB.getString(0));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member account list , tid = " + str + " , account size = " + hashSet.size());
        return hashSet;
    }

    public static List<f> queryMemberByIds(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account in (");
            boolean z = true;
            for (String str2 : list) {
                if (!z) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("'");
                sb.append(com.netease.nimlib.database.a.c.a(str2));
                sb.append("'");
                z = false;
            }
            sb.append(")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    arrayList.add(memberFromCursor(cursorB));
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
            com.netease.nimlib.log.c.b.a.d(TAG, "queryMemberByIds, tid = " + str + " , member size = " + arrayList.size());
        }
        return arrayList;
    }

    public static int queryMemberCount(String str) {
        Cursor cursorB = database().b("SELECT COUNT(*) from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and valid='1'");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return i;
    }

    public static ArrayList<f> queryMemberList(String str) {
        ArrayList<f> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and valid='1' ORDER BY join_time ASC");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member list , tid = " + str + " , member size = " + arrayList.size());
        return arrayList;
    }

    public static List<f> queryMemberListByAccids(String str, List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and valid='1' and account in (");
            boolean z = true;
            for (String str2 : list) {
                if (!z) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("'");
                sb.append(com.netease.nimlib.database.a.c.a(str2));
                sb.append("'");
                z = false;
            }
            sb.append(")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    arrayList.add(memberFromCursor(cursorB));
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
            com.netease.nimlib.log.c.b.a.d(TAG, "query member list , tid = " + str + " , member size = " + arrayList.size());
        }
        return arrayList;
    }

    public static List<f> queryMemberListByServerTeamMembers(List<f> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            com.netease.nimlib.log.b.L("queryMemberListByServerTeamMembers memberList.size = " + size);
            if (size <= 100) {
                queryMemberListByServerTeamMembers(list, arrayList);
            } else {
                int i = size / 100;
                int i2 = size % 100;
                for (int i3 = 0; i3 < i; i3++) {
                    int i4 = i3 * 100;
                    int i5 = i4 + 100;
                    List<f> listSubList = list.subList(i4, i5);
                    com.netease.nimlib.log.b.a("queryMemberListByServerTeamMembers for i = %d,fromIndex = %d,toIndex = %d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
                    queryMemberListByServerTeamMembers(listSubList, arrayList);
                }
                if (i2 > 0) {
                    int i6 = i * 100;
                    int i7 = i2 + i6;
                    List<f> listSubList2 = list.subList(i6, i7);
                    com.netease.nimlib.log.b.a("queryMemberListByServerTeamMembers lastFromIndex = %d,lastToIndex = %d", Integer.valueOf(i6), Integer.valueOf(i7));
                    queryMemberListByServerTeamMembers(listSubList2, arrayList);
                }
            }
            com.netease.nimlib.log.c.b.a.d(TAG, "queryMemberListByServerTeamMembers , result size = " + arrayList.size());
        }
        return arrayList;
    }

    public static Map<String, f> queryMemberMapByAccids(String str, List<String> list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and valid='1' and account in (");
            boolean z = true;
            for (String str2 : list) {
                if (!z) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("'");
                sb.append(com.netease.nimlib.database.a.c.a(str2));
                sb.append("'");
                z = false;
            }
            sb.append(")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    f fVarMemberFromCursor = memberFromCursor(cursorB);
                    map.put(fVarMemberFromCursor.getAccount(), fVarMemberFromCursor);
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
            com.netease.nimlib.log.c.b.a.d(TAG, "query member list , tid = " + str + " , result size = " + map.size());
        }
        return map;
    }

    public static long queryMemberTimetag(String str) {
        Cursor cursorB = database().b("SELECT member_tt from team where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            j = cursorB.moveToNext() ? cursorB.getLong(0) : 0L;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return j;
    }

    public static ArrayList<TeamMember> queryMutedMemberList(String str) {
        ArrayList<TeamMember> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and valid='1' and mute='1'");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static c queryTeam(String str) {
        return queryTeam(str, com.netease.nimlib.database.c.b());
    }

    public static int queryTeamCount() {
        Cursor cursorB = database().b("SELECT COUNT(*) from team where valid_flag='1' and member_flag='1'");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return i;
    }

    public static int queryTeamCountByType(TeamTypeEnum teamTypeEnum) {
        Cursor cursorB = database().b("SELECT COUNT(*) from team where valid_flag='1' and member_flag='1' and type='" + teamTypeEnum.getValue() + "'");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return i;
    }

    public static ArrayList<String> queryTeamIdByName(String str) {
        String str2 = "SELECT id from team where name='" + com.netease.nimlib.database.a.c.a(str) + "'";
        ArrayList<String> arrayList = new ArrayList<>();
        Cursor cursorB = database().b(str2);
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static ArrayList<Team> queryTeamListById(List<String> list) {
        return queryTeamListById(list, com.netease.nimlib.database.c.b());
    }

    public static ArrayList<Team> queryTeamListByType(TeamTypeEnum teamTypeEnum) {
        ArrayList<Team> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT id, name, creator, type, level, valid_flag, count, member_tt, introduce, announcement, config, timetag, extension, create_time, join_mode, member_flag, ext_server, bits, icon, be_invite_mode, invite_mode, update_tinfo_mode, update_custom_mode, all_mute from team where valid_flag='1' and member_flag='1' and type='" + teamTypeEnum.getValue() + "'");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(teamFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static f queryTeamMember(String str, String str2) {
        Cursor cursorB = database().b("SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(str2) + "'");
        if (cursorB != null) {
            fVarMemberFromCursor = cursorB.moveToNext() ? memberFromCursor(cursorB) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return fVarMemberFromCursor;
    }

    public static String queryTeamName(String str) {
        Cursor cursorB = database().b("SELECT name from team where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            string = cursorB.moveToNext() ? cursorB.getString(0) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return string;
    }

    public static void quitTeam(String str) {
        quitTeam(str, com.netease.nimlib.database.c.b());
    }

    public static void refreshAllTeamMembers(String str, List<f> list, List<f> list2) {
        database().f();
        try {
            saveTeamMembers(list);
            deleteTeamMemberDirect(str, list2);
            database().h();
        } finally {
            try {
            } finally {
            }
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
        saveTeamMembersA(list);
    }

    public static void saveTeamMembersA(List<f> list) {
        StringBuilder sb = new StringBuilder();
        for (f fVar : list) {
            if (sb.length() == 0) {
                sb.append(" select '");
            } else {
                sb.append(" union select '");
            }
            sb.append(com.netease.nimlib.database.a.c.a(fVar.getTid()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(fVar.getAccount()));
            sb.append("','");
            sb.append(fVar.getType().getValue());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(fVar.getTeamNick()));
            sb.append("','");
            sb.append(fVar.a());
            sb.append("','");
            sb.append(fVar.getJoinTime());
            sb.append("','");
            sb.append(fVar.b());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(fVar.c()));
            sb.append("','");
            sb.append(fVar.isMute() ? 1 : 0);
            sb.append("','");
            sb.append(fVar.getInvitorAccid());
            sb.append("','");
            sb.append(fVar.getUpdateTime());
            sb.append("'");
            if (sb.length() > 10000) {
                database().a("INSERT OR REPLACE INTO tuser (tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time)" + ((Object) sb));
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            database().a("INSERT OR REPLACE INTO tuser (tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time)" + ((Object) sb));
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "save team members: count=" + list.size());
    }

    public static void saveTeamMembersB(List<f> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 200;
            insertBatchTeamMembers(list.subList(i, Math.min(i2, size)));
            i = i2;
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "save team members: count=" + list.size());
    }

    public static void saveTeams(List<c> list) {
        saveTeams(list, com.netease.nimlib.database.c.b());
    }

    public static void saveTeamsV2(List<c> list, String str) {
        com.netease.nimlib.database.b bVarDatabase;
        if (list == null || list.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = com.netease.nimlib.database.c.b();
        }
        com.netease.nimlib.database.b bVar = null;
        try {
            try {
                bVarDatabase = database();
            } catch (Throwable th) {
                th = th;
            }
            if (bVarDatabase == null) {
                if (bVarDatabase != null) {
                    try {
                        bVarDatabase.g();
                        return;
                    } catch (Throwable th2) {
                        com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th2);
                        return;
                    }
                }
                return;
            }
            try {
                bVarDatabase.f();
                for (c cVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", cVar.getId());
                    contentValues.put("name", cVar.getName());
                    contentValues.put("creator", cVar.getCreator());
                    contentValues.put("type", Integer.valueOf(cVar.getType().getValue()));
                    contentValues.put(MapBundleKey.MapObjKey.OBJ_LEVEL, Integer.valueOf(cVar.a()));
                    contentValues.put("valid_flag", Integer.valueOf(cVar.b()));
                    contentValues.put("count", Integer.valueOf(cVar.getMemberCount()));
                    contentValues.put("member_tt", Long.valueOf(cVar.d()));
                    contentValues.put("introduce", cVar.getIntroduce());
                    contentValues.put("announcement", cVar.getAnnouncement());
                    contentValues.put("config", cVar.f());
                    contentValues.put("timetag", Long.valueOf(cVar.c()));
                    contentValues.put("extension", cVar.getExtension());
                    contentValues.put("create_time", Long.valueOf(cVar.getCreateTime()));
                    contentValues.put("join_mode", Integer.valueOf(cVar.getVerifyType().getValue()));
                    contentValues.put("member_flag", Integer.valueOf(cVar.e()));
                    contentValues.put("ext_server", cVar.getExtServer());
                    contentValues.put("bits", Long.valueOf(cVar.g()));
                    contentValues.put(RemoteMessageConst.Notification.ICON, cVar.getIcon());
                    contentValues.put("be_invite_mode", Integer.valueOf(cVar.getTeamBeInviteMode().getValue()));
                    contentValues.put("invite_mode", Integer.valueOf(cVar.getTeamInviteMode().getValue()));
                    contentValues.put("update_tinfo_mode", Integer.valueOf(cVar.getTeamUpdateMode().getValue()));
                    contentValues.put("update_custom_mode", Integer.valueOf(cVar.getTeamExtensionUpdateMode().getValue()));
                    contentValues.put("all_mute", Integer.valueOf(cVar.getMuteMode().getValue()));
                    bVarDatabase.c(str, null, contentValues);
                }
                bVarDatabase.h();
                bVarDatabase.g();
            } catch (Throwable th3) {
                th = th3;
                bVar = bVarDatabase;
                try {
                    com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 error" + th, th);
                    if (bVar != null) {
                        bVar.g();
                    }
                } catch (Throwable th4) {
                    if (bVar != null) {
                        try {
                            bVar.g();
                        } catch (Throwable th5) {
                            com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th5);
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th6);
        }
    }

    public static List<Team> searchTeamsByKeyword(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorB = database().b("SELECT id, name, creator, type, level, valid_flag, count, member_tt, introduce, announcement, config, timetag, extension, create_time, join_mode, member_flag, ext_server, bits, icon, be_invite_mode, invite_mode, update_tinfo_mode, update_custom_mode, all_mute from " + com.netease.nimlib.database.c.b() + " where valid_flag='1' and member_flag='1' and name like " + com.netease.nimlib.database.a.c.b(str));
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(teamFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    private static c teamFromCursor(Cursor cursor) {
        c cVar = new c();
        cVar.a(cursor.getString(0));
        cVar.b(cursor.getString(1));
        cVar.c(cursor.getString(2));
        cVar.a(cursor.getInt(3));
        cVar.b(cursor.getInt(4));
        cVar.c(cursor.getInt(5));
        cVar.d(cursor.getInt(6));
        cVar.b(cursor.getLong(7));
        cVar.d(cursor.getString(8));
        cVar.e(cursor.getString(9));
        cVar.f(cursor.getString(10));
        cVar.a(cursor.getLong(11));
        cVar.setExtension(cursor.getString(12));
        cVar.c(cursor.getLong(13));
        cVar.e(cursor.getInt(14));
        cVar.f(cursor.getInt(15));
        cVar.g(cursor.getString(16));
        cVar.d(cursor.getLong(17));
        cVar.h(cursor.getString(18));
        cVar.h(cursor.getInt(19));
        cVar.g(cursor.getInt(20));
        cVar.i(cursor.getInt(21));
        cVar.j(cursor.getInt(22));
        cVar.k(cursor.getInt(23));
        c.a(cVar, getMemberBits(cVar.getId()));
        return cVar;
    }

    public static void updateTeamMemberInvitor(String str, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        database().f();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                database().a("update tuser set invitor_accid='" + com.netease.nimlib.database.a.c.a(entry.getValue()) + "' where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(entry.getKey()) + "'");
            }
            database().h();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void updateTeamMemberTimeTag(String str, long j) {
        updateTeamMemberTimeTag(com.netease.nimlib.database.c.b(), str, j);
    }

    public static void clearAllTeams(String str) {
        database().a("DELETE FROM " + str);
        com.netease.nimlib.log.c.b.a.d(TAG, "clear all teams");
    }

    public static void deleteTeam(String str, String str2) {
        database().a("UPDATE " + str2 + " set valid_flag='0' where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        StringBuilder sb = new StringBuilder();
        sb.append("delete ");
        sb.append(str2);
        sb.append(" id = ");
        sb.append(str);
        com.netease.nimlib.log.c.b.a.d(TAG, sb.toString());
    }

    public static List<String> queryAllTeamId(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorB = database().b("SELECT id from " + str);
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static ArrayList<Team> queryAllTeams(String str) {
        ArrayList<Team> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT id, name, creator, type, level, valid_flag, count, member_tt, introduce, announcement, config, timetag, extension, create_time, join_mode, member_flag, ext_server, bits, icon, be_invite_mode, invite_mode, update_tinfo_mode, update_custom_mode, all_mute from " + str + " where valid_flag='1' and member_flag='1'");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(teamFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static c queryTeam(String str, String str2) {
        Cursor cursorB = database().b("SELECT id, name, creator, type, level, valid_flag, count, member_tt, introduce, announcement, config, timetag, extension, create_time, join_mode, member_flag, ext_server, bits, icon, be_invite_mode, invite_mode, update_tinfo_mode, update_custom_mode, all_mute from " + str2 + " where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            cVarTeamFromCursor = cursorB.moveToNext() ? teamFromCursor(cursorB) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return cVarTeamFromCursor;
    }

    public static ArrayList<Team> queryTeamListById(List<String> list, String str) {
        ArrayList<Team> arrayList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append(TEAM_COLUMNS);
            sb.append(" from ");
            sb.append(str);
            sb.append(" where id in ('");
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    arrayList.add(teamFromCursor(cursorB));
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
        }
        return arrayList;
    }

    public static void quitTeam(String str, String str2) {
        database().a("UPDATE " + str2 + " set member_flag='0' where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        StringBuilder sb = new StringBuilder();
        sb.append("quit team id = ");
        sb.append(str);
        com.netease.nimlib.log.c.b.a.d(TAG, sb.toString());
    }

    public static void saveTeams(List<c> list, String str) {
        if (com.netease.nimlib.c.m()) {
            saveTeamsV2(list, str);
            return;
        }
        String str2 = "INSERT OR REPLACE INTO " + str + " (" + TEAM_COLUMNS + ")";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            c cVar = list.get(i);
            if (sb.length() == 0) {
                sb.append(" select '");
            } else {
                sb.append(" union select '");
            }
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getId()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getName()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getCreator()));
            sb.append("','");
            sb.append(cVar.getType().getValue());
            sb.append("','");
            sb.append(cVar.a());
            sb.append("','");
            sb.append(cVar.b());
            sb.append("','");
            sb.append(cVar.getMemberCount());
            sb.append("','");
            sb.append(cVar.d());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getIntroduce()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getAnnouncement()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.f()));
            sb.append("','");
            sb.append(cVar.c());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getExtension()));
            sb.append("','");
            sb.append(cVar.getCreateTime());
            sb.append("','");
            sb.append(cVar.getVerifyType().getValue());
            sb.append("','");
            sb.append(cVar.e());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getExtServer()));
            sb.append("','");
            sb.append(cVar.g());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getIcon()));
            sb.append("','");
            sb.append(cVar.getTeamBeInviteMode().getValue());
            sb.append("','");
            sb.append(cVar.getTeamInviteMode().getValue());
            sb.append("','");
            sb.append(cVar.getTeamUpdateMode().getValue());
            sb.append("','");
            sb.append(cVar.getTeamExtensionUpdateMode().getValue());
            sb.append("','");
            sb.append(cVar.getMuteMode().getValue());
            sb.append("'");
            if (sb.length() > 10000) {
                database().a(str2 + ((Object) sb));
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            database().a(str2 + ((Object) sb));
        }
    }

    public static void updateTeamMemberTimeTag(String str, String str2, long j) {
        database().a("UPDATE " + str + " set member_tt='" + j + "' where id='" + com.netease.nimlib.database.a.c.a(str2) + "'");
    }

    public static int clearTeamMembers(boolean z, List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("DELETE FROM tuser WHERE ");
            if (!z) {
                sb.append("account!='");
                sb.append(com.netease.nimlib.database.a.c.a(com.netease.nimlib.e.b()));
                sb.append("' AND ");
            }
            sb.append("tid in ('");
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            String strB = com.netease.nimlib.e.b();
            String strJ = database().j();
            if (strB != null && strJ != null && !strB.equals(strJ)) {
                com.netease.nimlib.log.c.b.a.d(TAG, "clearTeamMembers, account not match, db uid=" + strJ + ", cache uid=" + strB);
                return -1;
            }
            database().a(sb.toString());
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("clear team members, tidList: %s", com.netease.nimlib.o.f.f(list)));
        }
        return 0;
    }

    private static List<f> queryMemberListByServerTeamMembers(List<f> list, List<f> list2) {
        if (list != null && !list.isEmpty()) {
            String[] strArr = new String[list.size() * 2];
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                if (i != 0) {
                    sb.append(" OR ");
                }
                sb.append("(tid = ? AND account = ?)");
                f fVar = list.get(i);
                int i2 = i * 2;
                strArr[i2] = fVar.getTid();
                strArr[i2 + 1] = fVar.getAccount();
            }
            String str = "SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time from tuser where " + ((CharSequence) sb);
            com.netease.nimlib.log.b.L("queryMemberListByServerTeamMembers sql = " + str);
            Cursor cursorA = database().a(str, strArr);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    list2.add(memberFromCursor(cursorA));
                }
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
            }
            com.netease.nimlib.log.b.a("queryMemberListByServerTeamMembers result", list2);
        }
        return list2;
    }

    private static Set<String> getExistTeamIdById(Collection<String> collection, Set<String> set) {
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT id from ");
            sb.append(com.netease.nimlib.database.c.b());
            sb.append(" where id in ('");
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            com.netease.nimlib.log.b.L("getExistTeamIdById sql = " + ((Object) sb));
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    set.add(cursorB.getString(0));
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
        }
        return set;
    }
}
