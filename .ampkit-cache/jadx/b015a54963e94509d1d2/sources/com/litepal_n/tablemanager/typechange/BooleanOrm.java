package com.litepal_n.tablemanager.typechange;

/* JADX INFO: loaded from: classes4.dex */
public class BooleanOrm extends OrmChange {
    @Override // com.litepal_n.tablemanager.typechange.OrmChange
    public String object2Relation(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("boolean") || str.equals("java.lang.Boolean")) {
            return "integer";
        }
        return null;
    }
}
