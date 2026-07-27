package xyz.adscope.common.v2.model;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IDatabaseModel {
    public static final String PRIMARY_KEY_COLUM = "id";

    String[] getColumns();

    ContentValues getContentValuesStruct();

    Map<String, String> getMapStruct();

    long getPrimaryID();

    void parseFromDb(Cursor cursor);

    void setPrimaryID(long j);
}
