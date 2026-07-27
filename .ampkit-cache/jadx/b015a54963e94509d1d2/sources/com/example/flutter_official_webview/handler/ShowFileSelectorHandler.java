package com.example.flutter_official_webview.handler;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.handler.ShowFileSelectorHandler;
import com.haoge.easyandroid.easy.EasyPermissions;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ce0;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.wx;
import defpackage.xr2;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.o;
import kotlin.text.Regex;
import kotlin.text.p;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class ShowFileSelectorHandler implements LocalMethodCallHandler {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f8979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel.Result f8980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8981c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public static final class b extends xr2 {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(b bVar, Activity activity, DialogInterface dialogInterface, int i) {
            pn1.f(bVar, "this$0");
            pn1.f(activity, "$activity");
            bVar.c(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(b bVar, Activity activity, DialogInterface dialogInterface, int i) {
            pn1.f(bVar, "this$0");
            pn1.f(activity, "$activity");
            bVar.a(activity);
        }

        @Override // defpackage.xr2
        public void d(String[] strArr, final Activity activity) {
            pn1.f(strArr, "permissions");
            pn1.f(activity, "activity");
            new AlertDialog.Builder(activity).setTitle("权限申请提醒").setMessage("以下部分权限已被默认拒绝，请前往设置页将其打开:\n\n").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: el3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ShowFileSelectorHandler.b.g(this.f20514a, activity, dialogInterface, i);
                }
            }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: fl3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ShowFileSelectorHandler.b.h(this.f20854a, activity, dialogInterface, i);
                }
            }).show();
        }
    }

    private final File f(Context context, String str, String str2) throws IOException {
        return File.createTempFile(str + '_' + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.CHINA).format(new Date()), str2, context.getExternalFilesDir(null));
    }

    private final String h(Context context, Uri uri, String str, String[] strArr) throws Throwable {
        String[] strArr2 = {"_data"};
        Cursor cursor = null;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            pn1.c(uri);
            Cursor cursorQuery = contentResolver.query(uri, strArr2, str, strArr, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        cursorQuery.close();
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[Catch: Exception -> 0x0177, TryCatch #0 {Exception -> 0x0177, blocks: (B:3:0x000c, B:5:0x0016, B:7:0x001c, B:10:0x002a, B:12:0x0040, B:13:0x0048, B:15:0x004e, B:20:0x005f, B:22:0x006f, B:24:0x0086, B:21:0x006b, B:26:0x00a5, B:28:0x00ab, B:30:0x00d0, B:32:0x00d6, B:34:0x00ec, B:35:0x00f4, B:37:0x00fa, B:42:0x010b, B:44:0x011b, B:46:0x0132, B:54:0x014c, B:47:0x0135, B:49:0x013d, B:50:0x0140, B:52:0x0148, B:43:0x0117, B:56:0x0159, B:58:0x015e, B:60:0x016a, B:62:0x016f), top: B:67:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String i(Context context, Uri uri) {
        List listJ;
        List listJ2;
        String[] strArr;
        System.out.println((Object) uri.getAuthority());
        try {
            if (pn1.a("content", uri.getScheme())) {
                if (!DocumentsContract.isDocumentUri(context, uri)) {
                    return uri.toString();
                }
                if (o(uri)) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    pn1.e(documentId, "docId");
                    List<String> listSplit = new Regex(Constants.COLON_SEPARATOR).split(documentId, 0);
                    if (listSplit.isEmpty()) {
                        listJ2 = o.j();
                        Object[] array = listJ2.toArray(new String[0]);
                        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        strArr = (String[]) array;
                        if (p.o("primary", strArr[0], true)) {
                        }
                    } else {
                        ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                        while (listIterator.hasPrevious()) {
                            if (!(listIterator.previous().length() == 0)) {
                                listJ2 = CollectionsKt___CollectionsKt.g0(listSplit, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        listJ2 = o.j();
                        Object[] array2 = listJ2.toArray(new String[0]);
                        pn1.d(array2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        strArr = (String[]) array2;
                        if (p.o("primary", strArr[0], true)) {
                            return Environment.getExternalStorageDirectory().toString() + '/' + strArr[1];
                        }
                    }
                } else {
                    if (n(uri)) {
                        String documentId2 = DocumentsContract.getDocumentId(uri);
                        Uri uri2 = Uri.parse("content://downloads/public_downloads");
                        Long lValueOf = Long.valueOf(documentId2);
                        pn1.e(lValueOf, "valueOf(id)");
                        Uri uriWithAppendedId = ContentUris.withAppendedId(uri2, lValueOf.longValue());
                        pn1.e(uriWithAppendedId, "withAppendedId(\n        …                        )");
                        return h(context, uriWithAppendedId, null, null);
                    }
                    if (p(uri)) {
                        String documentId3 = DocumentsContract.getDocumentId(uri);
                        pn1.e(documentId3, "docId");
                        List<String> listSplit2 = new Regex(Constants.COLON_SEPARATOR).split(documentId3, 0);
                        if (listSplit2.isEmpty()) {
                            listJ = o.j();
                        } else {
                            ListIterator<String> listIterator2 = listSplit2.listIterator(listSplit2.size());
                            while (listIterator2.hasPrevious()) {
                                if (!(listIterator2.previous().length() == 0)) {
                                    listJ = CollectionsKt___CollectionsKt.g0(listSplit2, listIterator2.nextIndex() + 1);
                                    break;
                                }
                            }
                            listJ = o.j();
                        }
                        Object[] array3 = listJ.toArray(new String[0]);
                        pn1.d(array3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        String[] strArr2 = (String[]) array3;
                        String str = strArr2[0];
                        return h(context, pn1.a("image", str) ? MediaStore.Images.Media.EXTERNAL_CONTENT_URI : pn1.a("video", str) ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : pn1.a(MediaFormat.KEY_AUDIO, str) ? MediaStore.Audio.Media.EXTERNAL_CONTENT_URI : null, "_id=?", new String[]{strArr2[1]});
                    }
                }
            } else {
                if (pn1.a("file", uri.getScheme())) {
                    return uri.getPath();
                }
                pn1.a("content", uri.getScheme());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private final long j(Context context, Uri uri) throws IOException {
        Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            return -1L;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            cursor2.moveToFirst();
            long j = cursor2.getLong(cursor2.getColumnIndex("_size"));
            k34 k34Var = k34.f23233a;
            wx.a(cursor, null);
            return j;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wx.a(cursor, th);
                throw th2;
            }
        }
    }

    private final Uri k(Context context, String str) {
        String str2;
        String str3;
        File fileF;
        if (str == "android.media.action.IMAGE_CAPTURE") {
            str2 = "image-";
            str3 = ".jpg";
        } else if (str == "android.media.action.VIDEO_CAPTURE") {
            str2 = "video-";
            str3 = ".mp4";
        } else {
            str2 = "";
            str3 = "";
        }
        String packageName = context.getPackageName();
        File file = null;
        String absolutePath = null;
        try {
            fileF = f(context, str2, str3);
            if (fileF != null) {
                try {
                    absolutePath = fileF.getAbsolutePath();
                } catch (IOException e) {
                    e = e;
                    file = fileF;
                    e.printStackTrace();
                    fileF = file;
                }
            }
            this.f8981c = absolutePath;
        } catch (IOException e2) {
            e = e2;
        }
        String str4 = packageName + ".zcy.app.fileprovider";
        pn1.c(fileF);
        return FileProvider.getUriForFile(context, str4, fileF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ArrayList<String> l(Map<String, ? extends Object> map) {
        Object obj = map.get("acceptTypes");
        pn1.d(obj, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        return (ArrayList) obj;
    }

    private final ArrayList<String> m(Context context, Intent intent) {
        String dataString;
        if (intent.getData() != null && (dataString = intent.getDataString()) != null) {
            return o.f(dataString);
        }
        if (intent.getClipData() == null) {
            return null;
        }
        ClipData clipData = intent.getClipData();
        pn1.c(clipData);
        int itemCount = clipData.getItemCount();
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < itemCount; i++) {
            ClipData clipData2 = intent.getClipData();
            pn1.c(clipData2);
            Uri uri = clipData2.getItemAt(i).getUri();
            pn1.e(uri, "uri");
            String strI = i(context, uri);
            if (strI != null) {
                arrayList.add(strI);
            }
        }
        return arrayList;
    }

    private final boolean n(Uri uri) {
        return pn1.a("com.android.providers.downloads.documents", uri.getAuthority());
    }

    private final boolean o(Uri uri) {
        return pn1.a("com.android.externalstorage.documents", uri.getAuthority());
    }

    private final boolean p(Uri uri) {
        return pn1.a("com.android.providers.media.documents", uri.getAuthority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(Context context, ArrayList<String> arrayList) {
        Intent intent;
        ArrayList arrayList2 = new ArrayList();
        Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
        this.f8981c = null;
        Uri uriK = k(context, "android.media.action.IMAGE_CAPTURE");
        this.f8979a = uriK;
        intent2.putExtra("output", uriK);
        arrayList2.add(intent2);
        Intent intent3 = new Intent("android.intent.action.PICK");
        intent3.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        Intent intent4 = new Intent("android.intent.action.GET_CONTENT");
        intent4.addCategory("android.intent.category.OPENABLE");
        intent4.setType("*/*");
        arrayList2.add(intent4);
        Object[] array = arrayList2.toArray(new Intent[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        Intent[] intentArr = (Intent[]) array;
        String str = Build.BRAND;
        pn1.e(str, "BRAND");
        Locale locale = Locale.getDefault();
        pn1.e(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        pn1.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        if (p.z(lowerCase, AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO, false, 2, null)) {
            intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            intent.setType("image/*");
        } else {
            Intent intent5 = new Intent("android.intent.action.CHOOSER");
            intent5.putExtra("android.intent.extra.INTENT", intent3);
            intent5.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
            intent = intent5;
        }
        pn1.d(context, "null cannot be cast to non-null type android.app.Activity");
        ActivityCompat.startActivityForResult((Activity) context, intent, 1101, null);
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public void a(final Context context, String str, final Object obj, final MethodChannel.Result result) {
        pn1.f(context, f.X);
        pn1.f(str, com.umeng.ccg.a.z);
        this.f8980b = result;
        EasyPermissions.f.b("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA").g(new e31<Boolean, k34>() { // from class: com.example.flutter_official_webview.handler.ShowFileSelectorHandler$handle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // defpackage.e31
            public /* bridge */ /* synthetic */ k34 invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return k34.f23233a;
            }

            public final void invoke(boolean z) {
                if (!z) {
                    MethodChannel.Result result2 = result;
                    if (result2 != null) {
                        result2.success(this.b(-1, "权限申请失败"));
                        return;
                    }
                    return;
                }
                ShowFileSelectorHandler showFileSelectorHandler = this;
                Object obj2 = obj;
                pn1.d(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
                this.r(context, showFileSelectorHandler.l((Map) obj2));
            }
        }).f(new b()).i((Activity) context);
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public Object b(int i, String str) {
        return LocalMethodCallHandler.DefaultImpls.b(this, i, str);
    }

    @Override // com.example.flutter_official_webview.LocalMethodCallHandler
    public boolean c(Context context) {
        return LocalMethodCallHandler.DefaultImpls.d(this, context);
    }

    public Object g(int i, Object obj) {
        return LocalMethodCallHandler.DefaultImpls.c(this, i, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(Context context, int i, Intent intent) {
        pn1.f(context, f.X);
        ArrayList<String> arrayList = new ArrayList<>();
        if (i == -1) {
            Uri uri = this.f8979a;
            if (uri != null) {
                pn1.c(uri);
                if (j(context, uri) > 0) {
                    Uri uri2 = this.f8979a;
                    pn1.c(uri2);
                    arrayList = o.f(i(context, uri2));
                } else if (intent != null) {
                    ArrayList<String> arrayListM = m(context, intent);
                    if (arrayListM == null) {
                        arrayListM = new ArrayList<>();
                    }
                    arrayList = arrayListM;
                }
            }
        }
        MethodChannel.Result result = this.f8980b;
        if (result != null) {
            result.success(g(0, arrayList));
        }
    }
}
