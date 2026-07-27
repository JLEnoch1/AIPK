package com.netease.nimlib.team;

import android.text.TextUtils;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static c a(String str, boolean z) {
        b(str, z);
        c cVarQueryTeam = TeamDBHelper.queryTeam(str);
        com.netease.nimlib.i.c.b(cVarQueryTeam);
        return cVarQueryTeam;
    }

    public static void b(String str, boolean z) {
        l.a(str, 0L);
        if (z) {
            TeamDBHelper.deleteTeam(str);
        } else {
            TeamDBHelper.quitTeam(str);
        }
        TeamDBHelper.clearTeamMembers(str);
    }

    public static c a(String str, com.netease.nimlib.push.packet.b.c cVar, boolean z) {
        return a(str, cVar, z, true);
    }

    public static c a(String str, com.netease.nimlib.push.packet.b.c cVar, boolean z, boolean z2) {
        c cVarQueryTeam = TeamDBHelper.queryTeam(str);
        if (cVarQueryTeam == null) {
            return cVarQueryTeam;
        }
        String name = cVarQueryTeam.getName();
        boolean z3 = false;
        for (int i = 0; i < cVar.a(); i++) {
            int iA = cVar.a(i);
            if (iA == 3) {
                String strB = cVar.b(i);
                if (!TextUtils.equals(strB, cVarQueryTeam.getName())) {
                    z3 = true;
                }
                cVarQueryTeam.b(strB);
            } else if (iA == 101) {
                cVarQueryTeam.k(cVar.d(iA));
            } else if (iA == 5) {
                cVarQueryTeam.c(cVar.c(iA));
            } else if (iA == 6) {
                cVarQueryTeam.b(cVar.d(iA));
            } else if (iA == 9) {
                cVarQueryTeam.d(cVar.d(iA));
            } else if (iA != 10) {
                switch (iA) {
                    case 12:
                        cVarQueryTeam.a(cVar.e(iA));
                        break;
                    case 13:
                        cVarQueryTeam.f(cVar.d(iA));
                        break;
                    case 14:
                        cVarQueryTeam.d(cVar.b(i));
                        break;
                    case 15:
                        cVarQueryTeam.e(cVar.b(i));
                        break;
                    case 16:
                        cVarQueryTeam.e(cVar.d(iA));
                        break;
                    default:
                        switch (iA) {
                            case 18:
                                cVarQueryTeam.setExtension(cVar.b(i));
                                break;
                            case 19:
                                cVarQueryTeam.g(cVar.b(i));
                                break;
                            case 20:
                                String strB2 = cVar.b(i);
                                if (!TextUtils.equals(strB2, cVarQueryTeam.getIcon())) {
                                    z3 = true;
                                }
                                cVarQueryTeam.h(strB2);
                                break;
                            case 21:
                                cVarQueryTeam.h(cVar.d(iA));
                                break;
                            case 22:
                                cVarQueryTeam.g(cVar.d(iA));
                                break;
                            case 23:
                                cVarQueryTeam.i(cVar.d(iA));
                                break;
                            case 24:
                                cVarQueryTeam.j(cVar.d(iA));
                                break;
                        }
                        break;
                }
            } else {
                cVarQueryTeam.b(cVar.e(iA));
            }
        }
        a(cVarQueryTeam, z);
        if (z2 && z3) {
            V2ConversationDBHelper.getInstance().completeDataByTeam(name, cVarQueryTeam, true);
        }
        return cVarQueryTeam;
    }

    public static com.netease.nimlib.push.packet.b.c b(JSONObject jSONObject) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            cVar.a(Integer.parseInt(next), com.netease.nimlib.o.l.e(jSONObject, next));
        }
        return cVar;
    }

    public static void a(c cVar, boolean z) {
        TeamDBHelper.saveTeam(cVar);
        if (z) {
            com.netease.nimlib.i.c.a(cVar);
        }
    }

    public static void a(c cVar) {
        TeamDBHelper.saveTeam(cVar);
        com.netease.nimlib.i.c.a(cVar);
    }

    public static void a(List<c> list) {
        TeamDBHelper.saveTeams(list);
        com.netease.nimlib.i.c.k(list);
    }

    public static f a(String str, String str2, boolean z) {
        TeamDBHelper.muteTeamMember(str, str2, z);
        f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, str2);
        com.netease.nimlib.i.c.a(fVarQueryTeamMember);
        return fVarQueryTeamMember;
    }

    public static c a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return c.a(b(new JSONObject(str).getJSONObject(UpdateTeamAttachment.TAG_TINFO)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static c a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return c.a(b(jSONObject));
        } catch (Exception unused) {
            return null;
        }
    }
}
