package defpackage;

import android.content.Context;
import android.content.Intent;
import com.litepal_n.parser.LitePalParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class v35 {
    public static void a(Context context, d82 d82Var) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(d82Var);
        b(context, linkedList);
    }

    public static void b(Context context, List<d82> list) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(list);
        dy4.a("isSupportStatisticByMcs:" + c(context) + ",list size:" + linkedList.size());
        if (linkedList.size() <= 0 || !c(context)) {
            return;
        }
        d(context, linkedList);
    }

    private static boolean c(Context context) {
        String strP = b25.o().p();
        return p65.c(context, strP) && p65.e(context, strP) >= 1017;
    }

    private static void d(Context context, List<d82> list) {
        try {
            Intent intent = new Intent();
            intent.setAction(b25.o().q());
            intent.setPackage(b25.o().p());
            intent.putExtra("appPackage", context.getPackageName());
            intent.putExtra("type", 12291);
            intent.putExtra("count", list.size());
            ArrayList<String> arrayList = new ArrayList<>();
            Iterator<d82> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().g());
            }
            intent.putStringArrayListExtra(LitePalParser.NODE_LIST, arrayList);
            context.startService(intent);
        } catch (Exception e) {
            dy4.b("statisticMessage--Exception" + e.getMessage());
        }
    }
}
