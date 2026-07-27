package com.baidu.liantian;

import android.content.Context;
import android.content.Intent;
import com.baidu.liantian.ac.Callback;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(Context context, Intent intent) {
        try {
            String[] strArrG = com.baidu.liantian.g.e.g(context);
            String str = strArrG[0];
            String str2 = strArrG[1];
            b.a();
            com.baidu.liantian.core.d.a(context, 0, strArrG[0], strArrG[1], 100028);
            int i = 0;
            while (true) {
                Thread.sleep(500L);
                i++;
                b.a();
                if (i > 60) {
                    HashMap map = new HashMap();
                    map.put("0", "152");
                    map.put("1", strArrG[0]);
                    com.baidu.liantian.g.e.a(context.getApplicationContext(), "1014115", map);
                    map.toString();
                    b.a();
                    break;
                }
                com.baidu.liantian.core.f fVarA = com.baidu.liantian.core.f.a();
                if (fVarA == null) {
                    b.a();
                } else if (fVarA.d("com.baidu.liantian.x24") != null) {
                    break;
                }
            }
            b.a();
            com.baidu.liantian.core.d.a(100028, "onReceiveAwakeMessage", new Callback() { // from class: com.baidu.liantian.a.1
                @Override // com.baidu.liantian.ac.Callback
                public final Object onEnd(Object... objArr) {
                    return super.onEnd(objArr);
                }
            }, (Class<?>[]) new Class[]{Context.class, Intent.class}, context, intent);
        } catch (Throwable unused) {
            b.a();
            com.baidu.liantian.g.e.a();
        }
    }
}
