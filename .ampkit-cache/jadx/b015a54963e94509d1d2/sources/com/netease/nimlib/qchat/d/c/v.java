package com.netease.nimlib.qchat.d.c;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {AgooConstants.ACK_REMOVE_PACKAGE})
public class v extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Long> f16474c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        String strE = fVar.e();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatEnterServerAsVisitorResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedIds = " + strE);
            com.netease.nimlib.log.b.J("************ QChatEnterServerAsVisitorResponse end ****************");
        }
        this.f16474c = new ArrayList();
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray(strE);
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f16474c.add(Long.valueOf(jSONArray.getLong(i)));
        }
        return null;
    }

    public List<Long> a() {
        return this.f16474c;
    }
}
