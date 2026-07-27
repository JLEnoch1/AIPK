package com.netease.nimlib.v2.l.c;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {AgooConstants.ACK_REMOVE_PACKAGE})
public class k extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.v2.conversation.a.b f17421c;
    private long d = 0;
    private List<String> e = null;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f17421c = com.netease.nimlib.v2.conversation.a.b.a(cVarA.d(1));
        this.d = cVarA.e(2);
        String strC = cVarA.c(3);
        if (!TextUtils.isEmpty(strC)) {
            this.e = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(strC);
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.e.add(jSONArray.getString(i));
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("V2DeleteConversationGroupResponse", "unpackBody parse JSONArray error", th);
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2DeleteConversationGroupResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "onlineSyncNotifyProperty", cVarA);
        com.netease.nimlib.log.b.J("************ V2DeleteConversationGroupResponse end ****************");
        return null;
    }

    public long a() {
        return this.d;
    }
}
