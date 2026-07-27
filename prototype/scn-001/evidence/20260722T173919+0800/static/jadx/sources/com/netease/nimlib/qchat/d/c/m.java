package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"126"})
public class m extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f16469c = "QChatCheckPermissionsResponse";
    private Map<QChatRoleResource, QChatRoleOption> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.d = new HashMap();
        int iG = fVar.g();
        ArrayList arrayList = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            QChatRoleResource byValue = QChatRoleResource.getByValue(cVarA.d(1));
            if (byValue != null) {
                this.d.put(byValue, QChatRoleOption.typeOfValue(cVarA.d(2)));
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatCheckPermissionsResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "properties", arrayList);
        com.netease.nimlib.log.b.J("************ QChatCheckPermissionsResponse end ****************");
        return null;
    }

    public Map<QChatRoleResource, QChatRoleOption> a() {
        return this.d;
    }
}
