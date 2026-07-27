package com.netease.nimlib.push.a.a;

import com.netease.nimlib.biz.f;
import com.netease.nimlib.push.j;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientChange;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.c.a {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.push.a.c.e eVar = (com.netease.nimlib.push.a.c.e) aVar;
            byte bA = eVar.a();
            if (bA == 1) {
                if (!com.netease.nimlib.c.n()) {
                    j.a(eVar.b());
                    return;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<f> it = eVar.b().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().b());
                }
                com.netease.nimlib.v2.d.a().a(V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LIST, com.netease.nimlib.v2.d.a().c(), arrayList);
                return;
            }
            if (bA == 2) {
                if (!com.netease.nimlib.c.n()) {
                    j.b(eVar.b());
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator<f> it2 = eVar.b().iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().b());
                }
                com.netease.nimlib.v2.d.a().b(arrayList2);
                return;
            }
            if (bA != 3) {
                return;
            }
            if (!com.netease.nimlib.c.n()) {
                j.a((List<f>) eVar.b());
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator<f> it3 = eVar.b().iterator();
            while (it3.hasNext()) {
                arrayList3.add(it3.next().b());
            }
            com.netease.nimlib.v2.d.a().a(arrayList3);
        }
    }
}
