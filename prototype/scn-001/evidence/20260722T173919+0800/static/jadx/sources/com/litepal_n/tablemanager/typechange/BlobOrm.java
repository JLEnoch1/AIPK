package com.litepal_n.tablemanager.typechange;

/* JADX INFO: loaded from: classes4.dex */
public class BlobOrm extends OrmChange {
    @Override // com.litepal_n.tablemanager.typechange.OrmChange
    public String object2Relation(String str) {
        if (str == null || !str.equals("[B")) {
            return null;
        }
        return "blob";
    }
}
