package com.netease.nimlib.superteam;

import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f16750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f16751b;

    public static b a(String str, String str2, boolean z) {
        a(str, z);
        b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(str);
        com.netease.nimlib.i.c.b(bVarQuerySuperTeam, str2);
        return bVarQuerySuperTeam;
    }

    public static boolean b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = f16750a + 1;
        f16750a = i;
        if (i <= 1 && f16751b == 0) {
            f16750a = 1;
            f16751b = jCurrentTimeMillis;
            return true;
        }
        if (i < 5 && jCurrentTimeMillis - f16751b < PushUIConfig.dismissTime) {
            return false;
        }
        f16750a = 0;
        f16751b = System.currentTimeMillis();
        return true;
    }

    public static void a(String str, boolean z) {
        l.b(str, 0L);
        if (z) {
            SuperTeamDBHelper.deleteSuperTeam(str);
        } else {
            SuperTeamDBHelper.quitSuperTeam(str);
        }
        SuperTeamDBHelper.clearTeamMembers(str);
    }

    public static b a(String str, com.netease.nimlib.push.packet.b.c cVar, String str2) {
        return a(str, cVar, str2, true);
    }

    public static b a(String str, com.netease.nimlib.push.packet.b.c cVar, String str2, boolean z) {
        b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(str);
        if (bVarQuerySuperTeam == null) {
            return bVarQuerySuperTeam;
        }
        String name = bVarQuerySuperTeam.getName();
        boolean z2 = false;
        for (int i = 0; i < cVar.a(); i++) {
            int iA = cVar.a(i);
            if (iA == 3) {
                String strB = cVar.b(i);
                if (!TextUtils.equals(strB, bVarQuerySuperTeam.getName())) {
                    z2 = true;
                }
                bVarQuerySuperTeam.b(strB);
            } else if (iA == 101) {
                bVarQuerySuperTeam.k(cVar.d(iA));
            } else if (iA == 5) {
                bVarQuerySuperTeam.c(cVar.c(iA));
            } else if (iA == 6) {
                bVarQuerySuperTeam.b(cVar.d(iA));
            } else if (iA == 9) {
                bVarQuerySuperTeam.d(cVar.d(iA));
            } else if (iA != 10) {
                switch (iA) {
                    case 12:
                        bVarQuerySuperTeam.a(cVar.e(iA));
                        break;
                    case 13:
                        bVarQuerySuperTeam.f(cVar.d(iA));
                        break;
                    case 14:
                        bVarQuerySuperTeam.d(cVar.b(i));
                        break;
                    case 15:
                        bVarQuerySuperTeam.e(cVar.b(i));
                        break;
                    case 16:
                        bVarQuerySuperTeam.e(cVar.d(iA));
                        break;
                    default:
                        switch (iA) {
                            case 18:
                                bVarQuerySuperTeam.setExtension(cVar.b(i));
                                break;
                            case 19:
                                bVarQuerySuperTeam.g(cVar.b(i));
                                break;
                            case 20:
                                String strB2 = cVar.b(i);
                                if (!TextUtils.equals(strB2, bVarQuerySuperTeam.getIcon())) {
                                    z2 = true;
                                }
                                bVarQuerySuperTeam.h(strB2);
                                break;
                            case 21:
                                bVarQuerySuperTeam.h(cVar.d(iA));
                                break;
                            case 22:
                                bVarQuerySuperTeam.g(cVar.d(iA));
                                break;
                            case 23:
                                bVarQuerySuperTeam.i(cVar.d(iA));
                                break;
                            case 24:
                                bVarQuerySuperTeam.j(cVar.d(iA));
                                break;
                        }
                        break;
                }
            } else {
                bVarQuerySuperTeam.b(cVar.e(iA));
            }
        }
        a(bVarQuerySuperTeam, str2);
        if (z && z2) {
            V2ConversationDBHelper.getInstance().completeDataBySuperTeam(name, bVarQuerySuperTeam, true);
        }
        return bVarQuerySuperTeam;
    }

    public static void a(b bVar, String str) {
        SuperTeamDBHelper.saveSuperTeam(bVar);
        if (str == null) {
            return;
        }
        com.netease.nimlib.i.c.a(bVar, str);
    }

    public static void a(List<b> list, String str) {
        SuperTeamDBHelper.saveTeams(list);
        if (str == null) {
            return;
        }
        com.netease.nimlib.i.c.a(list, str);
    }

    public static com.netease.nimlib.push.packet.b.c a(JSONObject jSONObject) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            cVar.a(Integer.parseInt(next), com.netease.nimlib.o.l.e(jSONObject, next));
        }
        return cVar;
    }

    public static void a() {
        SuperTeamDBHelper.clearAllSuperTeams();
    }

    public static List<c> a(String str, List<String> list, boolean z, String str2) {
        SuperTeamDBHelper.muteTeamMembers(str, list, z);
        List<c> listQueryTeamMembers = SuperTeamDBHelper.queryTeamMembers(str, list);
        com.netease.nimlib.i.c.b(listQueryTeamMembers, str2);
        return listQueryTeamMembers;
    }
}
