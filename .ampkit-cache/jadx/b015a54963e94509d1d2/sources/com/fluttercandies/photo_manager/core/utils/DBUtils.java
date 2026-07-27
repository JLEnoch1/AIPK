package com.fluttercandies.photo_manager.core.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.fluttercandies.photo_manager.core.utils.IDBUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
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
import defpackage.sw0;
import defpackage.wx;
import defpackage.xw0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.j;
import kotlin.collections.k;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes3.dex */
public final class DBUtils implements IDBUtils {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DBUtils f9177b = new DBUtils();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f9178c = {"longitude", "latitude"};
    private static final ReentrantLock d = new ReentrantLock();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f9180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f9181c;

        public a(String str, String str2, String str3) {
            pn1.f(str, FileAttachment.KEY_PATH);
            pn1.f(str2, "galleryId");
            pn1.f(str3, "galleryName");
            this.f9179a = str;
            this.f9180b = str2;
            this.f9181c = str3;
        }

        public final String a() {
            return this.f9181c;
        }

        public final String b() {
            return this.f9179a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return pn1.a(this.f9179a, aVar.f9179a) && pn1.a(this.f9180b, aVar.f9180b) && pn1.a(this.f9181c, aVar.f9181c);
        }

        public int hashCode() {
            return (((this.f9179a.hashCode() * 31) + this.f9180b.hashCode()) * 31) + this.f9181c.hashCode();
        }

        public String toString() {
            return "GalleryInfo(path=" + this.f9179a + ", galleryId=" + this.f9180b + ", galleryName=" + this.f9181c + ')';
        }
    }

    private DBUtils() {
    }

    private final a H(Context context, String str) throws IOException {
        Cursor cursorQuery = context.getContentResolver().query(o(), new String[]{"bucket_id", "bucket_display_name", "_data"}, "bucket_id = ?", new String[]{str}, null);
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
            DBUtils dBUtils = f9177b;
            String strL = dBUtils.L(cursor2, "_data");
            if (strL == null) {
                wx.a(cursor, null);
                return null;
            }
            String strL2 = dBUtils.L(cursor2, "bucket_display_name");
            if (strL2 == null) {
                wx.a(cursor, null);
                return null;
            }
            File parentFile = new File(strL).getParentFile();
            String absolutePath = parentFile != null ? parentFile.getAbsolutePath() : null;
            if (absolutePath == null) {
                wx.a(cursor, null);
                return null;
            }
            pn1.e(absolutePath, "File(path).parentFile?.absolutePath ?: return null");
            a aVar = new a(absolutePath, str, strL2);
            wx.a(cursor, null);
            return aVar;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of A(Context context, String str, String str2, String str3, String str4) {
        return IDBUtils.DefaultImpls.D(this, context, str, str2, str3, str4);
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public ExifInterface B(Context context, String str) {
        pn1.f(context, f.X);
        pn1.f(str, "id");
        of ofVarF = IDBUtils.DefaultImpls.f(this, context, str, false, 4, null);
        if (ofVarF != null && new File(ofVarF.k()).exists()) {
            return new ExifInterface(ofVarF.k());
        }
        return null;
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public of C(Context context, String str, String str2) throws IOException {
        pn1.f(context, f.X);
        pn1.f(str, "assetId");
        pn1.f(str2, "galleryId");
        Pair<String, String> pairJ = J(context, str);
        if (pairJ == null) {
            M("Cannot get gallery id of " + str);
            throw new KotlinNothingValueException();
        }
        String strComponent1 = pairJ.component1();
        a aVarH = H(context, str2);
        if (aVarH == null) {
            M("Cannot get target gallery info");
            throw new KotlinNothingValueException();
        }
        if (pn1.a(str2, strComponent1)) {
            M("No move required, because the target gallery is the same as the current one.");
            throw new KotlinNothingValueException();
        }
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = contentResolver.query(o(), new String[]{"_data"}, I(), new String[]{str}, null);
        if (cursorQuery == null) {
            M("Cannot find " + str + " path");
            throw new KotlinNothingValueException();
        }
        if (!cursorQuery.moveToNext()) {
            M("Cannot find " + str + " path");
            throw new KotlinNothingValueException();
        }
        String string = cursorQuery.getString(0);
        cursorQuery.close();
        String str3 = aVarH.b() + '/' + new File(string).getName();
        new File(string).renameTo(new File(str3));
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", str3);
        contentValues.put("bucket_id", str2);
        contentValues.put("bucket_display_name", aVarH.a());
        if (contentResolver.update(o(), contentValues, I(), new String[]{str}) > 0) {
            return IDBUtils.DefaultImpls.f(this, context, str, false, 4, null);
        }
        M("Cannot update " + str + " relativePath");
        throw new KotlinNothingValueException();
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<qf> D(Context context, int i, xw0 xw0Var) throws IOException {
        pn1.f(context, f.X);
        pn1.f(xw0Var, "option");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = "bucket_id IS NOT NULL " + xw0.c(xw0Var, i, arrayList2, false, 4, null) + ") GROUP BY (bucket_id";
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        String[] strArr = (String[]) j.n(IDBUtils.f9182a.b(), new String[]{"count(1)"});
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArr, str, (String[]) array, null);
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            while (cursor2.moveToNext()) {
                String string = cursor2.getString(0);
                String string2 = cursor2.getString(1);
                if (string2 == null) {
                    string2 = "";
                } else {
                    pn1.e(string2, "it.getString(1) ?: \"\"");
                }
                String str2 = string2;
                int i2 = cursor2.getInt(2);
                pn1.e(string, "id");
                qf qfVar = new qf(string, str2, i2, 0, false, null, 48, null);
                if (xw0Var.a()) {
                    f9177b.j(context, qfVar);
                }
                arrayList.add(qfVar);
            }
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            return arrayList;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<of> E(Context context, String str, int i, int i2, int i3, xw0 xw0Var) throws IOException {
        String str2;
        pn1.f(context, f.X);
        pn1.f(str, "galleryId");
        pn1.f(xw0Var, "option");
        boolean z = str.length() == 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!z) {
            arrayList2.add(str);
        }
        String strC = xw0.c(xw0Var, i3, arrayList2, false, 4, null);
        String[] strArrKeys = keys();
        if (z) {
            str2 = "bucket_id IS NOT NULL " + strC;
        } else {
            str2 = "bucket_id = ? " + strC;
        }
        String str3 = str2;
        String strK = K(i, i2 - i, xw0Var);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArrKeys, str3, (String[]) array, strK);
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            while (cursor2.moveToNext()) {
                of ofVarH = IDBUtils.DefaultImpls.H(f9177b, cursor2, context, false, 2, null);
                if (ofVarH != null) {
                    arrayList.add(ofVarH);
                }
            }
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

    public Pair<String, String> J(Context context, String str) throws IOException {
        pn1.f(context, f.X);
        pn1.f(str, "assetId");
        Cursor cursorQuery = context.getContentResolver().query(o(), new String[]{"bucket_id", "_data"}, "_id = ?", new String[]{str}, null);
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
            Pair<String, String> pair = new Pair<>(cursor2.getString(0), new File(cursor2.getString(1)).getParent());
            wx.a(cursor, null);
            return pair;
        } finally {
        }
    }

    public String K(int i, int i2, xw0 xw0Var) {
        return IDBUtils.DefaultImpls.p(this, i, i2, xw0Var);
    }

    public String L(Cursor cursor, String str) {
        return IDBUtils.DefaultImpls.r(this, cursor, str);
    }

    public Void M(String str) {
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
        IDBUtils.a aVar = IDBUtils.f9182a;
        Object[] array = CollectionsKt___CollectionsKt.I(CollectionsKt___CollectionsKt.b0(CollectionsKt___CollectionsKt.b0(CollectionsKt___CollectionsKt.a0(aVar.c(), aVar.d()), f9178c), aVar.e())).toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = context.getContentResolver().query(o(), (String[]) array, "_id = ?", new String[]{str}, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            of ofVarH = cursor2.moveToNext() ? f9177b.h(cursor2, context, z) : null;
            wx.a(cursor, null);
            return ofVarH;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public boolean d(Context context) {
        pn1.f(context, f.X);
        ReentrantLock reentrantLock = d;
        if (reentrantLock.isLocked()) {
            return false;
        }
        reentrantLock.lock();
        try {
            ArrayList arrayList = new ArrayList();
            ContentResolver contentResolver = context.getContentResolver();
            Cursor cursorQuery = contentResolver.query(f9177b.o(), new String[]{bx.d, "_data"}, null, null, null);
            if (cursorQuery == null) {
                return false;
            }
            pn1.e(cursorQuery, "cr.query(\n              …        ) ?: return false");
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    DBUtils dBUtils = f9177b;
                    String strW = dBUtils.w(cursor2, bx.d);
                    String strW2 = dBUtils.w(cursor2, "_data");
                    if (!new File(strW2).exists()) {
                        arrayList.add(strW);
                        Log.i("PhotoManagerPlugin", "The " + strW2 + " was not exists. ");
                    }
                }
                Log.i("PhotoManagerPlugin", "will be delete ids = " + arrayList);
                wx.a(cursor, null);
                String strU = CollectionsKt___CollectionsKt.U(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new e31<String, CharSequence>() { // from class: com.fluttercandies.photo_manager.core.utils.DBUtils$removeAllExistsAssets$1$idWhere$1
                    @Override // defpackage.e31
                    public final CharSequence invoke(String str) {
                        pn1.f(str, "it");
                        return "?";
                    }
                }, 30, null);
                Object[] array = arrayList.toArray(new String[0]);
                pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                Log.i("PhotoManagerPlugin", "Delete rows: " + contentResolver.delete(f9177b.o(), "_id in ( " + strU + " )", (String[]) array));
                reentrantLock.unlock();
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
        qf qfVar;
        String str3;
        pn1.f(context, f.X);
        pn1.f(str, "pathId");
        pn1.f(xw0Var, "option");
        ArrayList arrayList = new ArrayList();
        if (pn1.a(str, "")) {
            str2 = "";
        } else {
            arrayList.add(str);
            str2 = "AND bucket_id = ?";
        }
        String str4 = "bucket_id IS NOT NULL " + xw0.c(xw0Var, i, arrayList, false, 4, null) + ' ' + str2 + ") GROUP BY (bucket_id";
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        String[] strArr = (String[]) j.n(IDBUtils.f9182a.b(), new String[]{"count(1)"});
        Object[] array = arrayList.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArr, str4, (String[]) array, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            if (cursor2.moveToNext()) {
                String string = cursor2.getString(0);
                String string2 = cursor2.getString(1);
                if (string2 == null) {
                    str3 = "";
                } else {
                    pn1.e(string2, "it.getString(1) ?: \"\"");
                    str3 = string2;
                }
                int i2 = cursor2.getInt(2);
                pn1.e(string, "id");
                qfVar = new qf(string, str3, i2, 0, false, null, 48, null);
            } else {
                qfVar = null;
            }
            wx.a(cursor, null);
            return qfVar;
        } finally {
        }
    }

    @Override // com.fluttercandies.photo_manager.core.utils.IDBUtils
    public List<of> g(Context context, String str, int i, int i2, int i3, xw0 xw0Var) throws IOException {
        String str2;
        pn1.f(context, f.X);
        pn1.f(str, "pathId");
        pn1.f(xw0Var, "option");
        boolean z = str.length() == 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!z) {
            arrayList2.add(str);
        }
        String strC = xw0.c(xw0Var, i3, arrayList2, false, 4, null);
        String[] strArrKeys = keys();
        if (z) {
            str2 = "bucket_id IS NOT NULL " + strC;
        } else {
            str2 = "bucket_id = ? " + strC;
        }
        String str3 = str2;
        String strK = K(i * i2, i2, xw0Var);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArrKeys, str3, (String[]) array, strK);
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            while (cursor2.moveToNext()) {
                of ofVarH = IDBUtils.DefaultImpls.H(f9177b, cursor2, context, false, 2, null);
                if (ofVarH != null) {
                    arrayList.add(ofVarH);
                }
            }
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
        Object[] array = CollectionsKt___CollectionsKt.I(CollectionsKt___CollectionsKt.b0(CollectionsKt___CollectionsKt.b0(CollectionsKt___CollectionsKt.a0(aVar.c(), aVar.d()), aVar.e()), f9178c)).toArray(new String[0]);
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
        Pair<String, String> pairJ = J(context, str);
        if (pairJ == null) {
            throw new RuntimeException("Cannot get gallery id of " + str);
        }
        if (pn1.a(str2, pairJ.component1())) {
            throw new RuntimeException("No copy required, because the target gallery is the same as the current one.");
        }
        ContentResolver contentResolver = context.getContentResolver();
        of ofVarF = IDBUtils.DefaultImpls.f(this, context, str, false, 4, null);
        if (ofVarF == null) {
            throw new RuntimeException("No copy required, because the target gallery is the same as the current one.");
        }
        ArrayList<String> arrayListF = o.f("_display_name", "title", "date_added", "date_modified", "duration", "longitude", "latitude", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT);
        int iG = G(ofVarF.getType());
        if (iG != 2) {
            arrayListF.add("description");
        }
        Uri uriO = o();
        Object[] array = arrayListF.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, (String[]) j.n(array, new String[]{"_data"}), I(), new String[]{str}, null);
        if (cursorQuery == null) {
            throw new RuntimeException("Cannot find asset .");
        }
        if (!cursorQuery.moveToNext()) {
            throw new RuntimeException("Cannot find asset .");
        }
        Uri uriB = o62.f24744a.b(iG);
        a aVarH = H(context, str2);
        if (aVarH == null) {
            M("Cannot find gallery info");
            throw new KotlinNothingValueException();
        }
        String str3 = aVarH.b() + '/' + ofVarF.b();
        ContentValues contentValues = new ContentValues();
        for (String str4 : arrayListF) {
            DBUtils dBUtils = f9177b;
            pn1.e(str4, "key");
            contentValues.put(str4, dBUtils.w(cursorQuery, str4));
        }
        contentValues.put("media_type", Integer.valueOf(iG));
        contentValues.put("_data", str3);
        Uri uriInsert = contentResolver.insert(uriB, contentValues);
        if (uriInsert == null) {
            throw new RuntimeException("Cannot insert new asset.");
        }
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
        if (outputStreamOpenOutputStream == null) {
            throw new RuntimeException("Cannot open output stream for " + uriInsert + '.');
        }
        FileInputStream fileInputStream = new FileInputStream(new File(ofVarF.k()));
        try {
            try {
                jr.b(fileInputStream, outputStreamOpenOutputStream, 0, 2, null);
                wx.a(outputStreamOpenOutputStream, null);
                wx.a(fileInputStream, null);
                cursorQuery.close();
                String lastPathSegment = uriInsert.getLastPathSegment();
                if (lastPathSegment != null) {
                    return IDBUtils.DefaultImpls.f(this, context, lastPathSegment, false, 4, null);
                }
                throw new RuntimeException("Cannot open output stream for " + uriInsert + '.');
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
        IDBUtils.DefaultImpls.b(this, context);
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
        String[] strArr = (String[]) j.n(IDBUtils.f9182a.b(), new String[]{"count(1)"});
        ArrayList arrayList2 = new ArrayList();
        String str = "bucket_id IS NOT NULL " + xw0.c(xw0Var, i, arrayList2, false, 4, null);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriO = o();
        Object[] array = arrayList2.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Cursor cursorQuery = contentResolver.query(uriO, strArr, str, (String[]) array, null);
        if (cursorQuery == null) {
            return arrayList;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            if (cursor2.moveToNext()) {
                arrayList.add(new qf("isAll", "Recent", cursor2.getInt(k.x(strArr, "count(1)")), i, true, null, 32, null));
            }
            k34 k34Var = k34.f23233a;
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
    public byte[] x(Context context, of ofVar, boolean z) {
        pn1.f(context, f.X);
        pn1.f(ofVar, "asset");
        return sw0.a(new File(ofVar.k()));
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
        return ofVarF.k();
    }
}
