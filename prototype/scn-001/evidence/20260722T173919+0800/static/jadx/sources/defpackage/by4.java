package defpackage;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class by4 implements t25 {
    public static List<zk> b(Context context, Intent intent) {
        int i;
        zk zkVarA;
        if (intent == null) {
            return null;
        }
        try {
            i = Integer.parseInt(sn4.d(intent.getStringExtra("type")));
        } catch (Exception e) {
            dy4.b("MessageParser--getMessageByIntent--Exception:" + e.getMessage());
            i = 4096;
        }
        dy4.a("MessageParser--getMessageByIntent--type:" + i);
        ArrayList arrayList = new ArrayList();
        for (t25 t25Var : b25.o().s()) {
            if (t25Var != null && (zkVarA = t25Var.a(context, i, intent)) != null) {
                arrayList.add(zkVarA);
            }
        }
        return arrayList;
    }
}
