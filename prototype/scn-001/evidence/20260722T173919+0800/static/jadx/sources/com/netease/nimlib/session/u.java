package com.netease.nimlib.session;

import android.text.TextUtils;
import android.util.Pair;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.user.UserInfoDBHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f16735a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.netease.nimlib.session.u$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16736a;

        static {
            int[] iArr = new int[SessionTypeEnum.values().length];
            f16736a = iArr;
            try {
                iArr[SessionTypeEnum.P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16736a[SessionTypeEnum.Team.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16736a[SessionTypeEnum.SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final u f16737a = new u();
    }

    private String c(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        return sessionTypeEnum.name() + HXBridgeUtil.UNDERLINE_STR + str + HXBridgeUtil.UNDERLINE_STR + str2;
    }

    public void a() {
        this.f16735a.clear();
        Map<String, String> mapQueryAllSenderNick = MsgDBHelper.queryAllSenderNick();
        if (!mapQueryAllSenderNick.isEmpty()) {
            this.f16735a.putAll(mapQueryAllSenderNick);
        }
        b();
        com.netease.nimlib.log.c.b.a.c("SenderNickCache", "SenderNickCache init, cache size=" + this.f16735a.size());
    }

    public void b() {
        com.netease.nimlib.user.b bVarQueryUserInfo = UserInfoDBHelper.queryUserInfo(com.netease.nimlib.e.b());
        if (bVarQueryUserInfo != null) {
            a(bVarQueryUserInfo.getAccount(), bVarQueryUserInfo.getName());
        }
    }

    public static u c() {
        return a.f16737a;
    }

    public String b(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || sessionTypeEnum == null) {
            return null;
        }
        if (sessionTypeEnum != SessionTypeEnum.P2P) {
            String str3 = this.f16735a.get(c(str, sessionTypeEnum, str2));
            if (str3 != null) {
                return str3;
            }
            String str4 = this.f16735a.get(a(sessionTypeEnum, str2));
            if (str4 != null) {
                return str4;
            }
        } else {
            String str5 = this.f16735a.get(a(sessionTypeEnum, str2));
            if (str5 != null) {
                return str5;
            }
        }
        return this.f16735a.get(str2);
    }

    public String a(String str, SessionTypeEnum sessionTypeEnum, String str2) {
        com.netease.nimlib.user.b bVarQueryUserInfo;
        com.netease.nimlib.user.b bVarQueryUserInfo2;
        int i = AnonymousClass1.f16736a[sessionTypeEnum.ordinal()];
        if (i == 1) {
            com.netease.nimlib.user.b bVarQueryUserInfo3 = UserInfoDBHelper.queryUserInfo(str2);
            if (bVarQueryUserInfo3 != null) {
                return bVarQueryUserInfo3.getName();
            }
        } else {
            if (i == 2) {
                String strQueryTeamMemberNick = TeamDBHelper.queryTeamMemberNick(str, str2);
                return (!TextUtils.isEmpty(strQueryTeamMemberNick) || (bVarQueryUserInfo = UserInfoDBHelper.queryUserInfo(str2)) == null) ? strQueryTeamMemberNick : bVarQueryUserInfo.getName();
            }
            if (i == 3) {
                String strQueryTeamMemberNick2 = SuperTeamDBHelper.queryTeamMemberNick(str, str2);
                return (!TextUtils.isEmpty(strQueryTeamMemberNick2) || (bVarQueryUserInfo2 = UserInfoDBHelper.queryUserInfo(str2)) == null) ? strQueryTeamMemberNick2 : bVarQueryUserInfo2.getName();
            }
        }
        return null;
    }

    private boolean b(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (this.f16735a.containsKey(str)) {
            return !this.f16735a.get(str).equals(str2);
        }
        return true;
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (b(str, str2)) {
            com.netease.nimlib.log.c.b.a.c("SenderNickCache", "old updateSenderNick account = " + str + ",nick = " + str2);
            MsgDBHelper.saveSenderNick(str, str2);
            this.f16735a.put(str, str2);
        }
    }

    public void a(List<IMMessageImpl> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        HashMap map = new HashMap(list.size() * 2);
        for (IMMessageImpl iMMessageImpl : list) {
            Pair<String, String> pairA = a(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType(), iMMessageImpl.getFromAccount(), iMMessageImpl.getMsgFromNick(), false);
            if (pairA != null) {
                map.put(pairA.first, pairA.second);
            }
        }
        if (map.size() != 0) {
            MsgDBHelper.saveSenderNickMap(map);
        }
    }

    public Pair<String, String> a(String str, SessionTypeEnum sessionTypeEnum, String str2, String str3, boolean z) {
        if (str2 != null && str3 != null && str != null && sessionTypeEnum != null) {
            String strA = a(sessionTypeEnum, str2);
            String str4 = this.f16735a.get(strA);
            if (sessionTypeEnum == SessionTypeEnum.P2P) {
                if (str2.equals(com.netease.nimlib.e.b())) {
                    return null;
                }
                if (str4 != null && str4.equals(str3)) {
                    return null;
                }
                com.netease.nimlib.log.c.b.a.c("SenderNickCache", "1 new updateSenderNick sessionType = " + sessionTypeEnum + ",key = " + strA + ",nick = " + str3);
                if (z) {
                    MsgDBHelper.saveSenderNick(strA, str3);
                }
                this.f16735a.put(strA, str3);
                return new Pair<>(strA, str3);
            }
            String strC = c(str, sessionTypeEnum, str2);
            String str5 = this.f16735a.get(strC);
            if (str5 != null) {
                if (str5.equals(str3)) {
                    return null;
                }
                com.netease.nimlib.log.c.b.a.c("SenderNickCache", "3 new updateSenderNick sessionType = " + sessionTypeEnum + ",key = " + strC + ",nick = " + str3);
                if (z) {
                    MsgDBHelper.saveSenderNick(strC, str3);
                }
                this.f16735a.put(strC, str3);
                return new Pair<>(strC, str3);
            }
            String strA2 = a(sessionTypeEnum, str2);
            String str6 = this.f16735a.get(strA2);
            if (str6 == null) {
                com.netease.nimlib.log.c.b.a.c("SenderNickCache", "4 new updateSenderNick sessionType = " + sessionTypeEnum + ",key = " + strA2 + ",nick = " + str3);
                if (z) {
                    MsgDBHelper.saveSenderNick(strA2, str3);
                }
                this.f16735a.put(strA2, str3);
                return new Pair<>(strA2, str3);
            }
            if (!str6.equals(str3)) {
                com.netease.nimlib.log.c.b.a.c("SenderNickCache", "5 new updateSenderNick sessionType = " + sessionTypeEnum + ",key = " + strC + ",nick = " + str3);
                if (z) {
                    MsgDBHelper.saveSenderNick(strC, str3);
                }
                this.f16735a.put(strC, str3);
                return new Pair<>(strC, str3);
            }
        }
        return null;
    }

    private String a(SessionTypeEnum sessionTypeEnum, String str) {
        return sessionTypeEnum.name() + HXBridgeUtil.UNDERLINE_STR + str;
    }
}
