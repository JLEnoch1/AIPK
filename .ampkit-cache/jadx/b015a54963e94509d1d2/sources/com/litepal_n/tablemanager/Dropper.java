package com.litepal_n.tablemanager;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.litepal_n.tablemanager.model.TableModel;
import com.litepal_n.util.BaseUtility;
import com.litepal_n.util.Const;
import com.litepal_n.util.LitePalLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class Dropper extends AssociationUpdater {
    private Collection<TableModel> mTableModels;

    private void dropTables() {
        List<String> listFindTablesToDrop = findTablesToDrop();
        dropTables(listFindTablesToDrop, this.mDb);
        clearCopyInTableSchema(listFindTablesToDrop);
    }

    private List<String> findTablesToDrop() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.mDb.query(Const.TableSchema.TABLE_NAME, null, null, null, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("name"));
                        if (shouldDropThisTable(string, cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("type")))) {
                            LitePalLog.d(AssociationUpdater.TAG, "need to drop " + string);
                            arrayList.add(string);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                }
                return arrayList;
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    private List<String> pickTableNamesFromTableModels() {
        ArrayList arrayList = new ArrayList();
        Iterator<TableModel> it = this.mTableModels.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getTableName());
        }
        return arrayList;
    }

    private boolean shouldDropThisTable(String str, int i) {
        return !BaseUtility.containsIgnoreCases(pickTableNamesFromTableModels(), str) && i == 0;
    }

    @Override // com.litepal_n.tablemanager.AssociationUpdater, com.litepal_n.tablemanager.Creator, com.litepal_n.tablemanager.AssociationCreator, com.litepal_n.tablemanager.Generator
    public void createOrUpgradeTable(SQLiteDatabase sQLiteDatabase, boolean z) {
        this.mTableModels = getAllTableModels();
        this.mDb = sQLiteDatabase;
        dropTables();
    }
}
