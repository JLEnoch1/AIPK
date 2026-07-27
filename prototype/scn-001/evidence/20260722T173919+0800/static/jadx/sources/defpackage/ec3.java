package defpackage;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Size;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.f;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.collections.o;
import kotlin.text.p;

/* JADX INFO: loaded from: classes.dex */
public final class ec3 implements ia2 {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MethodChannel.Result f20451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f20452b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f20453c = Executors.newFixedThreadPool(2);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final Bitmap e(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0 || i <= 0 || i2 <= 0) {
            return bitmap;
        }
        float fMax = Math.max(i / bitmap.getWidth(), i2 / bitmap.getHeight());
        int iB = z33.b((int) Math.ceil(bitmap.getWidth() * fMax), i);
        int iB2 = z33.b((int) Math.ceil(bitmap.getHeight() * fMax), i2);
        Bitmap bitmapCreateScaledBitmap = (bitmap.getWidth() == iB && bitmap.getHeight() == iB2) ? bitmap : Bitmap.createScaledBitmap(bitmap, iB, iB2, true);
        int iB3 = z33.b((bitmapCreateScaledBitmap.getWidth() - i) / 2, 0);
        int iB4 = z33.b((bitmapCreateScaledBitmap.getHeight() - i2) / 2, 0);
        int iD = z33.d(i, bitmapCreateScaledBitmap.getWidth());
        int iD2 = z33.d(i2, bitmapCreateScaledBitmap.getHeight());
        if (iB3 == 0 && iB4 == 0 && iD == bitmapCreateScaledBitmap.getWidth() && iD2 == bitmapCreateScaledBitmap.getHeight()) {
            pn1.e(bitmapCreateScaledBitmap, "{\n            scaled\n        }");
            return bitmapCreateScaledBitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, iB3, iB4, iD, iD2);
        if (bitmapCreateScaledBitmap != bitmap && !bitmapCreateScaledBitmap.isRecycled()) {
            bitmapCreateScaledBitmap.recycle();
        }
        pn1.e(bitmapCreateBitmap, "{\n            val croppe…        cropped\n        }");
        return bitmapCreateBitmap;
    }

    private final Bitmap f(Context context, String str, int i, int i2) {
        if (!p.z(str, "content://", false, 2, null)) {
            return h(str, i, i2);
        }
        Uri uri = Uri.parse(str);
        pn1.e(uri, "parse(source)");
        return g(context, uri, i, i2);
    }

    private final Bitmap g(Context context, Uri uri, int i, int i2) throws IOException {
        int i3;
        int i4;
        if (Build.VERSION.SDK_INT >= 29) {
            return context.getContentResolver().loadThumbnail(uri, new Size(i, i2), null);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                wx.a(inputStreamOpenInputStream, null);
                if (bitmapDecodeStream == null || (i3 = options.outWidth) <= 0 || (i4 = options.outHeight) <= 0) {
                    return null;
                }
                int iMax = Math.max(i3 / i, Math.max(i4 / i2, 1));
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = iMax;
                options2.inPreferredConfig = Bitmap.Config.RGB_565;
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    return null;
                }
                try {
                    Bitmap bitmapDecodeStream2 = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options2);
                    wx.a(inputStreamOpenInputStream, null);
                    return bitmapDecodeStream2;
                } finally {
                }
            } finally {
            }
        }
        return null;
    }

    private final Bitmap h(String str, int i, int i2) {
        int i3;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i4 = options.outWidth;
        if (i4 <= 0 || (i3 = options.outHeight) <= 0) {
            return null;
        }
        int iMax = Math.max(i4 / i, Math.max(i3 / i2, 1));
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = iMax;
        options2.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeFile(str, options2);
    }

    private final void i(Context context, int i, int i2, MethodChannel.Result result) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            result.error("NO_ACTIVITY", "Context is not an Activity", null);
            return;
        }
        try {
            if (!l(activity)) {
                Log.w("ScanAlbumHandler", "No storage permission");
                result.success(o.j());
                return;
            }
            ArrayList arrayList = new ArrayList();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            String[] strArr = {bx.d, "date_added"};
            String str = Build.VERSION.SDK_INT >= 29 ? "is_pending=0" : null;
            int iB = z33.b(i, 0);
            int iB2 = z33.b(i2, 1);
            Bundle bundle = new Bundle();
            bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_added"});
            bundle.putInt("android:query-arg-sort-direction", 1);
            bundle.putInt("android:query-arg-limit", iB2);
            bundle.putInt("android:query-arg-offset", iB);
            if (!(str == null || p.p(str))) {
                bundle.putString("android:query-arg-sql-selection", str);
            }
            Cursor cursorQuery = activity.getContentResolver().query(uri, strArr, bundle, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    int columnIndexOrThrow = cursor2.getColumnIndexOrThrow(bx.d);
                    while (cursor2.moveToNext()) {
                        String string = ContentUris.withAppendedId(uri, cursor2.getLong(columnIndexOrThrow)).toString();
                        pn1.e(string, "withAppendedId(uri, id).toString()");
                        arrayList.add(string);
                    }
                    k34 k34Var = k34.f23233a;
                    wx.a(cursor, null);
                } finally {
                }
            }
            Log.i("ScanAlbumHandler", "Found " + arrayList.size() + " photos, offset=" + iB + ", limit=" + iB2);
            result.success(arrayList);
        } catch (Exception e) {
            Log.e("ScanAlbumHandler", "getRecentPhotos error", e);
            result.error("QUERY_ERROR", e.getMessage(), null);
        }
    }

    private final void j(final Context context, final String str, int i, int i2, final MethodChannel.Result result) {
        if (p.p(str)) {
            result.error("INVALID_PATH", "Empty image path", null);
            return;
        }
        final int iF = z33.f(i, 64, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME);
        final int iF2 = z33.f(i2, 64, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME);
        this.f20453c.execute(new Runnable() { // from class: bc3
            @Override // java.lang.Runnable
            public final void run() {
                ec3.k(this.f2066a, context, str, iF, iF2, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ec3 ec3Var, Context context, String str, int i, int i2, MethodChannel.Result result) {
        pn1.f(ec3Var, "this$0");
        pn1.f(context, "$context");
        pn1.f(str, "$path");
        pn1.f(result, "$result");
        try {
            Bitmap bitmapF = ec3Var.f(context, str, i, i2);
            if (bitmapF == null) {
                ec3Var.n(result, "DECODE_ERROR", "Failed to decode image: " + str);
                return;
            }
            Bitmap bitmapE = ec3Var.e(bitmapF, i, i2);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapE.compress(Bitmap.CompressFormat.JPEG, 75, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (bitmapF != bitmapE && !bitmapF.isRecycled()) {
                bitmapF.recycle();
            }
            if (!bitmapE.isRecycled()) {
                bitmapE.recycle();
            }
            ec3Var.p(result, byteArray);
        } catch (Exception e) {
            Log.e("ScanAlbumHandler", "getThumbnail error", e);
            String message = e.getMessage();
            if (message == null) {
                message = "Thumbnail decode failed";
            }
            ec3Var.n(result, "THUMBNAIL_ERROR", message);
        } catch (OutOfMemoryError e2) {
            Log.e("ScanAlbumHandler", "getThumbnail oom path=" + str, e2);
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "OOM while decoding thumbnail";
            }
            ec3Var.n(result, "THUMBNAIL_OOM", message2);
        }
    }

    private final boolean l(Activity activity) {
        int i = activity.getApplicationInfo().targetSdkVersion;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34 && i >= 34) {
            boolean z = ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_IMAGES") == 0;
            boolean z2 = ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0;
            if (z || z2) {
                return true;
            }
        } else if (i2 < 33 || i < 33) {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                return true;
            }
        } else if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_IMAGES") == 0) {
            return true;
        }
        return false;
    }

    private final void n(final MethodChannel.Result result, final String str, final String str2) {
        this.f20452b.post(new Runnable() { // from class: cc3
            @Override // java.lang.Runnable
            public final void run() {
                ec3.o(result, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(MethodChannel.Result result, String str, String str2) {
        pn1.f(result, "$result");
        pn1.f(str, "$code");
        pn1.f(str2, "$message");
        result.error(str, str2, null);
    }

    private final void p(final MethodChannel.Result result, final Object obj) {
        this.f20452b.post(new Runnable() { // from class: dc3
            @Override // java.lang.Runnable
            public final void run() {
                ec3.q(result, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(MethodChannel.Result result, Object obj) {
        pn1.f(result, "$result");
        result.success(obj);
    }

    private final void r(Context context, MethodChannel.Result result) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            result.error("NO_ACTIVITY", "Context is not an Activity", null);
            return;
        }
        if (l(activity)) {
            Log.i("ScanAlbumHandler", "Already has permission");
            result.success(Boolean.TRUE);
        } else {
            this.f20451a = result;
            int i = activity.getApplicationInfo().targetSdkVersion;
            int i2 = Build.VERSION.SDK_INT;
            ActivityCompat.requestPermissions(activity, (i2 < 34 || i < 34) ? (i2 < 33 || i < 33) ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_IMAGES"} : new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}, 10086);
        }
    }

    @Override // defpackage.ia2
    public void a(Context context, String str, Object obj, MethodChannel.Result result) {
        Integer num;
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        Log.i("ScanAlbumHandler", "onMethodCall: " + str);
        if (result == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1389044430) {
            if (iHashCode != 746581438) {
                if (iHashCode == 1320927798 && str.equals("getThumbnail")) {
                    Map map = obj instanceof Map ? (Map) obj : null;
                    Object obj2 = map != null ? map.get(FileAttachment.KEY_PATH) : null;
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = str2;
                    Object obj3 = map != null ? map.get(MediaFormat.KEY_WIDTH) : null;
                    Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
                    int iIntValue = num2 != null ? num2.intValue() : 200;
                    Object obj4 = map != null ? map.get(MediaFormat.KEY_HEIGHT) : null;
                    num = obj4 instanceof Integer ? (Integer) obj4 : null;
                    j(context, str3, iIntValue, num != null ? num.intValue() : 200, result);
                    return;
                }
            } else if (str.equals("requestPermission")) {
                r(context, result);
                return;
            }
        } else if (str.equals("getRecentPhotos")) {
            Map map2 = obj instanceof Map ? (Map) obj : null;
            Object obj5 = map2 != null ? map2.get("offset") : null;
            Integer num3 = obj5 instanceof Integer ? (Integer) obj5 : null;
            int iIntValue2 = num3 != null ? num3.intValue() : 0;
            Object obj6 = map2 != null ? map2.get("limit") : null;
            num = obj6 instanceof Integer ? (Integer) obj6 : null;
            i(context, iIntValue2, num != null ? num.intValue() : 60, result);
            return;
        }
        result.notImplemented();
    }

    public final void m(int i, int[] iArr) {
        pn1.f(iArr, "grantResults");
        if (i == 10086) {
            int length = iArr.length;
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (iArr[i2] == 0) {
                    z = true;
                    break;
                }
                i2++;
            }
            Log.i("ScanAlbumHandler", "Permission result: " + z);
            MethodChannel.Result result = this.f20451a;
            if (result != null) {
                result.success(Boolean.valueOf(z));
            }
            this.f20451a = null;
        }
    }
}
