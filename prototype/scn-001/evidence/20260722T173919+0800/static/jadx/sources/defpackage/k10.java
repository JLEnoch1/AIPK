package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
@ApiStatus.Experimental
public final class k10 extends yb2 {
    private final List<sf1> d;

    public k10(List<sf1> list, mf1 mf1Var) {
        super(mf1Var);
        this.d = list;
    }

    @Override // defpackage.yb2
    protected Map<String, String> b() {
        TreeMap treeMap = new TreeMap();
        Iterator<sf1> it = this.d.iterator();
        while (it.hasNext()) {
            Map<String, String> mapA = it.next().a();
            if (mapA != null) {
                treeMap.putAll(mapA);
            }
        }
        return treeMap;
    }
}
