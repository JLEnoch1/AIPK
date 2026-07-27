package com.fluttercandies.photo_manager.core.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.e31;
import defpackage.jr;
import defpackage.k34;
import defpackage.o62;
import defpackage.of;
import defpackage.pn1;
import defpackage.qf;
import defpackage.qz1;
import defpackage.tz;
import defpackage.wx;
import defpackage.xw0;
import defpackage.z74;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.k;
import kotlin.collections.o;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public interface IDBUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9182a = a.f9183a;

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0, types: [T, java.io.ByteArrayInputStream] */
        public static of A(IDBUtils iDBUtils, Context context, byte[] bArr, String str, String str2, String str3) throws IOException {
            Pair pair;
            Pair pair2;
            pn1.f(context, f.X);
            pn1.f(bArr, "bytes");
            pn1.f(str, "title");
            pn1.f(str2, IBaseDBOperator.ORDER_BY_DESC);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = new ByteArrayInputStream(bArr);
            long j = 1000;
            long jCurrentTimeMillis = System.currentTimeMillis() / j;
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) ref$ObjectRef.element);
                pair = new Pair(Integer.valueOf(bitmapDecodeStream.getWidth()), Integer.valueOf(bitmapDecodeStream.getHeight()));
            } catch (Exception unused) {
                pair = new Pair(0, 0);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
            if (strGuessContentTypeFromName == null) {
                strGuessContentTypeFromName = URLConnection.guessContentTypeFromStream((InputStream) ref$ObjectRef.element);
            }
            if (strGuessContentTypeFromName == null) {
                strGuessContentTypeFromName = "image/*";
            }
            try {
                ExifInterface exifInterface = new ExifInterface((InputStream) ref$ObjectRef.element);
                a aVar = IDBUtils.f9182a;
                pair2 = new Pair(Integer.valueOf(aVar.f() ? exifInterface.getRotationDegrees() : 0), aVar.f() ? null : exifInterface.getLatLong());
            } catch (Exception unused2) {
                pair2 = new Pair(0, null);
            }
            int iIntValue3 = ((Number) pair2.component1()).intValue();
            double[] dArr = (double[]) pair2.component2();
            B(ref$ObjectRef, bArr);
            ContentValues contentValues = new ContentValues();
            contentValues.put("media_type", (Integer) 1);
            contentValues.put("description", str2);
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", strGuessContentTypeFromName);
            contentValues.put("title", str);
            contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
            contentValues.put(MediaFormat.KEY_WIDTH, Integer.valueOf(iIntValue));
            contentValues.put(MediaFormat.KEY_HEIGHT, Integer.valueOf(iIntValue2));
            if (IDBUtils.f9182a.f()) {
                contentValues.put("datetaken", Long.valueOf(jCurrentTimeMillis * j));
                contentValues.put("orientation", Integer.valueOf(iIntValue3));
                if (str3 != null) {
                    contentValues.put("relative_path", str3);
                }
            }
            if (dArr != null) {
                contentValues.put("latitude", Double.valueOf(k.s(dArr)));
                contentValues.put("longitude", Double.valueOf(k.y(dArr)));
            }
            InputStream inputStream = (InputStream) ref$ObjectRef.element;
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            pn1.e(uri, "EXTERNAL_CONTENT_URI");
            return x(iDBUtils, context, inputStream, uri, contentValues, false, 16, null);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.io.ByteArrayInputStream] */
        private static void B(Ref$ObjectRef<ByteArrayInputStream> ref$ObjectRef, byte[] bArr) {
            ref$ObjectRef.element = new ByteArrayInputStream(bArr);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.io.FileInputStream] */
        private static void C(Ref$ObjectRef<FileInputStream> ref$ObjectRef, File file) {
            ref$ObjectRef.element = new FileInputStream(file);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v0, types: [T, java.io.FileInputStream] */
        public static of D(IDBUtils iDBUtils, Context context, String str, String str2, String str3, String str4) throws IOException {
            Pair pair;
            Ref$ObjectRef ref$ObjectRef;
            double[] dArr;
            boolean z;
            pn1.f(context, f.X);
            pn1.f(str, "fromPath");
            pn1.f(str2, "title");
            pn1.f(str3, IBaseDBOperator.ORDER_BY_DESC);
            tz.a(str);
            File file = new File(str);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = new FileInputStream(file);
            long j = 1000;
            long jCurrentTimeMillis = System.currentTimeMillis() / j;
            z74.a aVarB = z74.f28641a.b(str);
            String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str2);
            if (strGuessContentTypeFromName == null) {
                strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
            }
            if (strGuessContentTypeFromName == null) {
                strGuessContentTypeFromName = "video/*";
            }
            try {
                ExifInterface exifInterface = new ExifInterface((InputStream) ref$ObjectRef2.element);
                a aVar = IDBUtils.f9182a;
                pair = new Pair(Integer.valueOf(aVar.f() ? exifInterface.getRotationDegrees() : 0), aVar.f() ? null : exifInterface.getLatLong());
            } catch (Exception unused) {
                pair = new Pair(0, null);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            double[] dArr2 = (double[]) pair.component2();
            E(ref$ObjectRef2, file);
            a aVar2 = IDBUtils.f9182a;
            if (aVar2.f()) {
                ref$ObjectRef = ref$ObjectRef2;
                dArr = dArr2;
                z = false;
            } else {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                String absolutePath = file.getAbsolutePath();
                ref$ObjectRef = ref$ObjectRef2;
                pn1.e(absolutePath, "file.absolutePath");
                String path = externalStorageDirectory.getPath();
                pn1.e(path, "dir.path");
                dArr = dArr2;
                z = p.z(absolutePath, path, false, 2, null);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("media_type", (Integer) 3);
            contentValues.put("description", str3);
            contentValues.put("title", str2);
            contentValues.put("_display_name", str2);
            contentValues.put("mime_type", strGuessContentTypeFromName);
            contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("duration", aVarB.a());
            contentValues.put(MediaFormat.KEY_WIDTH, aVarB.c());
            contentValues.put(MediaFormat.KEY_HEIGHT, aVarB.b());
            if (aVar2.f()) {
                contentValues.put("datetaken", Long.valueOf(jCurrentTimeMillis * j));
                contentValues.put("orientation", Integer.valueOf(iIntValue));
                if (str4 != null) {
                    contentValues.put("relative_path", str4);
                }
            }
            if (dArr != null) {
                contentValues.put("latitude", Double.valueOf(k.s(dArr)));
                contentValues.put("longitude", Double.valueOf(k.y(dArr)));
            }
            if (z) {
                contentValues.put("_data", str);
            }
            InputStream inputStream = (InputStream) ref$ObjectRef.element;
            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            pn1.e(uri, "EXTERNAL_CONTENT_URI");
            return w(iDBUtils, context, inputStream, uri, contentValues, z);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.io.FileInputStream] */
        private static void E(Ref$ObjectRef<FileInputStream> ref$ObjectRef, File file) {
            ref$ObjectRef.element = new FileInputStream(file);
        }

        public static Void F(IDBUtils iDBUtils, String str) {
            pn1.f(str, "msg");
            throw new RuntimeException(str);
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static of G(IDBUtils iDBUtils, Cursor cursor, Context context, boolean z) {
            long jT;
            pn1.f(cursor, "$receiver");
            pn1.f(context, f.X);
            String strW = iDBUtils.w(cursor, "_data");
            if (z && (!p.p(strW)) && !new File(strW).exists()) {
                return null;
            }
            long jT2 = iDBUtils.t(cursor, bx.d);
            a aVar = IDBUtils.f9182a;
            if (aVar.f()) {
                jT = iDBUtils.t(cursor, "datetaken") / ((long) 1000);
                if (jT == 0) {
                    jT = iDBUtils.t(cursor, "date_added");
                }
            } else {
                jT = iDBUtils.t(cursor, "date_added");
            }
            int iK = iDBUtils.k(cursor, "media_type");
            String strW2 = iDBUtils.w(cursor, "mime_type");
            long jT3 = iK == 1 ? 0L : iDBUtils.t(cursor, "duration");
            int iK2 = iDBUtils.k(cursor, MediaFormat.KEY_WIDTH);
            int iK3 = iDBUtils.k(cursor, MediaFormat.KEY_HEIGHT);
            String strW3 = iDBUtils.w(cursor, "_display_name");
            long jT4 = iDBUtils.t(cursor, "date_modified");
            int iK4 = iDBUtils.k(cursor, "orientation");
            String strW4 = aVar.f() ? iDBUtils.w(cursor, "relative_path") : null;
            if (iK2 == 0 || iK3 == 0) {
                if (iK == 1) {
                    try {
                        if (!StringsKt__StringsKt.C(strW2, "svg", false, 2, null)) {
                            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(u(iDBUtils, jT2, iDBUtils.y(iK), false, 4, null));
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    ExifInterface exifInterface = new ExifInterface(inputStreamOpenInputStream);
                                    String attribute = exifInterface.getAttribute(ExifInterface.TAG_IMAGE_WIDTH);
                                    if (attribute != null) {
                                        pn1.e(attribute, "getAttribute(ExifInterface.TAG_IMAGE_WIDTH)");
                                        iK2 = Integer.parseInt(attribute);
                                    }
                                    String attribute2 = exifInterface.getAttribute(ExifInterface.TAG_IMAGE_LENGTH);
                                    if (attribute2 != null) {
                                        pn1.e(attribute2, "getAttribute(ExifInterface.TAG_IMAGE_LENGTH)");
                                        iK3 = Integer.parseInt(attribute2);
                                    }
                                    wx.a(inputStreamOpenInputStream, null);
                                } finally {
                                }
                            }
                        } else if (iK == 3) {
                            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                            mediaMetadataRetriever.setDataSource(strW);
                            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                            iK2 = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : 0;
                            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                            iK3 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : 0;
                            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                            if (strExtractMetadata3 != null) {
                                iK4 = Integer.parseInt(strExtractMetadata3);
                            }
                            if (aVar.f()) {
                                mediaMetadataRetriever.close();
                            } else {
                                mediaMetadataRetriever.release();
                            }
                        }
                    } catch (Throwable th) {
                        qz1.b(th);
                    }
                }
            }
            return new of(jT2, strW, jT3, jT, iK2, iK3, iDBUtils.y(iK), strW3, jT4, iK4, null, null, strW4, strW2, 3072, null);
        }

        public static /* synthetic */ of H(IDBUtils iDBUtils, Cursor cursor, Context context, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAssetEntity");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            return iDBUtils.h(cursor, context, z);
        }

        public static boolean a(IDBUtils iDBUtils, Context context, String str) throws IOException {
            pn1.f(context, f.X);
            pn1.f(str, "id");
            Cursor cursorQuery = context.getContentResolver().query(iDBUtils.o(), new String[]{bx.d}, "_id = ?", new String[]{str}, null);
            try {
                Cursor cursor = cursorQuery;
                if (cursor == null) {
                    wx.a(cursorQuery, null);
                    return false;
                }
                boolean z = cursor.getCount() >= 1;
                wx.a(cursorQuery, null);
                return z;
            } finally {
            }
        }

        public static void b(IDBUtils iDBUtils, Context context) {
            pn1.f(context, f.X);
        }

        public static int c(IDBUtils iDBUtils, int i) {
            return o62.f24744a.a(i);
        }

        public static Uri d(IDBUtils iDBUtils) {
            return IDBUtils.f9182a.a();
        }

        public static int e(IDBUtils iDBUtils, Context context, xw0 xw0Var, int i) throws IOException {
            pn1.f(context, f.X);
            pn1.f(xw0Var, "option");
            ContentResolver contentResolver = context.getContentResolver();
            ArrayList<String> arrayList = new ArrayList<>();
            String strB = xw0Var.b(i, arrayList, false);
            String strD = xw0Var.d();
            Uri uriO = iDBUtils.o();
            String[] strArr = {bx.d};
            Object[] array = arrayList.toArray(new String[0]);
            pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            Cursor cursorQuery = contentResolver.query(uriO, strArr, strB, (String[]) array, strD);
            try {
                Cursor cursor = cursorQuery;
                int count = cursor != null ? cursor.getCount() : 0;
                wx.a(cursorQuery, null);
                return count;
            } finally {
            }
        }

        public static /* synthetic */ of f(IDBUtils iDBUtils, Context context, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAssetEntity");
            }
            if ((i & 4) != 0) {
                z = true;
            }
            return iDBUtils.c(context, str, z);
        }

        public static List<of> g(IDBUtils iDBUtils, Context context, xw0 xw0Var, int i, int i2, int i3) throws IOException {
            pn1.f(context, f.X);
            pn1.f(xw0Var, "option");
            ContentResolver contentResolver = context.getContentResolver();
            ArrayList<String> arrayList = new ArrayList<>();
            String strB = xw0Var.b(i3, arrayList, false);
            String strD = xw0Var.d();
            Uri uriO = iDBUtils.o();
            String[] strArrKeys = iDBUtils.keys();
            Object[] array = arrayList.toArray(new String[0]);
            pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            Cursor cursorQuery = contentResolver.query(uriO, strArrKeys, strB, (String[]) array, strD);
            if (cursorQuery == null) {
                return o.j();
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                ArrayList arrayList2 = new ArrayList();
                cursor2.moveToPosition(i - 1);
                while (cursor2.moveToNext()) {
                    of ofVarH = iDBUtils.h(cursor2, context, false);
                    if (ofVarH != null) {
                        arrayList2.add(ofVarH);
                        if (arrayList2.size() == i2 - i) {
                            break;
                        }
                    }
                }
                wx.a(cursor, null);
                return arrayList2;
            } finally {
            }
        }

        public static List<String> h(IDBUtils iDBUtils, Context context, List<String> list) throws IOException {
            pn1.f(context, f.X);
            pn1.f(list, MemberChangeAttachment.TAG_ACCOUNTS);
            List<String> list2 = list;
            int i = 0;
            if (list2.size() > 500) {
                ArrayList arrayList = new ArrayList();
                int size = list2.size();
                int i2 = size / 500;
                if (size % 500 != 0) {
                    i2++;
                }
                while (i < i2) {
                    arrayList.addAll(iDBUtils.m(context, list.subList(i * 500, i == i2 + (-1) ? list2.size() : ((i + 1) * 500) - 1)));
                    i++;
                }
                return arrayList;
            }
            String[] strArr = {bx.d, "media_type", "_data"};
            String str = "_id in (" + CollectionsKt___CollectionsKt.U(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new e31<String, CharSequence>() { // from class: com.fluttercandies.photo_manager.core.utils.IDBUtils$getAssetsPath$idSelection$1
                @Override // defpackage.e31
                public final CharSequence invoke(String str2) {
                    pn1.f(str2, "it");
                    return "?";
                }
            }, 30, null) + ')';
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriO = iDBUtils.o();
            Object[] array = list2.toArray(new String[0]);
            pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            Cursor cursorQuery = contentResolver.query(uriO, strArr, str, (String[]) array, null);
            if (cursorQuery == null) {
                return o.j();
            }
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap();
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    map.put(iDBUtils.w(cursor2, bx.d), iDBUtils.w(cursor2, "_data"));
                }
                k34 k34Var = k34.f23233a;
                wx.a(cursor, null);
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) map.get(it.next());
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                }
                return arrayList2;
            } finally {
            }
        }

        public static List<String> i(IDBUtils iDBUtils, Context context) throws IOException {
            pn1.f(context, f.X);
            Cursor cursorQuery = context.getContentResolver().query(iDBUtils.o(), null, null, null, null);
            if (cursorQuery == null) {
                return o.j();
            }
            Cursor cursor = cursorQuery;
            try {
                String[] columnNames = cursor.getColumnNames();
                pn1.e(columnNames, "it.columnNames");
                List<String> listC = k.C(columnNames);
                wx.a(cursor, null);
                return listC;
            } finally {
            }
        }

        public static String j(IDBUtils iDBUtils) {
            return "_id = ?";
        }

        public static int k(IDBUtils iDBUtils, Cursor cursor, String str) {
            pn1.f(cursor, "$receiver");
            pn1.f(str, "columnName");
            return cursor.getInt(cursor.getColumnIndex(str));
        }

        public static long l(IDBUtils iDBUtils, Cursor cursor, String str) {
            pn1.f(cursor, "$receiver");
            pn1.f(str, "columnName");
            return cursor.getLong(cursor.getColumnIndex(str));
        }

        public static int m(IDBUtils iDBUtils, int i) {
            if (i == 1) {
                return 1;
            }
            if (i != 2) {
                return i != 3 ? 0 : 2;
            }
            return 3;
        }

        public static String n(IDBUtils iDBUtils, Context context, long j, int i) {
            pn1.f(context, f.X);
            String string = iDBUtils.q(j, i, false).toString();
            pn1.e(string, "uri.toString()");
            return string;
        }

        public static Long o(IDBUtils iDBUtils, Context context, String str) throws IOException {
            pn1.f(context, f.X);
            pn1.f(str, "pathId");
            String[] strArr = {"date_modified"};
            Cursor cursorQuery = pn1.a(str, "isAll") ? context.getContentResolver().query(iDBUtils.o(), strArr, null, null, "date_modified desc") : context.getContentResolver().query(iDBUtils.o(), strArr, "bucket_id = ?", new String[]{str}, "date_modified desc");
            if (cursorQuery == null) {
                return null;
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToNext()) {
                    Long lValueOf = Long.valueOf(iDBUtils.t(cursor2, "date_modified"));
                    wx.a(cursor, null);
                    return lValueOf;
                }
                k34 k34Var = k34.f23233a;
                wx.a(cursor, null);
                return null;
            } finally {
            }
        }

        public static String p(IDBUtils iDBUtils, int i, int i2, xw0 xw0Var) {
            pn1.f(xw0Var, "filterOption");
            return xw0Var.d() + " LIMIT " + i2 + " OFFSET " + i;
        }

        public static String q(IDBUtils iDBUtils, Cursor cursor, String str) {
            pn1.f(cursor, "$receiver");
            pn1.f(str, "columnName");
            String string = cursor.getString(cursor.getColumnIndex(str));
            return string == null ? "" : string;
        }

        public static String r(IDBUtils iDBUtils, Cursor cursor, String str) {
            pn1.f(cursor, "$receiver");
            pn1.f(str, "columnName");
            return cursor.getString(cursor.getColumnIndex(str));
        }

        public static int s(IDBUtils iDBUtils, int i) {
            if (i == 1) {
                return 1;
            }
            if (i != 2) {
                return i != 3 ? 0 : 2;
            }
            return 3;
        }

        public static Uri t(IDBUtils iDBUtils, long j, int i, boolean z) {
            Uri uriWithAppendedId;
            if (i == 1) {
                uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j);
            } else if (i == 2) {
                uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j);
            } else {
                if (i != 3) {
                    Uri uri = Uri.EMPTY;
                    pn1.e(uri, "EMPTY");
                    return uri;
                }
                uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, j);
            }
            pn1.e(uriWithAppendedId, "when (type) {\n          …eturn Uri.EMPTY\n        }");
            if (!z) {
                return uriWithAppendedId;
            }
            Uri requireOriginal = MediaStore.setRequireOriginal(uriWithAppendedId);
            pn1.e(requireOriginal, "setRequireOriginal(uri)");
            return requireOriginal;
        }

        public static /* synthetic */ Uri u(IDBUtils iDBUtils, long j, int i, boolean z, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUri");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            return iDBUtils.q(j, i, z);
        }

        public static void v(IDBUtils iDBUtils, Context context, qf qfVar) {
            pn1.f(context, f.X);
            pn1.f(qfVar, "entity");
            Long lB = iDBUtils.b(context, qfVar.b());
            if (lB != null) {
                qfVar.f(Long.valueOf(lB.longValue()));
            }
        }

        private static of w(IDBUtils iDBUtils, Context context, InputStream inputStream, Uri uri, ContentValues contentValues, boolean z) throws IOException {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriInsert = contentResolver.insert(uri, contentValues);
            if (uriInsert == null) {
                throw new RuntimeException("Cannot insert the new asset.");
            }
            long id = ContentUris.parseId(uriInsert);
            if (!z) {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream == null) {
                    throw new RuntimeException("Cannot open the output stream for " + uriInsert + '.');
                }
                try {
                    try {
                        jr.b(inputStream, outputStreamOpenOutputStream, 0, 2, null);
                        wx.a(inputStream, null);
                        wx.a(outputStreamOpenOutputStream, null);
                    } finally {
                    }
                } finally {
                }
            }
            contentResolver.notifyChange(uriInsert, null);
            return f(iDBUtils, context, String.valueOf(id), false, 4, null);
        }

        public static /* synthetic */ of x(IDBUtils iDBUtils, Context context, InputStream inputStream, Uri uri, ContentValues contentValues, boolean z, int i, Object obj) {
            if (obj == null) {
                return w(iDBUtils, context, inputStream, uri, contentValues, (i & 16) != 0 ? false : z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: insertUri");
        }

        public static void y(IDBUtils iDBUtils, Context context, String str) throws IOException {
            pn1.f(context, f.X);
            pn1.f(str, "id");
            if (qz1.f25761a.e()) {
                String strW = StringsKt__StringsKt.W("", 40, '-');
                qz1.d("log error row " + str + " start " + strW);
                ContentResolver contentResolver = context.getContentResolver();
                Uri uriO = iDBUtils.o();
                Cursor cursorQuery = contentResolver.query(uriO, null, "_id = ?", new String[]{str}, null);
                if (cursorQuery != null) {
                    Cursor cursor = cursorQuery;
                    try {
                        Cursor cursor2 = cursor;
                        String[] columnNames = cursor2.getColumnNames();
                        if (cursor2.moveToNext()) {
                            pn1.e(columnNames, "names");
                            int length = columnNames.length;
                            for (int i = 0; i < length; i++) {
                                qz1.d(columnNames[i] + " : " + cursor2.getString(i));
                            }
                        }
                        k34 k34Var = k34.f23233a;
                        wx.a(cursor, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            wx.a(cursor, th);
                            throw th2;
                        }
                    }
                }
                qz1.d("log error row " + str + " end " + strW);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v0, types: [T, java.io.FileInputStream] */
        public static of z(IDBUtils iDBUtils, Context context, String str, String str2, String str3, String str4) throws IOException {
            Pair pair;
            Pair pair2;
            int i;
            double[] dArr;
            Ref$ObjectRef ref$ObjectRef;
            boolean z;
            pn1.f(context, f.X);
            pn1.f(str, "fromPath");
            pn1.f(str2, "title");
            pn1.f(str3, IBaseDBOperator.ORDER_BY_DESC);
            tz.a(str);
            File file = new File(str);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            ref$ObjectRef2.element = new FileInputStream(file);
            long j = 1000;
            long jCurrentTimeMillis = System.currentTimeMillis() / j;
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) ref$ObjectRef2.element);
                pair = new Pair(Integer.valueOf(bitmapDecodeStream.getWidth()), Integer.valueOf(bitmapDecodeStream.getHeight()));
            } catch (Exception unused) {
                pair = new Pair(0, 0);
            }
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str2);
            if (strGuessContentTypeFromName == null && (strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str)) == null) {
                strGuessContentTypeFromName = URLConnection.guessContentTypeFromStream((InputStream) ref$ObjectRef2.element);
            }
            if (strGuessContentTypeFromName == null) {
                strGuessContentTypeFromName = "image/*";
            }
            try {
                ExifInterface exifInterface = new ExifInterface((InputStream) ref$ObjectRef2.element);
                a aVar = IDBUtils.f9182a;
                pair2 = new Pair(Integer.valueOf(aVar.f() ? exifInterface.getRotationDegrees() : 0), aVar.f() ? null : exifInterface.getLatLong());
            } catch (Exception unused2) {
                pair2 = new Pair(0, null);
            }
            int iIntValue3 = ((Number) pair2.component1()).intValue();
            double[] dArr2 = (double[]) pair2.component2();
            C(ref$ObjectRef2, file);
            a aVar2 = IDBUtils.f9182a;
            if (aVar2.f()) {
                i = iIntValue3;
                dArr = dArr2;
                ref$ObjectRef = ref$ObjectRef2;
                z = false;
            } else {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                String absolutePath = file.getAbsolutePath();
                ref$ObjectRef = ref$ObjectRef2;
                pn1.e(absolutePath, "file.absolutePath");
                String path = externalStorageDirectory.getPath();
                dArr = dArr2;
                pn1.e(path, "dir.path");
                i = iIntValue3;
                z = p.z(absolutePath, path, false, 2, null);
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("media_type", (Integer) 1);
            contentValues.put("description", str3);
            contentValues.put("_display_name", str2);
            contentValues.put("mime_type", strGuessContentTypeFromName);
            contentValues.put("title", str2);
            contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
            contentValues.put(MediaFormat.KEY_WIDTH, Integer.valueOf(iIntValue));
            contentValues.put(MediaFormat.KEY_HEIGHT, Integer.valueOf(iIntValue2));
            if (aVar2.f()) {
                contentValues.put("datetaken", Long.valueOf(jCurrentTimeMillis * j));
                contentValues.put("orientation", Integer.valueOf(i));
                if (str4 != null) {
                    contentValues.put("relative_path", str4);
                }
            }
            if (dArr != null) {
                contentValues.put("latitude", Double.valueOf(k.s(dArr)));
                contentValues.put("longitude", Double.valueOf(k.y(dArr)));
            }
            if (z) {
                contentValues.put("_data", str);
            }
            InputStream inputStream = (InputStream) ref$ObjectRef.element;
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            pn1.e(uri, "EXTERNAL_CONTENT_URI");
            return w(iDBUtils, context, inputStream, uri, contentValues, z);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f9183a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @ChecksSdkIntAtLeast(api = 29)
        private static final boolean f9184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final List<String> f9185c;
        private static final List<String> d;
        private static final String[] e;
        private static final String[] f;

        static {
            int i = Build.VERSION.SDK_INT;
            f9184b = i >= 29;
            List<String> listN = o.n("_display_name", "_data", bx.d, "title", "bucket_id", "bucket_display_name", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "orientation", "date_added", "date_modified", "mime_type", "datetaken");
            if (i >= 29) {
                listN.add("datetaken");
            }
            f9185c = listN;
            List<String> listN2 = o.n("_display_name", "_data", bx.d, "title", "bucket_id", "bucket_display_name", "date_added", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "orientation", "date_modified", "mime_type", "duration");
            if (i >= 29) {
                listN2.add("datetaken");
            }
            d = listN2;
            e = new String[]{"media_type", "_display_name"};
            f = new String[]{"bucket_id", "bucket_display_name"};
        }

        private a() {
        }

        public final Uri a() {
            Uri contentUri = MediaStore.Files.getContentUri("external");
            pn1.e(contentUri, "getContentUri(VOLUME_EXTERNAL)");
            return contentUri;
        }

        public final String[] b() {
            return f;
        }

        public final List<String> c() {
            return f9185c;
        }

        public final List<String> d() {
            return d;
        }

        public final String[] e() {
            return e;
        }

        public final boolean f() {
            return f9184b;
        }
    }

    of A(Context context, String str, String str2, String str3, String str4);

    ExifInterface B(Context context, String str);

    of C(Context context, String str, String str2);

    List<qf> D(Context context, int i, xw0 xw0Var);

    List<of> E(Context context, String str, int i, int i2, int i3, xw0 xw0Var);

    String F(Context context, long j, int i);

    boolean a(Context context, String str);

    Long b(Context context, String str);

    of c(Context context, String str, boolean z);

    boolean d(Context context);

    of e(Context context, byte[] bArr, String str, String str2, String str3);

    qf f(Context context, String str, int i, xw0 xw0Var);

    List<of> g(Context context, String str, int i, int i2, int i3, xw0 xw0Var);

    of h(Cursor cursor, Context context, boolean z);

    List<of> i(Context context, xw0 xw0Var, int i, int i2, int i3);

    void j(Context context, qf qfVar);

    int k(Cursor cursor, String str);

    String[] keys();

    of l(Context context, String str, String str2, String str3, String str4);

    List<String> m(Context context, List<String> list);

    of n(Context context, String str, String str2);

    Uri o();

    int p(Context context, xw0 xw0Var, int i);

    Uri q(long j, int i, boolean z);

    List<String> r(Context context);

    void s(Context context);

    long t(Cursor cursor, String str);

    List<qf> u(Context context, int i, xw0 xw0Var);

    void v(Context context, String str);

    String w(Cursor cursor, String str);

    byte[] x(Context context, of ofVar, boolean z);

    int y(int i);

    String z(Context context, String str, boolean z);
}
