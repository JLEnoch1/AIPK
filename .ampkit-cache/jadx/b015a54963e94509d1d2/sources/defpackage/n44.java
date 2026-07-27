package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
public class n44 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f24486a = Executors.newFixedThreadPool(3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f24487b;

    private static class a implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f24488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MethodChannel.Result f24489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Uri f24490c;
        private final String d;
        private final String e;

        a(Context context, MethodChannel.Result result, Uri uri, String str, String str2) {
            this.f24488a = context;
            this.f24489b = result;
            this.f24490c = uri;
            this.d = str;
            this.e = str2;
        }

        private void a(String str, String str2) {
            this.f24489b.error(str, str2, null);
        }

        private void b(String str) {
            this.f24489b.success(str);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            try {
                FileChannel channel = new FileInputStream(this.f24488a.getContentResolver().openAssetFileDescriptor(this.f24490c, "r").getFileDescriptor()).getChannel();
                StringBuilder sb = new StringBuilder();
                sb.append(this.f24488a.getFilesDir());
                String str = File.separator;
                sb.append(str);
                sb.append("uri_to_file");
                new File(sb.toString()).mkdirs();
                File file = new File(this.f24488a.getFilesDir() + str + "uri_to_file" + str + this.d + this.e);
                file.deleteOnExit();
                FileChannel channel2 = new FileOutputStream(file).getChannel();
                for (long jTransferFrom = 0L; jTransferFrom < channel.size(); jTransferFrom += channel2.transferFrom(channel, jTransferFrom, channel.size())) {
                }
                String canonicalPath = file.getCanonicalPath();
                if (canonicalPath == null || canonicalPath.isEmpty()) {
                    a("IO_EXCEPTION", "Unable to fetch filepath");
                } else {
                    b(canonicalPath);
                }
            } catch (Exception e) {
                e.printStackTrace();
                a("IO_EXCEPTION", e.getMessage());
            }
            return Boolean.TRUE;
        }
    }

    public n44(Context context) {
        this.f24487b = context;
    }

    private void a(MethodChannel.Result result, Uri uri, String str, String str2) {
        this.f24486a.submit(new a(this.f24487b, result, uri, str, str2));
    }

    private String c(Uri uri) {
        int columnIndex;
        Cursor cursorQuery = this.f24487b.getContentResolver().query(uri, null, null, null, null);
        String string = (cursorQuery == null || !cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_display_name")) == -1) ? null : cursorQuery.getString(columnIndex);
        if (string == null) {
            string = uri.getLastPathSegment();
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
    }

    private void d(MethodChannel.Result result) {
        result.error("IO_EXCEPTION", "Unable to fetch filename", null);
    }

    private void e(MethodChannel.Result result) {
        result.error("URI_NOT_SUPPORTED", "Uri not supported", null);
    }

    public void b(va2 va2Var, String str) {
        Uri uri = Uri.parse(str);
        if (uri == null) {
            e(va2Var);
            return;
        }
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equals("content")) {
            e(va2Var);
            return;
        }
        String strC = c(uri);
        if (strC == null || strC.isEmpty()) {
            d(va2Var);
            return;
        }
        String strSubstring = strC.substring(0, strC.lastIndexOf(46));
        String strSubstring2 = strC.substring(strC.lastIndexOf(46));
        if (strSubstring == null || strSubstring.isEmpty()) {
            d(va2Var);
        } else {
            a(va2Var, uri, strSubstring, strSubstring2);
        }
    }
}
