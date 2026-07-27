package com.litepal_n.tablemanager.model;

import com.litepal_n.util.BaseUtility;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TableModel {
    private String className;
    private Map<String, ColumnModel> columnModelMap = new HashMap();
    private String tableName;

    public void addColumnModel(ColumnModel columnModel) {
        this.columnModelMap.put(BaseUtility.changeCase(columnModel.getColumnName()), columnModel);
    }

    public boolean containsColumn(String str) {
        return this.columnModelMap.containsKey(BaseUtility.changeCase(str));
    }

    public String getClassName() {
        return this.className;
    }

    public ColumnModel getColumnModelByName(String str) {
        return this.columnModelMap.get(BaseUtility.changeCase(str));
    }

    public Collection<ColumnModel> getColumnModels() {
        return this.columnModelMap.values();
    }

    public String getTableName() {
        return this.tableName;
    }

    public void removeColumnModelByName(String str) {
        this.columnModelMap.remove(BaseUtility.changeCase(str));
    }

    public void setClassName(String str) {
        this.className = str;
    }

    public void setTableName(String str) {
        this.tableName = str;
    }
}
