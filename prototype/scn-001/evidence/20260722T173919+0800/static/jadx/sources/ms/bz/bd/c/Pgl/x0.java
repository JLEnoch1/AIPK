package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.stetho.dumpapp.Framer;
import ms.bz.bd.c.Pgl.pblk;

/* JADX INFO: loaded from: classes5.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24395a;

    public x0(Context context) {
        this.f24395a = context;
    }

    private static String a(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6b5a83", new byte[]{Framer.STDOUT_FRAME_PREFIX, 97, 74, 0, 2}));
        String string = columnIndex > 0 ? cursor.getString(columnIndex) : null;
        int columnIndex2 = cursor.getColumnIndex((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0298fd", new byte[]{34, 63, 78, 73}));
        if (columnIndex2 > 0) {
            cursor.getInt(columnIndex2);
        }
        int columnIndex3 = cursor.getColumnIndex((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6d5397", new byte[]{34, 126, 86, 78, 20, 37, Framer.STDOUT_FRAME_PREFIX}));
        if (columnIndex3 > 0) {
            cursor.getLong(columnIndex3);
        }
        return string;
    }

    public final void b(pblk.pblb pblbVar) {
        Cursor cursorQuery;
        try {
            this.f24395a.getPackageManager().getPackageInfo((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "ab4aa7", new byte[]{115, 111, 74, 91, 83, 37, 107, 89, 112, 127, 118, 108, 94, 24, 91, 110, 109, 83, 96, 63, 121, 100, 84, 17, 85}), 0);
        } catch (Exception unused) {
        }
        Uri uri = Uri.parse((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "829381", new byte[]{42, 63, 68, 83, 2, 40, 47, 73, 39, 44, 42, 63, 71, 9, 10, 35, Framer.STDERR_FRAME_PREFIX, 9, 125, Framer.STDIN_FRAME_PREFIX, 47, 60, 83, 74, 2, 104, 52, 3, 109, 109, 32, 52, 89, 67, 12, 105}));
        try {
            cursorQuery = this.f24395a.getContentResolver().query(uri, null, null, new String[]{(String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0f7560", new byte[]{46, 101, 77, 69})}, null);
            try {
                String strA = a(cursorQuery);
                if (pblbVar != null) {
                    pblbVar.j(strA);
                }
                if (cursorQuery == null) {
                    return;
                }
            } catch (Throwable unused2) {
                if (cursorQuery == null) {
                    return;
                }
            }
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
        cursorQuery.close();
    }
}
