package cn.sharesdk.framework.loopshare.watermark;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.mob.MobSDK;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2800a = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/watermark";

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, " 拷贝文件的目标路径为空 ");
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, " 拷贝文件不存在 ");
            return;
        }
        a();
        File file2 = new File(f2800a + HXBridgeUtil.SPLIT_MARK + file.getName());
        a(file, file2);
        MediaScannerConnection.scanFile(context, new String[]{file2.getPath()}, null, null);
    }

    private static void a() {
        File file = new File(f2800a);
        if (file.exists()) {
            return;
        }
        try {
            file.mkdirs();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void a(File file, File file2) {
        if (file.getAbsolutePath().equals(file2.getAbsolutePath())) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i >= 0) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    fileOutputStream.close();
                    SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "copyFile 执行完毕, src " + file.length() + " dest: " + file2.length());
                    return;
                }
            }
        } catch (IOException e) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "拷贝文件到相册失败: " + e);
        }
    }

    public static void a(File file) {
        ContentResolver contentResolver = MobSDK.getContext().getContentResolver();
        try {
            Uri uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, a(file, System.currentTimeMillis()));
            if (uriInsert != null) {
                byte[] bArr = new byte[1024];
                FileOutputStream fileOutputStream = new FileOutputStream(contentResolver.openFileDescriptor(uriInsert, "w").getFileDescriptor());
                FileInputStream fileInputStream = new FileInputStream(file);
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        fileInputStream.close();
                        fileOutputStream.flush();
                        Intent intent = new Intent();
                        intent.setAction("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                        intent.setData(uriInsert);
                        MobSDK.getContext().sendBroadcast(intent);
                        SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "视频拷贝到相册完成");
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } else {
                SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "此款机型拷贝到相册失败，localUri is null, insert MediaStore failed， 将会再次尝试一下别的路径");
                a(MobSDK.getContext(), file.getAbsolutePath());
                SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "别的路径尝试拷贝完成");
            }
        } catch (Throwable th) {
            try {
                a(MobSDK.getContext(), file.getAbsolutePath());
            } catch (Throwable th2) {
                SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "异常处理下再次执行拷贝依然失败" + th2);
            }
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "Failed to insert media file " + th);
        }
    }

    public static ContentValues a(File file, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", file.getName());
        contentValues.put("description", "water mark video");
        contentValues.put("title", file.getName());
        contentValues.put("_display_name", file.getName());
        contentValues.put("mime_type", "video/*");
        contentValues.put("datetaken", Long.valueOf(j));
        contentValues.put("date_modified", Long.valueOf(j));
        contentValues.put("date_added", Long.valueOf(j));
        contentValues.put("_data", file.getAbsolutePath());
        contentValues.put("_size", Long.valueOf(file.length()));
        return contentValues;
    }
}
