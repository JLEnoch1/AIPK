package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.luck.picture.lib.compress.Checker;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.umeng.analytics.pro.bx;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class q62 {

    class a extends PictureThreadUtils.d<Integer[]> {
        final /* synthetic */ Context f;
        final /* synthetic */ Uri g;
        final /* synthetic */ LocalMedia h;

        a(Context context, Uri uri, LocalMedia localMedia) {
            this.f = context;
            this.g = uri;
            this.h = localMedia;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer[] d() {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.f, this.g);
            return new Integer[]{Integer.valueOf(h64.a(mediaMetadataRetriever.extractMetadata(18))), Integer.valueOf(h64.a(mediaMetadataRetriever.extractMetadata(19)))};
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(Integer[] numArr) {
            this.h.W(numArr[0].intValue());
            this.h.H(numArr[1].intValue());
            PictureThreadUtils.d(this);
        }
    }

    class b extends PictureThreadUtils.d<Integer> {
        final /* synthetic */ LocalMedia f;
        final /* synthetic */ Context g;
        final /* synthetic */ fm2 h;

        b(LocalMedia localMedia, Context context, fm2 fm2Var) {
            this.f = localMedia;
            this.g = context;
            this.h = fm2Var;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer d() {
            return Integer.valueOf(jv2.i(this.f.i()) ? q62.h(this.g, this.f.o()) : jv2.j(this.f.i()) ? jv2.e(this.f.o()) ? q62.n(this.g, Uri.parse(this.f.o())) : q62.o(this.f.o()) : 0);
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(Integer num) {
            if (num.intValue() == 6 || num.intValue() == 8) {
                LocalMedia localMedia = this.f;
                localMedia.W(localMedia.f());
                LocalMedia localMedia2 = this.f;
                localMedia2.H(localMedia2.t());
            }
            this.f.N(num.intValue());
            fm2 fm2Var = this.h;
            if (fm2Var != null) {
                fm2Var.a(this.f);
            }
        }
    }

    @Nullable
    public static Uri a(Context context, String str) {
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        String strE = h64.e(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("_display_name", c90.d("IMG_"));
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            contentValues.put("datetaken", strE);
        }
        if (TextUtils.isEmpty(str) || str.startsWith("video")) {
            str = Checker.MIME_TYPE_JPEG;
        }
        contentValues.put("mime_type", str);
        if (externalStorageState.equals("mounted")) {
            if (i >= 29) {
                contentValues.put("relative_path", "DCIM/Camera");
            }
            uriArr[0] = context.getContentResolver().insert(MediaStore.Images.Media.getContentUri("external"), contentValues);
        } else {
            uriArr[0] = context.getContentResolver().insert(MediaStore.Images.Media.getContentUri(UMModuleRegister.INNER), contentValues);
        }
        return uriArr[0];
    }

    public static Bundle b(String str, String[] strArr, int i, int i2) {
        Bundle bundle = new Bundle();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26) {
            bundle.putString("android:query-arg-sql-selection", str);
            bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
            bundle.putString("android:query-arg-sql-sort-order", "_id DESC");
            if (i3 >= 30) {
                bundle.putString("android:query-arg-sql-limit", i + " offset " + i2);
            }
        }
        return bundle;
    }

    @Nullable
    public static Uri c(Context context, String str) {
        Uri[] uriArr = {null};
        String externalStorageState = Environment.getExternalStorageState();
        String strE = h64.e(Long.valueOf(System.currentTimeMillis()));
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("_display_name", c90.d("VID_"));
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            contentValues.put("datetaken", strE);
        }
        if (TextUtils.isEmpty(str) || str.startsWith("image")) {
            str = "video/mp4";
        }
        contentValues.put("mime_type", str);
        if (externalStorageState.equals("mounted")) {
            if (i >= 29) {
                contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
            }
            uriArr[0] = context.getContentResolver().insert(MediaStore.Video.Media.getContentUri("external"), contentValues);
        } else {
            uriArr[0] = context.getContentResolver().insert(MediaStore.Video.Media.getContentUri(UMModuleRegister.INNER), contentValues);
        }
        return uriArr[0];
    }

    public static long d(Context context, boolean z, String str) {
        return z ? l(context, Uri.parse(str)) : m(str);
    }

    @Nullable
    public static String e(Context context, Uri uri) {
        String string = "";
        try {
            Cursor cursorQuery = context.getApplicationContext().getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    cursorQuery.moveToFirst();
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                } finally {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return string;
    }

    public static long f(Context context) {
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {cv2.k() + "%"};
                cursorQuery = md3.b() ? context.getApplicationContext().getContentResolver().query(MediaStore.Files.getContentUri("external"), null, b("_data like ?", strArr, 1, 0), null) : context.getApplicationContext().getContentResolver().query(MediaStore.Files.getContentUri("external"), null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                if (cursorQuery != null && cursorQuery.getCount() > 0 && cursorQuery.moveToFirst()) {
                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"));
                    cursorQuery.close();
                    return j;
                }
                if (cursorQuery == null) {
                    return -1L;
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery == null) {
                    return -1L;
                }
            }
            cursorQuery.close();
            return -1L;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int g(Context context) {
        Cursor cursorQuery = null;
        try {
            try {
                String[] strArr = {cv2.k() + "%"};
                cursorQuery = md3.b() ? context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, b("_data like ?", strArr, 1, 0), null) : context.getApplicationContext().getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, null, "_data like ?", strArr, "_id DESC limit 1 offset 0");
                if (cursorQuery == null || cursorQuery.getCount() <= 0 || !cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return -1;
                }
                int i = c90.a(cursorQuery.getLong(cursorQuery.getColumnIndex("date_added"))) <= 1 ? cursorQuery.getInt(cursorQuery.getColumnIndex(bx.d)) : -1;
                cursorQuery.close();
                return i;
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return -1;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        throw th;
    }

    public static int h(Context context, String str) throws Throwable {
        InputStream inputStreamOpenInputStream;
        InputStream inputStream = null;
        ExifInterface exifInterface = null;
        InputStream inputStream2 = null;
        try {
            try {
                if (md3.a() && jv2.e(str)) {
                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(str));
                    if (inputStreamOpenInputStream != null) {
                        try {
                            exifInterface = new ExifInterface(inputStreamOpenInputStream);
                        } catch (Exception e) {
                            e = e;
                            inputStream2 = inputStreamOpenInputStream;
                            e.printStackTrace();
                            cv2.d(inputStream2);
                            return 0;
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamOpenInputStream;
                            cv2.d(inputStream);
                            throw th;
                        }
                    }
                } else {
                    exifInterface = new ExifInterface(str);
                    inputStreamOpenInputStream = null;
                }
                int attributeInt = exifInterface != null ? exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1) : 0;
                cv2.d(inputStreamOpenInputStream);
                return attributeInt;
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int[]] */
    public static int[] i(Context context, Uri uri) throws Throwable {
        int i;
        int i2;
        BitmapFactory.Options options;
        int i3;
        int i4;
        ?? r2 = 0;
        ParcelFileDescriptor parcelFileDescriptor = null;
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                            i3 = options.outWidth;
                        } catch (Exception e) {
                            e = e;
                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            i = 0;
                            e.printStackTrace();
                            cv2.d(parcelFileDescriptor);
                            i2 = 0;
                            r2 = i;
                            return new int[]{r2, i2};
                        }
                        try {
                            i2 = options.outHeight;
                            i4 = i3;
                        } catch (Exception e2) {
                            e = e2;
                            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                            i = i3;
                            e.printStackTrace();
                            cv2.d(parcelFileDescriptor);
                            i2 = 0;
                            r2 = i;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r2 = parcelFileDescriptorOpenFileDescriptor;
                        cv2.d(r2);
                        throw th;
                    }
                } else {
                    i2 = 0;
                    i4 = 0;
                }
                cv2.d(parcelFileDescriptorOpenFileDescriptor);
                r2 = i4;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        return new int[]{r2, i2};
    }

    public static int[] j(String str) {
        int attributeInt;
        int attributeInt2;
        ExifInterface exifInterface;
        try {
            exifInterface = new ExifInterface(str);
            attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_IMAGE_WIDTH, 1);
        } catch (Exception e) {
            e = e;
            attributeInt = 0;
        }
        try {
            attributeInt2 = exifInterface.getAttributeInt(ExifInterface.TAG_IMAGE_LENGTH, 1);
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            attributeInt2 = 0;
        }
        return new int[]{attributeInt, attributeInt2};
    }

    public static int[] k(Context context, String str) {
        int[] iArr = new int[2];
        Cursor cursorQuery = null;
        try {
            try {
                if (Build.VERSION.SDK_INT >= 26 && (cursorQuery = context.getApplicationContext().getContentResolver().query(Uri.parse(str), null, null, null)) != null) {
                    cursorQuery.moveToFirst();
                    iArr[0] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(MediaFormat.KEY_WIDTH));
                    iArr[1] = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(MediaFormat.KEY_HEIGHT));
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorQuery != null) {
                }
            }
            return iArr;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    private static long l(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            Objects.requireNonNull(strExtractMetadata);
            return Long.parseLong(strExtractMetadata);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    private static long m(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            Objects.requireNonNull(strExtractMetadata);
            return Long.parseLong(strExtractMetadata);
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public static int n(Context context, Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(context, uri);
            int iA = h64.a(mediaMetadataRetriever.extractMetadata(24));
            if (iA != 90) {
                return iA != 270 ? 0 : 8;
            }
            return 6;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int o(String str) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            int iA = h64.a(mediaMetadataRetriever.extractMetadata(24));
            if (iA != 90) {
                return iA != 270 ? 0 : 8;
            }
            return 6;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static void p(Context context, Uri uri, LocalMedia localMedia) {
        PictureThreadUtils.h(new a(context, uri, localMedia));
    }

    public static int[] q(String str) {
        int[] iArr = new int[2];
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            iArr[0] = h64.a(mediaMetadataRetriever.extractMetadata(18));
            iArr[1] = h64.a(mediaMetadataRetriever.extractMetadata(19));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return iArr;
    }

    public static boolean r(int i, int i2) {
        return i2 > i * 3;
    }

    public static boolean s(LocalMedia localMedia) {
        if (localMedia != null) {
            return localMedia.f() > localMedia.t() * 3;
        }
        return false;
    }

    public static void t(Context context, int i) {
        try {
            context.getApplicationContext().getContentResolver().delete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{Long.toString(i)});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void u(Context context, LocalMedia localMedia, boolean z, boolean z2, fm2<LocalMedia> fm2Var) {
        if (!jv2.i(localMedia.i()) || z) {
            if (!jv2.j(localMedia.i()) || z2) {
                if (localMedia.l() == -1) {
                    PictureThreadUtils.h(new b(localMedia, context, fm2Var));
                } else if (fm2Var != null) {
                    fm2Var.a(localMedia);
                }
            }
        }
    }

    public static void v(Context context, LocalMedia localMedia, boolean z, boolean z2) {
        if (!jv2.i(localMedia.i()) || z) {
            if (!jv2.j(localMedia.i()) || z2) {
                int iH = jv2.i(localMedia.i()) ? h(context, localMedia.o()) : jv2.j(localMedia.i()) ? jv2.e(localMedia.o()) ? n(context, Uri.parse(localMedia.o())) : o(localMedia.o()) : 0;
                if (iH == 6 || iH == 8) {
                    localMedia.W(localMedia.f());
                    localMedia.H(localMedia.t());
                }
                localMedia.N(iH);
            }
        }
    }
}
