package com.netease.nimlib.team;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamTypeEnum;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamMember;
import com.netease.nimlib.team.TeamDBHelperV2;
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

/* JADX INFO: loaded from: classes4.dex */
public class TeamDBHelperV2 {
    private static final String TAG = "TeamDBHelper";

    public static void clearAllTeams() {
        clearAllTeams("team");
    }

    public static void clearTeamMembers(String str) {
        l.a(str, 0L);
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", "tuser", "valid", AgooConstants.MESSAGE_BODY_GROUP), new Object[]{0, str});
            com.netease.nimlib.log.c.b.a.d(TAG, "clear team  member, tid is " + str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "clearTeamMembers error", th);
            throw th;
        }
    }

    private static final com.netease.nimlib.database.b database() {
        return com.netease.nimlib.database.f.a().f();
    }

    public static void deleteTeam(String str) {
        deleteTeam(str, "team");
    }

    public static void deleteTeamMember(String str, String str2) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=? and %s=?", "tuser", "valid", AgooConstants.MESSAGE_BODY_GROUP, "account"), new Object[]{0, str, str2});
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("delete team member tid: %s, account: %s", str, str2));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteTeamMember error", th);
            throw th;
        }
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
                bVarDatabase.a("tuser", contentValues, "tid=? and account=?", new String[]{str, str2});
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
        com.netease.nimlib.log.c.b.a.d(TAG, "get member bits, tid is " + str + ", bits is " + j);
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
                    database().b("tuser", null, contentValues);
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
        try {
            String str3 = String.format("UPDATE %s SET %s=? WHERE %s=? and %s=?", "tuser", MuteMemberAttachment.TAG_MUTE, AgooConstants.MESSAGE_BODY_GROUP, "account");
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(z ? 1 : 0);
            objArr[1] = str;
            objArr[2] = str2;
            database().a(str3, objArr);
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("mute team member, tid=%s, account=%s, mute=%s", str, str2, Boolean.valueOf(z)));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "muteTeamMember error", th);
            throw th;
        }
    }

    public static List<String> queryAllTeamId() {
        return queryAllTeamId("team");
    }

    public static ArrayList<Team> queryAllTeams() {
        return queryAllTeams("team");
    }

    public static Set<String> queryMemberAccountList(String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorB = database().b("SELECT account from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 ORDER BY join_time ASC");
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
            sb.append("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "'  and account in (");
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
        Cursor cursorB = database().b("SELECT COUNT(*) from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1");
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
        Cursor cursorB = database().b("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 ORDER BY join_time ASC");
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
            sb.append("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 and account in (");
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
            sb.append("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 and account in (");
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
        com.netease.nimlib.log.c.b.a.d(TAG, "query member timetag tid = " + str + ", timetag = " + j);
        return j;
    }

    public static ArrayList<TeamMember> queryMutedMemberList(String str) {
        ArrayList<TeamMember> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 and CAST(" + MuteMemberAttachment.TAG_MUTE + " AS INTEGER)=1");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query muted member list , tid = " + str + " , member size = " + arrayList.size());
        return arrayList;
    }

    public static c queryTeam(String str) {
        return queryTeam(str, "team");
    }

    public static int queryTeamCount() {
        Cursor cursorB = database().b("SELECT COUNT(*) from team where CAST(valid_flag AS  )= 1 and CAST(member_flag AS INTEGER)= 1");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team count = " + i);
        return i;
    }

    public static int queryTeamCountByType(TeamTypeEnum teamTypeEnum) {
        Cursor cursorB = database().b("SELECT COUNT(*) from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and CAST(type AS INTEGER)= " + teamTypeEnum.getValue());
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team count by type = " + i);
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
        com.netease.nimlib.log.c.b.a.d(TAG, "query team id by name name = " + str + ", idList = " + arrayList);
        return arrayList;
    }

    public static ArrayList<Team> queryTeamListById(List<String> list) {
        return queryTeamListById(list, "team");
    }

    public static ArrayList<Team> queryTeamListByType(TeamTypeEnum teamTypeEnum) {
        ArrayList<Team> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and CAST(type AS INTEGER)= " + teamTypeEnum.getValue());
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(teamFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team list by type size = " + arrayList.size());
        return arrayList;
    }

    public static Map<String, c> queryTeamMapById(Collection<String> collection, final String str) {
        final HashMap map = new HashMap();
        if (collection != null && !collection.isEmpty()) {
            com.netease.nimlib.o.f.a(collection, 200, new f.a() { // from class: zs3
                @Override // com.netease.nimlib.o.f.a
                public final void callback(Object obj) {
                    TeamDBHelperV2.queryTeamMapById((Collection) obj, str, map);
                }
            });
            com.netease.nimlib.log.c.b.a.d(TAG, "query team map by id size = " + map.size());
        }
        return map;
    }

    public static f queryTeamMember(String str, String str2) {
        Cursor cursorB = database().b("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(str2) + "'");
        if (cursorB != null) {
            fVarMemberFromCursor = cursorB.moveToNext() ? memberFromCursor(cursorB) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member , tid = " + str + " , account = " + str2 + " , member = " + fVarMemberFromCursor);
        return fVarMemberFromCursor;
    }

    public static String queryTeamMemberNick(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(AgooConstants.MESSAGE_BODY_GROUP);
        sb.append(" = ? AND ");
        sb.append("account");
        sb.append(" = ?)");
        Cursor cursorA = database().a("SELECT nick from tuser where " + ((CharSequence) sb), new String[]{str, str2});
        if (cursorA != null) {
            string = cursorA.moveToNext() ? cursorA.getString(0) : null;
            if (!cursorA.isClosed()) {
                cursorA.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team member nick , tid = " + str + " , account = " + str2 + " , nick = " + string);
        return string;
    }

    public static String queryTeamName(String str) {
        Cursor cursorB = database().b("SELECT name from team where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            string = cursorB.moveToNext() ? cursorB.getString(0) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team name id = " + str + ", name = " + string);
        return string;
    }

    public static Map<String, Long> queryTeamTimeTagMapById(Collection<String> collection, final String str) {
        final HashMap map = new HashMap();
        if (collection != null && !collection.isEmpty()) {
            com.netease.nimlib.o.f.a(collection, 200, new f.a() { // from class: ys3
                @Override // com.netease.nimlib.o.f.a
                public final void callback(Object obj) {
                    TeamDBHelperV2.queryTeamTimeTagMapById((Collection) obj, str, map);
                }
            });
            com.netease.nimlib.log.c.b.a.d(TAG, "query team time tag by id size = " + map.size());
        }
        return map;
    }

    public static void quitTeam(String str) {
        quitTeam(str, "team");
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
        saveTeamMembersB(list);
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
        saveTeams(list, "team");
    }

    private static void saveTeamsV2(List<c> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "team";
        }
        com.netease.nimlib.database.b bVar = null;
        try {
            com.netease.nimlib.database.b bVarDatabase = database();
            if (bVarDatabase == null) {
                if (bVarDatabase != null) {
                    try {
                        bVarDatabase.g();
                        return;
                    } catch (Throwable th) {
                        com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th);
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
                try {
                    bVarDatabase.g();
                } catch (Throwable th2) {
                    com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th2);
                }
            } catch (Throwable th3) {
                th = th3;
                bVar = bVarDatabase;
                try {
                    com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 error" + th, th);
                    throw th;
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
            th = th6;
        }
    }

    public static List<Team> searchTeamsByKeyword(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorB = database().b("SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and name like " + com.netease.nimlib.database.a.c.b(str));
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
                database().a(String.format("UPDATE %s SET %s=? WHERE %s=? and %s=?", "tuser", "invitor_accid", AgooConstants.MESSAGE_BODY_GROUP, "account"), new Object[]{entry.getValue(), str, entry.getKey()});
            }
            database().h();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void updateTeamMemberTimeTag(String str, long j) {
        updateTeamMemberTimeTag("team", str, j);
    }

    public static void clearAllTeams(String str) {
        try {
            database().a("DELETE FROM " + str);
            com.netease.nimlib.log.c.b.a.d(TAG, "clear all teams");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "clearAllTeams error", th);
            throw th;
        }
    }

    public static void deleteTeam(String str, String str2) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", str2, "valid_flag", "id"), new Object[]{0, str});
            com.netease.nimlib.log.c.b.a.d(TAG, "delete team id = " + str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteTeam error", th);
            throw th;
        }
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
        com.netease.nimlib.log.c.b.a.d(TAG, "query all team id size = " + arrayList.size());
        return arrayList;
    }

    public static ArrayList<Team> queryAllTeams(String str) {
        ArrayList<Team> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from " + str + " where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 ");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(teamFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query all teams size = " + arrayList.size());
        return arrayList;
    }

    public static c queryTeam(String str, String str2) {
        Cursor cursorB = database().b("SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from " + str2 + " where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            cVarTeamFromCursor = cursorB.moveToNext() ? teamFromCursor(cursorB) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team id = " + str + ", team = " + cVarTeamFromCursor);
        return cVarTeamFromCursor;
    }

    public static ArrayList<Team> queryTeamListById(List<String> list, String str) {
        ArrayList<Team> arrayList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append("id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute");
            sb.append(" from ");
            sb.append(str);
            sb.append(" where ");
            sb.append("id");
            sb.append(" in ('");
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
            com.netease.nimlib.log.c.b.a.d(TAG, "query team list by id size = " + arrayList.size());
        }
        return arrayList;
    }

    public static void quitTeam(String str, String str2) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", str2, "member_flag", "id"), new Object[]{0, str});
            com.netease.nimlib.log.c.b.a.d(TAG, "quit team id = " + str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "quitTeam error", th);
            throw th;
        }
    }

    public static void saveTeams(List<c> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "team";
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 200;
            saveTeamsV2(list.subList(i, Math.min(i2, size)), str);
            i = i2;
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "save teams count = " + size);
    }

    public static void updateTeamMemberTimeTag(String str, String str2, long j) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", str, "member_tt", "id"), new Object[]{Long.valueOf(j), str2});
            com.netease.nimlib.log.c.b.a.d(TAG, "updateTeamMemberTimeTag team id = " + str2 + ", timeTag = " + j);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "updateTeamMemberTimeTag error", th);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, c> queryTeamMapById(Collection<String> collection, String str, Map<String, c> map) {
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append("id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute");
            sb.append(" from ");
            sb.append(str);
            sb.append(" where ");
            sb.append("id");
            sb.append(" in ('");
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    c cVarTeamFromCursor = teamFromCursor(cursorB);
                    map.put(cVarTeamFromCursor.getId(), cVarTeamFromCursor);
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, Long> queryTeamTimeTagMapById(Collection<String> collection, String str, Map<String, Long> map) {
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append("id");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("timetag");
            sb.append(" from ");
            sb.append(str);
            sb.append(" where ");
            sb.append("id");
            sb.append(" in ('");
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    map.put(cursorB.getString(0), Long.valueOf(cursorB.getLong(1)));
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
        }
        return map;
    }

    public static int clearTeamMembers(boolean z, List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("DELETE FROM tuser WHERE ");
            if (!z) {
                sb.append("account");
                sb.append("!='");
                sb.append(com.netease.nimlib.database.a.c.a(com.netease.nimlib.e.b()));
                sb.append("' AND ");
            }
            sb.append(AgooConstants.MESSAGE_BODY_GROUP);
            sb.append(" in ('");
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
        String[] strArr = new String[list.size() * 2];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                sb.append(" OR ");
            }
            sb.append("(");
            sb.append(AgooConstants.MESSAGE_BODY_GROUP);
            sb.append(" = ? AND ");
            sb.append("account");
            sb.append(" = ?)");
            f fVar = list.get(i);
            int i2 = i * 2;
            strArr[i2] = fVar.getTid();
            strArr[i2 + 1] = fVar.getAccount();
        }
        String str = "SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from tuser where " + ((CharSequence) sb);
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
        return list2;
    }

    private static Set<String> getExistTeamIdById(Collection<String> collection, Set<String> set) {
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append("id");
            sb.append(" from ");
            sb.append("team");
            sb.append(" where ");
            sb.append("id");
            sb.append(" in ('");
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
