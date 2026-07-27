package xyz.adscope.common;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import xyz.adscope.common.analyse.model.impl.HistoryDbModel;
import xyz.adscope.common.v2.model.IDatabaseModel;
import xyz.adscope.common.v2.persistent.db.IBaseDbHelper;

/* JADX INFO: loaded from: classes6.dex */
public class d extends IBaseDbHelper {
    public d(Context context) {
        super(context);
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDbHelper
    protected List<Class<? extends IDatabaseModel>> acceptTable() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(HistoryDbModel.class);
        return arrayList;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDbHelper
    protected String createDBNameWithoutSuffix() {
        return "Logger";
    }
}
