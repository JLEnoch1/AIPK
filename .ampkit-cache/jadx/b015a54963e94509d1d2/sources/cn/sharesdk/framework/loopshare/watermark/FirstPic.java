package cn.sharesdk.framework.loopshare.watermark;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Pair;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.onekeyshare.OnekeyShare;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.umeng.analytics.pro.bx;
import defpackage.g83;
import defpackage.j33;
import defpackage.qe1;
import defpackage.vl;
import defpackage.z23;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes.dex */
public class FirstPic {

    public interface AnalyzeCallback {
        void onAnalyzeFailed();

        void onAnalyzeSuccess(Bitmap bitmap, String str);
    }

    public static void a(final Context context, final ReadQrImageListener readQrImageListener) {
        if (Build.VERSION.SDK_INT <= 24) {
            if (readQrImageListener != null) {
                readQrImageListener.onFailed(new Throwable("The minimum version supported for this feature is 7.0"), -2);
            }
        } else {
            if (context == null) {
                if (readQrImageListener == null) {
                    return;
                } else {
                    readQrImageListener.onFailed(new Throwable("Please set Contenxt"), -4);
                }
            }
            new Thread() { // from class: cn.sharesdk.framework.loopshare.watermark.FirstPic.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        Pair<Long, String> pairA = (e.b() || e.a()) ? FirstPic.a(context) : FirstPic.b(context);
                        if (pairA == null) {
                            ReadQrImageListener readQrImageListener2 = readQrImageListener;
                            if (readQrImageListener2 != null) {
                                readQrImageListener2.onFailed(new Throwable("读取截屏相册图片失败，请检查是否有图片"), -1);
                                return;
                            }
                            return;
                        }
                        String str = (String) pairA.second;
                        SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, " 相册第一张图片的路径为: " + str);
                        if (TextUtils.isEmpty(str)) {
                            ReadQrImageListener readQrImageListener3 = readQrImageListener;
                            if (readQrImageListener3 != null) {
                                readQrImageListener3.onFailed(new Throwable("读取相册图片失败"), -1);
                            }
                        } else {
                            FirstPic.a(context, str, readQrImageListener);
                        }
                        SSDKLog.b().d(OnekeyShare.SHARESDK_TAG, "pairPath: " + str);
                    } catch (Throwable th) {
                        SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "解析二维码异常 " + th);
                        ReadQrImageListener readQrImageListener4 = readQrImageListener;
                        if (readQrImageListener4 != null) {
                            readQrImageListener4.onFailed(th, -3);
                        }
                    }
                }
            }.start();
        }
    }

    public static Pair<Long, String> b(Context context) {
        try {
            String str = Environment.getExternalStorageDirectory().toString() + "/DCIM/Camera";
            String strC = c();
            String[] strArr = {"_data", "date_modified"};
            String[] strArr2 = {a(str)};
            String[] strArr3 = {a(strC)};
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "bucket_id = ?", strArr2, "date_modified DESC");
            Pair<Long, String> pair = cursorQuery.moveToFirst() ? new Pair<>(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("date_modified"))), cursorQuery.getString(cursorQuery.getColumnIndex("_data"))) : null;
            Cursor cursorQuery2 = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "bucket_id = ?", strArr3, "date_modified DESC");
            Pair<Long, String> pair2 = cursorQuery2.moveToFirst() ? new Pair<>(Long.valueOf(cursorQuery2.getLong(cursorQuery2.getColumnIndex("date_modified"))), cursorQuery2.getString(cursorQuery2.getColumnIndex("_data"))) : null;
            if (!cursorQuery2.isClosed()) {
                cursorQuery2.close();
            }
            if (pair != null && pair2 != null) {
                return ((Long) pair.first).longValue() > ((Long) pair2.first).longValue() ? pair : pair2;
            }
            if (pair != null && pair2 == null) {
                return pair;
            }
            if (pair != null || pair2 == null) {
                return null;
            }
            return pair2;
        } catch (Throwable th) {
            SSDKLog.b().w("getLatestPhoto catch: " + th);
            return null;
        }
    }

    private static String c() {
        String str = Environment.getExternalStorageDirectory().toString() + "/DCIM/Screenshots";
        if (new File(str).exists()) {
            return str;
        }
        return Environment.getExternalStorageDirectory().toString() + "/Pictures/Screenshots";
    }

    public static Pair<Long, String> a(Context context) {
        String strA;
        try {
            if (e.b()) {
                strA = b();
            } else {
                strA = e.a() ? a() : null;
            }
            String[] strArr = {"_data", "date_modified"};
            String[] strArr2 = {a(strA)};
            Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "bucket_id = ?", strArr2, "date_modified DESC");
            if (cursorQuery.moveToFirst()) {
                new Pair(Long.valueOf(cursorQuery.getLong(cursorQuery.getColumnIndex("date_modified"))), cursorQuery.getString(cursorQuery.getColumnIndex("_data")));
            }
            Cursor cursorQuery2 = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "bucket_id = ?", strArr2, "date_modified DESC");
            Pair<Long, String> pair = cursorQuery2.moveToFirst() ? new Pair<>(Long.valueOf(cursorQuery2.getLong(cursorQuery2.getColumnIndex("date_modified"))), cursorQuery2.getString(cursorQuery2.getColumnIndex("_data"))) : null;
            if (!cursorQuery2.isClosed()) {
                cursorQuery2.close();
            }
            if (pair != null) {
                return pair;
            }
            return null;
        } catch (Throwable th) {
            SSDKLog.b().w("getOVLatestPhoto catch: " + th);
            return null;
        }
    }

    private static String b() {
        return Environment.getExternalStorageDirectory().toString() + "/Screenshot";
    }

    private static String a(String str) {
        return String.valueOf(str.toLowerCase().hashCode());
    }

    private static String a() {
        return Environment.getExternalStorageDirectory().toString() + "/Pictures/Screenshots";
    }

    private static Bitmap a(Context context, Uri uri, ReadQrImageListener readQrImageListener) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            parcelFileDescriptorOpenFileDescriptor.close();
            return bitmapDecodeFileDescriptor;
        } catch (IOException e) {
            if (readQrImageListener == null) {
                return null;
            }
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, " getBitmapFromPath catch ");
            readQrImageListener.onFailed(e, -1);
            return null;
        }
    }

    public static Uri a(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{bx.d}, "_data=? ", new String[]{str}, null);
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            int i = cursorQuery.getInt(cursorQuery.getColumnIndex(bx.d));
            return Uri.withAppendedPath(Uri.parse("content://media/external/images/media"), "" + i);
        }
        if (!new File(str).exists()) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", str);
        return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    public static void a(Context context, String str, ReadQrImageListener readQrImageListener) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        Bitmap bitmapA = a(context, a(context, str), readQrImageListener);
        options.inJustDecodeBounds = false;
        int i = (int) (options.outHeight / 400.0f);
        options.inSampleSize = i > 0 ? i : 1;
        a(bitmapA, readQrImageListener);
    }

    public static void a(Bitmap bitmap, ReadQrImageListener readQrImageListener) {
        if (bitmap == null && readQrImageListener != null) {
            readQrImageListener.onFailed(new Throwable("读取相册图片失败"), -1);
            return;
        }
        Bitmap bitmapA = a(bitmap);
        int width = bitmapA.getWidth();
        int height = bitmapA.getHeight();
        int[] iArr = new int[width * height];
        bitmapA.getPixels(iArr, 0, width, 0, 0, width, height);
        z23 z23Var = new z23();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        DecodeHintType decodeHintType = DecodeHintType.TRY_HARDER;
        Boolean bool = Boolean.TRUE;
        enumMap.put(decodeHintType, bool);
        enumMap.put(DecodeHintType.PURE_BARCODE, bool);
        enumMap.put(DecodeHintType.CHARACTER_SET, "utf-8");
        try {
            g83 g83VarB = z23Var.b(new vl(new qe1(new j33(width, height, iArr))));
            if (readQrImageListener != null) {
                readQrImageListener.onSucessed(g83VarB.g());
            }
        } catch (ChecksumException e) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "解析二维码异常 " + e);
            if (readQrImageListener != null) {
                readQrImageListener.onFailed(e, -3);
            }
        } catch (FormatException e2) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "解析二维码异常 " + e2);
            if (readQrImageListener != null) {
                readQrImageListener.onFailed(e2, -3);
            }
        } catch (NotFoundException e3) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "解析二维码异常 " + e3);
            if (readQrImageListener != null) {
                readQrImageListener.onFailed(e3, -3);
            }
        } catch (Throwable th) {
            SSDKLog.b().e(OnekeyShare.SHARESDK_TAG, "解析二维码异常 " + th);
            if (readQrImageListener != null) {
                readQrImageListener.onFailed(th, -3);
            }
        }
    }

    private static Bitmap a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
        int i = 90;
        while (byteArrayOutputStream.toByteArray().length / 1024 > 50) {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            i -= 10;
        }
        return BitmapFactory.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, null);
    }
}
