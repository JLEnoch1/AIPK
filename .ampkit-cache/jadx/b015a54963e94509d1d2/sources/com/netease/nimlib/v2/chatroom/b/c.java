package com.netease.nimlib.v2.chatroom.b;

import android.text.TextUtils;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginAuthType;
import com.netease.nimlib.sdk.v2.chatroom.config.V2NIMChatroomLocationConfig;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    static com.netease.nimlib.push.packet.b.c a(boolean z, d dVar) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(3, com.netease.nimlib.push.c.c());
        cVar.a(5, dVar.c());
        cVar.a(8, z ? 1 : 0);
        if (!TextUtils.isEmpty(dVar.d())) {
            cVar.a(20, dVar.d());
        }
        if (!TextUtils.isEmpty(dVar.g().getRoomAvatar())) {
            cVar.a(21, dVar.g().getRoomAvatar());
        }
        if (dVar.g().getServerExtension() != null) {
            cVar.a(22, dVar.g().getServerExtension());
        }
        if (dVar.g().getNotificationExtension() != null) {
            cVar.a(23, dVar.g().getNotificationExtension());
        }
        com.netease.nimlib.log.c.b.a.d("ChatRoomHelper", "onConnectionEstablished, appLogin=" + cVar.d(8));
        return cVar;
    }

    static com.netease.nimlib.push.packet.b.c a(boolean z, d dVar, String str, String str2) {
        com.netease.nimlib.push.packet.b.c cVarA = a(z, dVar);
        cVarA.a(1, com.netease.nimlib.c.d());
        cVarA.a(2, dVar.a());
        if (dVar.g().isAnonymousMode()) {
            cVarA.a(38, 1);
        }
        if (dVar.g().getTagConfig() != null) {
            if (dVar.g().getTagConfig().getTags() != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = dVar.g().getTagConfig().getTags().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                cVarA.a(39, jSONArray.toString());
            }
            if (!TextUtils.isEmpty(dVar.g().getTagConfig().getNotifyTargetTags())) {
                cVarA.a(40, dVar.g().getTagConfig().getNotifyTargetTags());
            }
        }
        if (dVar.g().getAntispamConfig() != null) {
            String antispamBusinessId = dVar.g().getAntispamConfig().getAntispamBusinessId();
            if (!TextUtils.isEmpty(antispamBusinessId)) {
                cVarA.a(47, antispamBusinessId);
            }
        }
        V2NIMLoginAuthType authType = dVar.g().getLoginOption().getAuthType();
        if (authType != null) {
            cVarA.a(41, authType.getValue());
        }
        if (str2 != null) {
            cVarA.a(42, str2);
        }
        V2NIMChatroomLocationConfig locationConfig = dVar.g().getLocationConfig();
        if (locationConfig != null) {
            cVarA.a(43, locationConfig.getLocationInfo().getX().doubleValue());
            cVarA.a(44, locationConfig.getLocationInfo().getY().doubleValue());
            cVarA.a(45, locationConfig.getLocationInfo().getZ().doubleValue());
            Double distance = locationConfig.getDistance();
            if (distance != null) {
                cVarA.a(46, distance.doubleValue());
            }
        }
        String strA = com.netease.nimlib.biz.a.a(com.netease.nimlib.c.b());
        if (!TextUtils.isEmpty(strA)) {
            cVarA.a(48, strA);
        }
        return cVarA;
    }

    static com.netease.nimlib.push.packet.b.c a(d dVar, String str, String str2) {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.chatroom.e.a();
        String strD = com.netease.nimlib.c.d();
        String strA = dVar.a();
        cVarA.a(18, strD);
        cVarA.a(19, strA);
        cVarA.a(1000, str);
        return cVarA;
    }
}
