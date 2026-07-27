package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class cs {
    public static String a(xr xrVar) {
        try {
            return xrVar instanceof pc2 ? c(((pc2) xrVar).b().get(0)) : c(xrVar);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String> b(xr xrVar) {
        try {
            if (!(xrVar instanceof pc2)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(c(xrVar));
                return arrayList;
            }
            List<xr> listB = ((pc2) xrVar).b();
            ArrayList arrayList2 = new ArrayList(listB.size());
            for (int i = 0; i < listB.size(); i++) {
                arrayList2.add(c(listB.get(i)));
            }
            return arrayList2;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private static String c(xr xrVar) throws UnsupportedEncodingException {
        return qd3.a(xrVar.a().getBytes("UTF-8"));
    }
}
