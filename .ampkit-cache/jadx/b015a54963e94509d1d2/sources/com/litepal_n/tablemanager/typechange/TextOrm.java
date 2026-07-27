package com.litepal_n.tablemanager.typechange;

/* JADX INFO: loaded from: classes4.dex */
public class TextOrm extends OrmChange {
    @Override // com.litepal_n.tablemanager.typechange.OrmChange
    public String object2Relation(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("char") || str.equals("java.lang.Character") || str.equals("java.lang.String")) {
            return "text";
        }
        return null;
    }
}
