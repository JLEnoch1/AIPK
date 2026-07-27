package f4;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.secret.prettyhezi.MainApplication;
import g4.h;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f10102a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10103a;

        a(String str) {
            this.f10103a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a(this.f10103a, true);
        }
    }

    public static void a(String str, boolean z5) {
        int iLastIndexOf = str.lastIndexOf(46);
        String str2 = "BeautyBox_" + f10102a + "_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ((iLastIndexOf < 0 || iLastIndexOf < str.length() + (-7)) ? ".mp4" : str.substring(iLastIndexOf).toLowerCase());
        f10102a++;
        StringBuilder sb = new StringBuilder();
        String str3 = File.separator;
        sb.append(str3);
        sb.append("BeautyBox");
        String string = sb.toString();
        String str4 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).toString() + string;
        String str5 = str4 + str3 + str2;
        boolean z6 = !str.startsWith(MainApplication.f6868r.getFilesDir().getAbsolutePath());
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = h.j().getContentResolver();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str2);
            contentValues.put("mime_type", "video/mp4");
            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES + string);
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues));
                if (z6) {
                    b.d(str, outputStreamOpenOutputStream);
                } else {
                    FileInputStream fileInputStream = new FileInputStream(str);
                    byte[] bArr = new byte[40960];
                    while (true) {
                        int i6 = fileInputStream.read(bArr);
                        if (i6 <= 0) {
                            break;
                        } else {
                            outputStreamOpenOutputStream.write(bArr, 0, i6);
                        }
                    }
                    outputStreamOpenOutputStream.flush();
                    fileInputStream.close();
                    outputStreamOpenOutputStream.close();
                }
            } catch (Exception e6) {
                e6.printStackTrace();
            }
        } else {
            File file = new File(str4);
            if (!file.exists()) {
                file.mkdir();
            }
            if (z6) {
                b.e(str, str5);
            } else {
                g4.c.b(str, str5);
            }
            h.j().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + str5)));
        }
        if (z5) {
            h.j().I("Saved to " + str5.substring(Environment.getExternalStorageDirectory().getAbsolutePath().length()));
        }
    }

    public static void b(String str) {
        h.j().s(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, new a(str));
    }
}
