package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.zcy.gov.log.greendao.DaoMaster;
import com.zcy.gov.log.greendao.EventInfoDao;
import com.zcy.gov.log.greendao.ExitInfoDao;
import com.zcy.gov.log.greendao.InitInfoDao;
import com.zcy.gov.log.greendao.PageInfoDao;

/* JADX INFO: loaded from: classes5.dex */
public class d90 extends DaoMaster.DevOpenHelper {
    public d90(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
        super(context, str, cursorFactory);
    }

    @Override // com.zcy.gov.log.greendao.DaoMaster.DevOpenHelper, org.greenrobot.greendao.database.a
    public void onUpgrade(m80 m80Var, int i, int i2) {
        if (i < i2) {
            cb2.c().e(m80Var, InitInfoDao.class, EventInfoDao.class, PageInfoDao.class, ExitInfoDao.class);
        }
    }
}
