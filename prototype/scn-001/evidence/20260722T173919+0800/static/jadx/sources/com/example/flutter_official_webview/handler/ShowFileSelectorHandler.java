package com.example.flutter_official_webview.handler;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import com.example.flutter_official_webview.LocalMethodCallHandler;
import com.example.flutter_official_webview.handler.ShowFileSelectorHandler;
import com.haoge.easyandroid.easy.EasyPermissions;
import com.umeng.analytics.pro.f;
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
import java.util.Locale;
import java.util.Map;
import kotlin.collections.o;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String i(android.content.Context r8, android.net.Uri r9) {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.flutter_official_webview.handler.ShowFileSelectorHandler.i(android.content.Context, android.net.Uri):java.lang.String");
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
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q(android.content.Context r8, int r9, android.content.Intent r10) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            defpackage.pn1.f(r8, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = -1
            r2 = 0
            if (r9 != r1) goto L40
            android.net.Uri r9 = r7.f8979a
            if (r9 == 0) goto L32
            defpackage.pn1.c(r9)
            long r3 = r7.j(r8, r9)
            r5 = 0
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 <= 0) goto L32
            r9 = 1
            java.lang.String[] r9 = new java.lang.String[r9]
            android.net.Uri r10 = r7.f8979a
            defpackage.pn1.c(r10)
            java.lang.String r8 = r7.i(r8, r10)
            r9[r2] = r8
            java.util.ArrayList r0 = kotlin.collections.m.f(r9)
            goto L40
        L32:
            if (r10 == 0) goto L40
            java.util.ArrayList r8 = r7.m(r8, r10)
            if (r8 != 0) goto L3f
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L3f:
            r0 = r8
        L40:
            io.flutter.plugin.common.MethodChannel$Result r8 = r7.f8980b
            if (r8 == 0) goto L4b
            java.lang.Object r9 = r7.g(r2, r0)
            r8.success(r9)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.flutter_official_webview.handler.ShowFileSelectorHandler.q(android.content.Context, int, android.content.Intent):void");
    }
}
