package com.fluttercandies.photo_manager.core.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.fluttercandies.photo_manager.core.utils.IDBUtils;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ad3;
import defpackage.e31;
import defpackage.jr;
import defpackage.k34;
import defpackage.o62;
import defpackage.of;
import defpackage.pn1;
import defpackage.qf;
import defpackage.qz1;
import defpackage.wx;
import defpackage.xw0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.j;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(29)
public final class AndroidQDBUtils implements IDBUtils {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AndroidQDBUtils f9175b = new AndroidQDBUtils();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ad3 f9176c = new ad3();
    private static final boolean d;
    private static final boolean e;
    private static final ReentrantLock f;

    static {
        int i = Build.VERSION.SDK_INT;
        d = i == 29 && !Environment.isExternalStorageLegacy();
        e = i == 29 && Environment.isExternalStorageLegacy();
        f = new ReentrantLock();
    }

    private AndroidQDBUtils() {
    }

    private final void H(Cursor cursor, int i, int i2, e31<? super Cursor, k34> e31Var) {
        if (!e) {
            cursor.moveToPosition(i - 1);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (cursor.moveToNext()) {
                e31Var.invoke(cursor);
            }
        }
    }

    private final String J(Context context, String str) throws IOException {
        Cursor cursorQuery = context.getContentResolver().query(o(), new String[]{"bucket_id", "relative_path"}, "bucket_id = ?", new String[]{str}, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            if (!cursorQuery.moveToNext()) {
                wx.a(cursor, null);
                return null;
            }
            String string = cursorQuery.getString(1);
            wx.a(cursor, null);
            return string;
        } finally {
        }
    }

    private final Uri O(of ofVar, boolean z) {
        return q(ofVar.e(), ofVar.getType(), z);
    }

    static /* synthetic */ Uri P(AndroidQDBUtils androidQDBUtils, of ofVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return androidQDBUtils.O(ofVar, z);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of A(Context context, String str, String str2, String str3, String str4) {
        return IDBUtils.DefaultImpls.D(this, context, str, str2, str3, str4);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public ExifInterface B(Context context, String str) {
        pn1.f(context, f.X);
        pn1.f(str, "id");
        try {
            of ofVarF = IDBUtils.DefaultImpls.f(this, context, str, false, 4, null);
            if (ofVarF == null) {
                return null;
            }
            Uri requireOriginal = MediaStore.setRequireOriginal(P(this, ofVarF, false, 2, null));
            pn1.e(requireOriginal, "setRequireOriginal(uri)");
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(requireOriginal);
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            return new ExifInterface(inputStreamOpenInputStream);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of C(Context context, String str, String str2) throws IOException {
        pn1.f(context, f.X);
        pn1.f(str, "assetId");
        pn1.f(str2, "galleryId");
        Pair<String, String> pairK = K(context, str);
        if (pairK == null) {
            Q("Cannot get gallery id of " + str);
            throw new KotlinNothingValueException();
        }
        if (pn1.a(str2, pairK.component1())) {
            Q("No move required, because the target gallery is the same as the current one.");
            throw new KotlinNothingValueException();
        }
        ContentResolver contentResolver = context.getContentResolver();
        String strJ = J(context, str2);
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", strJ);
        if (contentResolver.update(o(), contentValues, I(), new String[]{str}) > 0) {
            return IDBUtils.DefaultImpls.f(this, context, str, false, 4, null);
        }
        Q("Cannot update " + str + " relativePath");
        throw new KotlinNothingValueException();
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<qf> D(Context context, int i, xw0 xw0Var) throws IOException {
        pn1.f(context, f.X);
        pn1.f(xw0Var, "option");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = "bucket_id IS NOT NULL " + xw0.c(xw0Var, i, arrayList2, false, 4, null);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        String[] strArrB = IDBUtils.f9182a.b();
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArrB, str, (String[]) array, xw0Var.d());
        if (cursorQuery == null) {
            return arrayList;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            qz1.f(cursor2, "bucket_id");
            while (cursor2.moveToNext()) {
                AndroidQDBUtils androidQDBUtils = f9175b;
                String strW = androidQDBUtils.w(cursor2, "bucket_id");
                if (map.containsKey(strW)) {
                    Object obj = map2.get(strW);
                    pn1.c(obj);
                    map2.put(strW, Integer.valueOf(((Number) obj).intValue() + 1));
                } else {
                    map.put(strW, androidQDBUtils.w(cursor2, "bucket_display_name"));
                    map2.put(strW, 1);
                }
            }
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                Object obj2 = map2.get(str2);
                pn1.c(obj2);
                qf qfVar = new qf(str2, str3, ((Number) obj2).intValue(), i, false, null, 32, null);
                if (xw0Var.a()) {
                    f9175b.j(context, qfVar);
                }
                arrayList.add(qfVar);
            }
            return arrayList;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<of> E(final Context context, String str, int i, int i2, int i3, xw0 xw0Var) throws IOException {
        String str2;
        pn1.f(context, f.X);
        pn1.f(str, "galleryId");
        pn1.f(xw0Var, "option");
        boolean z = str.length() == 0;
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!z) {
            arrayList2.add(str);
        }
        String strC = xw0.c(xw0Var, i3, arrayList2, false, 4, null);
        if (z) {
            str2 = "bucket_id IS NOT NULL " + strC;
        } else {
            str2 = "bucket_id = ? " + strC;
        }
        String str3 = str2;
        int i4 = i2 - i;
        String strL = L(i, i4, xw0Var);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        String[] strArrKeys = keys();
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArrKeys, str3, (String[]) array, strL);
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            f9175b.H(cursor, i, i4, new e31<Cursor, k34>() { // from class: com.fluttercandies.photo_manager.core.utils.AndroidQDBUtils$getAssetListRange$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Cursor cursor2) {
                    invoke2(cursor2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Cursor cursor2) {
                    pn1.f(cursor2, "cursor");
                    of ofVarH = IDBUtils.DefaultImpls.H(AndroidQDBUtils.f9175b, cursor2, context, false, 2, null);
                    if (ofVarH != null) {
                        arrayList.add(ofVarH);
                    }
                }
            });
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            return arrayList;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public String F(Context context, long j, int i) {
        return IDBUtils.DefaultImpls.n(this, context, j, i);
    }

    public int G(int i) {
        return IDBUtils.DefaultImpls.c(this, i);
    }

    public String I() {
        return IDBUtils.DefaultImpls.j(this);
    }

    public Pair<String, String> K(Context context, String str) throws IOException {
        pn1.f(context, f.X);
        pn1.f(str, "assetId");
        Cursor cursorQuery = context.getContentResolver().query(o(), new String[]{"bucket_id", "relative_path"}, "_id = ?", new String[]{str}, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            if (!cursorQuery.moveToNext()) {
                wx.a(cursor, null);
                return null;
            }
            Pair<String, String> pair = new Pair<>(cursorQuery.getString(0), new File(cursorQuery.getString(1)).getParent());
            wx.a(cursor, null);
            return pair;
        } finally {
        }
    }

    public String L(int i, int i2, xw0 xw0Var) {
        pn1.f(xw0Var, "filterOption");
        return e ? IDBUtils.DefaultImpls.p(this, i, i2, xw0Var) : xw0Var.d();
    }

    public String M(Cursor cursor, String str) {
        return IDBUtils.DefaultImpls.r(this, cursor, str);
    }

    public int N(int i) {
        return IDBUtils.DefaultImpls.s(this, i);
    }

    public Void Q(String str) {
        return IDBUtils.DefaultImpls.F(this, str);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public boolean a(Context context, String str) {
        return IDBUtils.DefaultImpls.a(this, context, str);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public Long b(Context context, String str) {
        return IDBUtils.DefaultImpls.o(this, context, str);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of c(Context context, String str, boolean z) throws IOException {
        pn1.f(context, f.X);
        pn1.f(str, "id");
        Cursor cursorQuery = context.getContentResolver().query(o(), keys(), "_id = ?", new String[]{str}, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            of ofVarH = cursor2.moveToNext() ? f9175b.h(cursor2, context, z) : null;
            wx.a(cursor, null);
            return ofVarH;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public boolean d(Context context) {
        boolean z;
        pn1.f(context, f.X);
        ReentrantLock reentrantLock = f;
        if (reentrantLock.isLocked()) {
            Log.i("PhotoManagerPlugin", "The removeAllExistsAssets is running.");
            return false;
        }
        reentrantLock.lock();
        try {
            Log.i("PhotoManagerPlugin", "The removeAllExistsAssets is starting.");
            ArrayList arrayList = new ArrayList();
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriO = f9175b.o();
            String[] strArr = {bx.d, "media_type", "_data"};
            Integer[] numArr = {2, 3, 1};
            ArrayList arrayList2 = new ArrayList(3);
            int i = 0;
            for (int i2 = 3; i < i2; i2 = 3) {
                arrayList2.add(String.valueOf(numArr[i].intValue()));
                i++;
            }
            Object[] array = arrayList2.toArray(new String[0]);
            pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            Cursor cursorQuery = contentResolver.query(uriO, strArr, "media_type in ( ?,?,? )", (String[]) array, null);
            if (cursorQuery == null) {
                return false;
            }
            pn1.e(cursorQuery, "cr.query(\n              …        ) ?: return false");
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                int i3 = 0;
                while (cursor2.moveToNext()) {
                    AndroidQDBUtils androidQDBUtils = f9175b;
                    String strW = androidQDBUtils.w(cursor2, bx.d);
                    int iK = androidQDBUtils.k(cursor2, "media_type");
                    String strM = androidQDBUtils.M(cursor2, "_data");
                    try {
                        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(IDBUtils.DefaultImpls.u(androidQDBUtils, Long.parseLong(strW), androidQDBUtils.N(iK), false, 4, null));
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        z = true;
                    } catch (Exception unused) {
                        z = false;
                    }
                    if (!z) {
                        arrayList.add(strW);
                        Log.i("PhotoManagerPlugin", "The " + strW + ", " + strM + " media was not exists. ");
                    }
                    i3++;
                    if (i3 % 300 == 0) {
                        Log.i("PhotoManagerPlugin", "Current checked count == " + i3);
                    }
                }
                Log.i("PhotoManagerPlugin", "The removeAllExistsAssets was stopped, will be delete ids = " + arrayList);
                wx.a(cursor, null);
                String strU = CollectionsKt___CollectionsKt.U(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new e31<String, CharSequence>() { // from class: com.fluttercandies.photo_manager.core.utils.AndroidQDBUtils$removeAllExistsAssets$1$idWhere$1
                    @Override // defpackage.e31
                    public final CharSequence invoke(String str) {
                        pn1.f(str, "it");
                        return "?";
                    }
                }, 30, null);
                Object[] array2 = arrayList.toArray(new String[0]);
                pn1.d(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                Log.i("PhotoManagerPlugin", "Delete rows: " + contentResolver.delete(f9175b.o(), "_id in ( " + strU + " )", (String[]) array2));
                return true;
            } finally {
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of e(Context context, byte[] bArr, String str, String str2, String str3) {
        return IDBUtils.DefaultImpls.A(this, context, bArr, str, str2, str3);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public qf f(Context context, String str, int i, xw0 xw0Var) throws IOException {
        String str2;
        pn1.f(context, f.X);
        pn1.f(str, "pathId");
        pn1.f(xw0Var, "option");
        boolean zA = pn1.a(str, "");
        ArrayList arrayList = new ArrayList();
        String strC = xw0.c(xw0Var, i, arrayList, false, 4, null);
        if (zA) {
            str2 = "";
        } else {
            arrayList.add(str);
            str2 = "AND bucket_id = ?";
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        String[] strArrB = IDBUtils.f9182a.b();
        Object[] array = arrayList.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArrB, "bucket_id IS NOT NULL " + strC + ' ' + str2, (String[]) array, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            if (!cursor2.moveToNext()) {
                wx.a(cursor, null);
                return null;
            }
            String string = cursor2.getString(1);
            if (string == null) {
                string = "";
            } else {
                pn1.e(string, "it.getString(1) ?: \"\"");
            }
            int count = cursor2.getCount();
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            return new qf(str, string, count, i, zA, null, 32, null);
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<of> g(final Context context, String str, int i, int i2, int i3, xw0 xw0Var) throws IOException {
        String str2;
        pn1.f(context, f.X);
        pn1.f(str, "pathId");
        pn1.f(xw0Var, "option");
        boolean z = str.length() == 0;
        final ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!z) {
            arrayList2.add(str);
        }
        String strC = xw0.c(xw0Var, i3, arrayList2, false, 4, null);
        if (z) {
            str2 = "bucket_id IS NOT NULL " + strC;
        } else {
            str2 = "bucket_id = ? " + strC;
        }
        String str3 = str2;
        int i4 = i * i2;
        String strL = L(i4, i2, xw0Var);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        String[] strArrKeys = keys();
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArrKeys, str3, (String[]) array, strL);
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            f9175b.H(cursor, i4, i2, new e31<Cursor, k34>() { // from class: com.fluttercandies.photo_manager.core.utils.AndroidQDBUtils$getAssetListPaged$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // defpackage.e31
                public /* bridge */ /* synthetic */ k34 invoke(Cursor cursor2) {
                    invoke2(cursor2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Cursor cursor2) {
                    pn1.f(cursor2, "cursor");
                    of ofVarH = IDBUtils.DefaultImpls.H(AndroidQDBUtils.f9175b, cursor2, context, false, 2, null);
                    if (ofVarH != null) {
                        arrayList.add(ofVarH);
                    }
                }
            });
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            return arrayList;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of h(Cursor cursor, Context context, boolean z) {
        return IDBUtils.DefaultImpls.G(this, cursor, context, z);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<of> i(Context context, xw0 xw0Var, int i, int i2, int i3) {
        return IDBUtils.DefaultImpls.g(this, context, xw0Var, i, i2, i3);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public void j(Context context, qf qfVar) {
        IDBUtils.DefaultImpls.v(this, context, qfVar);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public int k(Cursor cursor, String str) {
        return IDBUtils.DefaultImpls.k(this, cursor, str);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public String[] keys() {
        IDBUtils.a aVar = IDBUtils.f9182a;
        Object[] array = CollectionsKt___CollectionsKt.I(CollectionsKt___CollectionsKt.b0(CollectionsKt___CollectionsKt.b0(CollectionsKt___CollectionsKt.a0(aVar.c(), aVar.d()), aVar.e()), new String[]{"relative_path"})).toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of l(Context context, String str, String str2, String str3, String str4) {
        return IDBUtils.DefaultImpls.z(this, context, str, str2, str3, str4);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<String> m(Context context, List<String> list) {
        return IDBUtils.DefaultImpls.h(this, context, list);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of n(Context context, String str, String str2) throws IOException {
        pn1.f(context, f.X);
        pn1.f(str, "assetId");
        pn1.f(str2, "galleryId");
        Pair<String, String> pairK = K(context, str);
        if (pairK == null) {
            Q("Cannot get gallery id of " + str);
            throw new KotlinNothingValueException();
        }
        if (pn1.a(str2, pairK.component1())) {
            Q("No copy required, because the target gallery is the same as the current one.");
            throw new KotlinNothingValueException();
        }
        of ofVarF = IDBUtils.DefaultImpls.f(this, context, str, false, 4, null);
        if (ofVarF == null) {
            Q("No copy required, because the target gallery is the same as the current one.");
            throw new KotlinNothingValueException();
        }
        ArrayList<String> arrayListF = o.f("_display_name", "title", "date_added", "date_modified", "datetaken", "duration", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "orientation");
        int iG = G(ofVarF.getType());
        if (iG == 3) {
            arrayListF.add("description");
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        Object[] array = arrayListF.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, (String[]) j.n(array, new String[]{"relative_path"}), I(), new String[]{str}, null);
        if (cursorQuery == null) {
            Q("Cannot find asset.");
            throw new KotlinNothingValueException();
        }
        if (!cursorQuery.moveToNext()) {
            Q("Cannot find asset.");
            throw new KotlinNothingValueException();
        }
        Uri uriB = o62.f24744a.b(iG);
        String strJ = J(context, str2);
        ContentValues contentValues = new ContentValues();
        for (String str3 : arrayListF) {
            AndroidQDBUtils androidQDBUtils = f9175b;
            pn1.e(str3, "key");
            contentValues.put(str3, androidQDBUtils.w(cursorQuery, str3));
        }
        contentValues.put("media_type", Integer.valueOf(iG));
        contentValues.put("relative_path", strJ);
        Uri uriInsert = contentResolver.insert(uriB, contentValues);
        if (uriInsert == null) {
            Q("Cannot insert new asset.");
            throw new KotlinNothingValueException();
        }
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
        if (outputStreamOpenOutputStream == null) {
            Q("Cannot open output stream for " + uriInsert + '.');
            throw new KotlinNothingValueException();
        }
        Uri uriO2 = O(ofVarF, true);
        InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriO2);
        if (inputStreamOpenInputStream == null) {
            Q("Cannot open input stream for " + uriO2);
            throw new KotlinNothingValueException();
        }
        try {
            try {
                jr.b(inputStreamOpenInputStream, outputStreamOpenOutputStream, 0, 2, null);
                wx.a(outputStreamOpenOutputStream, null);
                wx.a(inputStreamOpenInputStream, null);
                cursorQuery.close();
                String lastPathSegment = uriInsert.getLastPathSegment();
                if (lastPathSegment != null) {
                    return IDBUtils.DefaultImpls.f(this, context, lastPathSegment, false, 4, null);
                }
                Q("Cannot open output stream for " + uriInsert + '.');
                throw new KotlinNothingValueException();
            } finally {
            }
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public Uri o() {
        return IDBUtils.DefaultImpls.d(this);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public int p(Context context, xw0 xw0Var, int i) {
        return IDBUtils.DefaultImpls.e(this, context, xw0Var, i);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public Uri q(long j, int i, boolean z) {
        return IDBUtils.DefaultImpls.t(this, j, i, z);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<String> r(Context context) {
        return IDBUtils.DefaultImpls.i(this, context);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public void s(Context context) {
        pn1.f(context, f.X);
        IDBUtils.DefaultImpls.b(this, context);
        f9176c.a(context);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public long t(Cursor cursor, String str) {
        return IDBUtils.DefaultImpls.l(this, cursor, str);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<qf> u(Context context, int i, xw0 xw0Var) throws IOException {
        pn1.f(context, f.X);
        pn1.f(xw0Var, "option");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = "bucket_id IS NOT NULL " + xw0.c(xw0Var, i, arrayList2, false, 4, null);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        String[] strArrB = IDBUtils.f9182a.b();
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArrB, str, (String[]) array, xw0Var.d());
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            arrayList.add(new qf("isAll", "Recent", cursor.getCount(), i, true, null, 32, null));
            wx.a(cursor, null);
            return arrayList;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public void v(Context context, String str) throws IOException {
        IDBUtils.DefaultImpls.y(this, context, str);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public String w(Cursor cursor, String str) {
        return IDBUtils.DefaultImpls.q(this, cursor, str);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public byte[] x(Context context, of ofVar, boolean z) throws IOException {
        pn1.f(context, f.X);
        pn1.f(ofVar, "asset");
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(O(ofVar, z));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (inputStreamOpenInputStream != null) {
                try {
                    byteArrayOutputStream.write(jr.c(inputStreamOpenInputStream));
                    k34 k34Var = k34.f23233a;
                    wx.a(inputStreamOpenInputStream, null);
                } finally {
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (qz1.f25761a.e()) {
                StringBuilder sb = new StringBuilder();
                sb.append("The asset ");
                sb.append(ofVar.e());
                sb.append(" origin byte length : ");
                pn1.e(byteArray, "byteArray");
                sb.append(byteArray.length);
                qz1.d(sb.toString());
            }
            pn1.e(byteArray, "byteArray");
            wx.a(byteArrayOutputStream, null);
            return byteArray;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public int y(int i) {
        return IDBUtils.DefaultImpls.m(this, i);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public String z(Context context, String str, boolean z) {
        pn1.f(context, f.X);
        pn1.f(str, "id");
        of ofVarF = IDBUtils.DefaultImpls.f(this, context, str, false, 4, null);
        if (ofVarF == null) {
            return null;
        }
        if (!d) {
            return ofVarF.k();
        }
        File fileC = f9176c.c(context, ofVarF, z);
        if (fileC != null) {
            return fileC.getAbsolutePath();
        }
        return null;
    }
}
