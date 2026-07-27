package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientChange;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {26}, b = {AgooConstants.ACK_REMOVE_PACKAGE})
public class w extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMLoginClientChange f17431c;
    private final List<com.netease.nimlib.v2.a.b.d> d = new ArrayList();

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        V2NIMLoginClientChange v2NIMLoginClientChangeTypeOfValue = V2NIMLoginClientChange.typeOfValue(fVar.c());
        if (v2NIMLoginClientChangeTypeOfValue == null) {
            com.netease.nimlib.log.c.b.a.f("V2MultiSpotLoginNotify", "loginClientChange null");
            return null;
        }
        this.f17431c = v2NIMLoginClientChangeTypeOfValue;
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            fVar.a(cVar);
            this.d.add(com.netease.nimlib.v2.a.b.d.a(cVar));
        }
        return null;
    }

    public List<com.netease.nimlib.v2.a.b.d> b() {
        return this.d;
    }

    public V2NIMLoginClientChange a() {
        return this.f17431c;
    }
}
