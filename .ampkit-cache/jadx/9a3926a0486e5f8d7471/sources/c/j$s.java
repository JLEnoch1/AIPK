package c;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class j$s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f3218a;

    j$s(Map map) {
        this.f3218a = map;
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            HashMap map3 = new HashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry2.getValue();
                String str2 = (String) entry2.getValue();
                Long l6 = (Long) entry2.getKey();
                int i6 = j$c.f3176c;
                map3.put(str, new AbstractMap.SimpleImmutableEntry(str2, l6));
            }
            ArrayList arrayList2 = new ArrayList(map3.values());
            Collections.sort(arrayList2, j$c.f3175b);
            map2.put((j$v) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            map2.put(null, arrayList);
        }
        Collections.sort(arrayList, j$c.f3175b);
    }

    final String a(long j6) {
        Map map = (Map) this.f3218a.get(j$v.FULL);
        if (map != null) {
            return (String) map.get(Long.valueOf(j6));
        }
        return null;
    }
}
