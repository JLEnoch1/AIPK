package com.netease.nimlib.biz.c.g;

import android.text.TextUtils;
import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.e.f.f;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.robot.RobotDBHelper;
import com.netease.nimlib.sdk.robot.model.RobotChangedNotify;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        List<c> listA = ((f) aVar).a();
        ArrayList arrayList = new ArrayList(listA.size());
        ArrayList arrayList2 = new ArrayList(listA.size());
        ArrayList arrayList3 = new ArrayList(listA.size());
        Iterator<c> it = listA.iterator();
        long jB = 0;
        while (it.hasNext()) {
            com.netease.nimlib.robot.a aVarA = com.netease.nimlib.robot.a.a(it.next());
            if (aVarA.b() > jB) {
                jB = aVarA.b();
            }
            arrayList.add(aVarA);
            if (TextUtils.isEmpty(aVarA.getBotId())) {
                arrayList3.add(aVarA.getAccount());
            } else {
                arrayList2.add(aVarA);
            }
        }
        if (arrayList.size() > 0) {
            RobotDBHelper.saveRobotInfo(arrayList);
        }
        l.c(jB);
        com.netease.nimlib.i.c.a(new RobotChangedNotify(arrayList2, arrayList3));
    }
}
