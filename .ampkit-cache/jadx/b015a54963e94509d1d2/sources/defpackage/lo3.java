package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class lo3 {
    public static Map<String, Object> a(nn2 nn2Var) {
        jo3 jo3VarE = nn2Var.e();
        if (jo3VarE == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("sql", jo3VarE.c());
        map.put("arguments", jo3VarE.b());
        return map;
    }
}
