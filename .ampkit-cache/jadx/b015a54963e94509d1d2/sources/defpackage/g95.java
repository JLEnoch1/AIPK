package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.r.ws;
import com.ss.android.socialbase.downloader.up.j;
import com.umeng.analytics.pro.bx;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class g95 implements ws {

    class a implements MediaScannerConnection.OnScanCompletedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cw f21495a;

        a(cw cwVar) {
            this.f21495a = cwVar;
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
            if (uri != null) {
                this.f21495a.j("file_content_uri", (Object) uri.toString());
                com.ss.android.socialbase.downloader.downloader.cw.x().j(this.f21495a);
            }
        }
    }

    private boolean a(cw cwVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(cwVar.qv());
        String str = File.separator;
        sb.append(str);
        sb.append(cwVar.tl());
        String string = sb.toString();
        File file = new File(string);
        String strD = pi5.d(ij5.getContext(), wy4.m(cwVar, file), string);
        boolean zRenameTo = false;
        if (!TextUtils.isEmpty(strD)) {
            String str2 = strD + ".apk";
            if (str2.equals(cwVar.tl())) {
                return true;
            }
            try {
                zRenameTo = file.renameTo(new File(cwVar.qv() + str + str2));
                if (zRenameTo) {
                    cwVar.m(str2);
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return zRenameTo;
    }

    private void b(Context context, cw cwVar) {
        String str = cwVar.qv() + File.separator + cwVar.tl();
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{bx.d}, "_data=? ", new String[]{str}, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            MediaScannerConnection.scanFile(context, new String[]{str}, new String[]{"application/vnd.android.package-archive"}, new a(cwVar));
        } else {
            cwVar.j("file_content_uri", (Object) ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), cursorQuery.getInt(cursorQuery.getColumnIndex(bx.d))).toString());
        }
        m.j(cursorQuery);
    }

    @Override // com.ss.android.socialbase.downloader.r.ws
    public void j(cw cwVar) throws j {
        if (cwVar == null || !a(cwVar)) {
            return;
        }
        b(ij5.getContext(), cwVar);
    }

    @Override // com.ss.android.socialbase.downloader.r.ws
    public boolean xt(cw cwVar) {
        if (cwVar != null) {
            return ui5.z(com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()));
        }
        return false;
    }
}
