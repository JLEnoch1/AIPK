package defpackage;

import android.database.Cursor;
import android.util.Log;
import kotlin.text.p;

/* JADX INFO: loaded from: classes3.dex */
public final class qz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qz1 f25761a = new qz1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f25762b;

    private qz1() {
    }

    public static final void a(Object obj) {
        String string;
        if (f25762b) {
            if (obj == null || (string = obj.toString()) == null) {
                string = "null";
            }
            Log.d("PhotoManager", string);
        }
    }

    public static final void b(Object obj) {
        if (f25762b) {
            String localizedMessage = obj instanceof Exception ? ((Exception) obj).getLocalizedMessage() : obj != null ? obj.toString() : null;
            if (localizedMessage == null) {
                localizedMessage = "null";
            }
            Log.e("PhotoManager", localizedMessage);
        }
    }

    public static final void c(Object obj, Throwable th) {
        if (f25762b) {
            String localizedMessage = obj instanceof Exception ? ((Exception) obj).getLocalizedMessage() : obj != null ? obj.toString() : null;
            if (localizedMessage == null) {
                localizedMessage = "null";
            }
            Log.e("PhotoManager", localizedMessage, th);
        }
    }

    public static final void d(Object obj) {
        String string;
        if (f25762b) {
            if (obj == null || (string = obj.toString()) == null) {
                string = "null";
            }
            Log.i("PhotoManager", string);
        }
    }

    public static final void f(Cursor cursor, String str) {
        String string;
        if (cursor == null) {
            a("The cursor is null");
            return;
        }
        a("The cursor row: " + cursor.getCount());
        cursor.moveToPosition(-1);
        while (cursor.moveToNext()) {
            StringBuilder sb = new StringBuilder();
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex != -1) {
                String string2 = cursor.getString(columnIndex);
                sb.append("\nid: ");
                sb.append(string2);
                sb.append("\n");
            }
            String[] columnNames = cursor.getColumnNames();
            pn1.e(columnNames, "cursor.columnNames");
            for (String str2 : columnNames) {
                int columnIndex2 = cursor.getColumnIndex(str2);
                try {
                    string = cursor.getString(columnIndex2);
                } catch (Exception e) {
                    e.printStackTrace();
                    string = "blob(" + cursor.getBlob(columnIndex2).length + ')';
                }
                if (!p.o(str2, str, true)) {
                    sb.append("|--");
                    sb.append(str2);
                    sb.append(" : ");
                    sb.append(string);
                    sb.append("\n");
                }
            }
            a(sb);
        }
        cursor.moveToPosition(-1);
    }

    public final boolean e() {
        return f25762b;
    }

    public final void g(boolean z) {
        f25762b = z;
    }
}
