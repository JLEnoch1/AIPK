package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes5.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f24391a;

    public u1(Context context) {
        this.f24391a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0079 A[EXC_TOP_SPLITTER, PHI: r1
      0x0079: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v2 java.lang.String) binds: [B:16:0x0082, B:10:0x0067] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() {
        Cursor cursorQuery = this.f24391a.getContentResolver().query(Uri.parse((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "8d01d9", new byte[]{42, 105, 77, 81, 94, 32, 47, 31, 46, 46, 42, 105, 78, 11, 77, 39, Framer.STDIN_FRAME_PREFIX, 74, 47, 119, 36, 117, ei.k, 108, Framer.STDIN_REQUEST_FRAME_PREFIX, 30, 41, 74, 119, 104, Framer.STDIN_FRAME_PREFIX, 99, 81, 10, 114, 42, 62, 75, 117, 104, 47, 111, 70, 87, 114, 42, 116, 106, 64, 72, ei.k})), null, null, null, null);
        String string = null;
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "0cfef0", new byte[]{55, 96, 25, 4, 92})));
                }
            } finally {
                try {
                } finally {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused) {
                    }
                }
            }
            if (cursorQuery != null) {
            }
        } else if (cursorQuery != null) {
        }
        return string;
    }
}
