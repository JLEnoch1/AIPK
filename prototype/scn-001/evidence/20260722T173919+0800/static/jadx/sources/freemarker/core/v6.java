package freemarker.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class v6 {

    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Map.Entry entry = (Map.Entry) obj;
            f5 f5Var = (f5) entry.getValue();
            Map.Entry entry2 = (Map.Entry) obj2;
            f5 f5Var2 = (f5) entry2.getValue();
            int i = f5Var.f21203c - f5Var2.f21203c;
            if (i != 0) {
                return i;
            }
            int i2 = f5Var.f21202b - f5Var2.f21202b;
            if (i2 != 0) {
                return i2;
            }
            if (entry == entry2) {
                return 0;
            }
            return ((String) entry.getKey()).compareTo((String) entry.getKey());
        }
    }

    static f5 a(f5 f5Var) {
        while (f5Var instanceof i7) {
            f5Var = ((i7) f5Var).d0();
        }
        return f5Var;
    }

    static List b(Map map) {
        ArrayList arrayList = new ArrayList(map.entrySet());
        Collections.sort(arrayList, new a());
        return arrayList;
    }
}
