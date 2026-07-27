package defpackage;

import android.database.sqlite.SQLiteProgram;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class jo3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Object> f23136b;

    public jo3(String str, List<Object> list) {
        this.f23135a = str;
        this.f23136b = list == null ? new ArrayList<>() : list;
    }

    private Object[] e(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(f(it.next()));
            }
        }
        return arrayList.toArray(new Object[0]);
    }

    private static Object f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof List)) {
            return obj;
        }
        List list = (List) obj;
        byte[] bArr = new byte[list.size()];
        for (int i = 0; i < list.size(); i++) {
            bArr[i] = (byte) ((Integer) list.get(i)).intValue();
        }
        return bArr;
    }

    public void a(SQLiteProgram sQLiteProgram) {
        List<Object> list = this.f23136b;
        if (list != null) {
            int size = list.size();
            int i = 0;
            while (i < size) {
                Object objF = f(this.f23136b.get(i));
                int i2 = i + 1;
                if (objF == null) {
                    sQLiteProgram.bindNull(i2);
                } else if (objF instanceof byte[]) {
                    sQLiteProgram.bindBlob(i2, (byte[]) objF);
                } else if (objF instanceof Double) {
                    sQLiteProgram.bindDouble(i2, ((Double) objF).doubleValue());
                } else if (objF instanceof Integer) {
                    sQLiteProgram.bindLong(i2, ((Integer) objF).intValue());
                } else if (objF instanceof Long) {
                    sQLiteProgram.bindLong(i2, ((Long) objF).longValue());
                } else if (objF instanceof String) {
                    sQLiteProgram.bindString(i2, (String) objF);
                } else {
                    if (!(objF instanceof Boolean)) {
                        throw new IllegalArgumentException("Could not bind " + objF + " from index " + i + ": Supported types are null, byte[], double, long, boolean and String");
                    }
                    sQLiteProgram.bindLong(i2, ((Boolean) objF).booleanValue() ? 1L : 0L);
                }
                i = i2;
            }
        }
    }

    public List<Object> b() {
        return this.f23136b;
    }

    public String c() {
        return this.f23135a;
    }

    public Object[] d() {
        return e(this.f23136b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof jo3)) {
            return false;
        }
        jo3 jo3Var = (jo3) obj;
        String str = this.f23135a;
        if (str != null) {
            if (!str.equals(jo3Var.f23135a)) {
                return false;
            }
        } else if (jo3Var.f23135a != null) {
            return false;
        }
        if (this.f23136b.size() != jo3Var.f23136b.size()) {
            return false;
        }
        for (int i = 0; i < this.f23136b.size(); i++) {
            if ((this.f23136b.get(i) instanceof byte[]) && (jo3Var.f23136b.get(i) instanceof byte[])) {
                if (!Arrays.equals((byte[]) this.f23136b.get(i), (byte[]) jo3Var.f23136b.get(i))) {
                    return false;
                }
            } else if (!this.f23136b.get(i).equals(jo3Var.f23136b.get(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        String str = this.f23135a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f23135a);
        List<Object> list = this.f23136b;
        if (list == null || list.isEmpty()) {
            str = "";
        } else {
            str = " " + this.f23136b;
        }
        sb.append(str);
        return sb.toString();
    }
}
