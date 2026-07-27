package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import com.zcy.gov.log.greendao.DaoMaster;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.greenrobot.greendao.a;

/* JADX INFO: loaded from: classes5.dex */
public class cb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static cb2 f2454a;

    private void a(m80 m80Var, Class<? extends a<?, ?>>... clsArr) {
        String strD;
        for (Class<? extends a<?, ?>> cls : clsArr) {
            a70 a70Var = new a70(m80Var, cls);
            String str = a70Var.f1192b;
            String strConcat = str.concat("_TEMP");
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("CREATE TABLE ");
            sb.append(strConcat);
            sb.append(" (");
            String str2 = "";
            int i = 0;
            while (true) {
                a23[] a23VarArr = a70Var.f1193c;
                if (i < a23VarArr.length) {
                    String str3 = a23VarArr[i].e;
                    if (b(m80Var, str).contains(str3)) {
                        arrayList.add(str3);
                        try {
                            strD = d(a70Var.f1193c[i].f1157b);
                        } catch (Exception unused) {
                            strD = null;
                        }
                        sb.append(str2);
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(strD);
                        if (a70Var.f1193c[i].d) {
                            sb.append(" PRIMARY KEY");
                        }
                        str2 = Constants.ACCEPT_TIME_SEPARATOR_SP;
                    }
                    i++;
                }
            }
            sb.append(");");
            m80Var.execSQL(sb.toString());
            m80Var.execSQL("INSERT INTO " + strConcat + " (" + TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList) + ") SELECT " + TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList) + " FROM " + str + ";");
        }
    }

    private static List<String> b(m80 m80Var, String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorG = null;
        try {
            try {
                cursorG = m80Var.g("SELECT * FROM " + str + " limit 1", null);
                if (cursorG != null) {
                    arrayList = new ArrayList(Arrays.asList(cursorG.getColumnNames()));
                }
            } catch (Exception e) {
                Log.v(str, e.getMessage() == null ? "Exception" : e.getMessage(), e);
                e.printStackTrace();
                if (cursorG != null) {
                }
            }
            return arrayList;
        } finally {
            if (cursorG != null) {
                cursorG.close();
            }
        }
    }

    public static cb2 c() {
        if (f2454a == null) {
            f2454a = new cb2();
        }
        return f2454a;
    }

    private String d(Class<?> cls) throws Exception {
        if (cls.equals(String.class)) {
            return "TEXT";
        }
        if (cls.equals(Long.class) || cls.equals(Integer.class) || cls.equals(Long.TYPE)) {
            return "INTEGER";
        }
        if (cls.equals(Boolean.class)) {
            return "BOOLEAN";
        }
        throw new Exception("MIGRATION HELPER - CLASS DOESN'T MATCH WITH THE CURRENT PARAMETERS".concat(" - Class: ").concat(cls.toString()));
    }

    private void f(m80 m80Var, Class<? extends a<?, ?>>... clsArr) {
        for (Class<? extends a<?, ?>> cls : clsArr) {
            a70 a70Var = new a70(m80Var, cls);
            String str = a70Var.f1192b;
            String strConcat = str.concat("_TEMP");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                a23[] a23VarArr = a70Var.f1193c;
                if (i < a23VarArr.length) {
                    String str2 = a23VarArr[i].e;
                    if (b(m80Var, strConcat).contains(str2)) {
                        arrayList.add(str2);
                    }
                    i++;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("DROP TABLE ");
            sb.append(strConcat);
            m80Var.execSQL("INSERT INTO " + str + " (" + TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList) + ") SELECT " + TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList) + " FROM " + strConcat + ";");
            m80Var.execSQL(sb.toString());
        }
    }

    public void e(m80 m80Var, Class<? extends a<?, ?>>... clsArr) {
        a(m80Var, clsArr);
        DaoMaster.dropAllTables(m80Var, true);
        DaoMaster.createAllTables(m80Var, false);
        f(m80Var, clsArr);
    }
}
