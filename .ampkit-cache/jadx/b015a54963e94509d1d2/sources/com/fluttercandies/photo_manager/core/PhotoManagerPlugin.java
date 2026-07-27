package com.fluttercandies.photo_manager.core;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.fluttercandies.photo_manager.core.PhotoManagerPlugin;
import com.fluttercandies.photo_manager.core.entity.PermissionResult;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.umeng.analytics.pro.cj;
import defpackage.au2;
import defpackage.c31;
import defpackage.ce0;
import defpackage.cu2;
import defpackage.cx3;
import defpackage.k34;
import defpackage.ns2;
import defpackage.o83;
import defpackage.of;
import defpackage.os2;
import defpackage.pn1;
import defpackage.qf;
import defpackage.qq0;
import defpackage.qz1;
import defpackage.u40;
import defpackage.xw0;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.n;
import kotlin.collections.p;
import org.android.agoo.common.AgooConstants;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class PhotoManagerPlugin implements MethodChannel.MethodCallHandler {
    public static final b h = new b(null);
    private static final ThreadPoolExecutor i = new ThreadPoolExecutor(8, Integer.MAX_VALUE, 1, TimeUnit.MINUTES, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f9165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final os2 f9166c;
    private final PhotoManagerDeleteManager d;
    private final cu2 e;
    private final au2 f;
    private boolean g;

    public static final class a implements ns2 {
        a() {
        }

        @Override // defpackage.ns2
        public void a(List<String> list, List<String> list2) {
            pn1.f(list, "deniedPermissions");
            pn1.f(list2, "grantedPermissions");
        }

        @Override // defpackage.ns2
        public void onGranted() {
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(c31 c31Var) {
            pn1.f(c31Var, "$tmp0");
            c31Var.invoke();
        }

        public final void b(final c31<k34> c31Var) {
            pn1.f(c31Var, "runnable");
            PhotoManagerPlugin.i.execute(new Runnable() { // from class: du2
                @Override // java.lang.Runnable
                public final void run() {
                    PhotoManagerPlugin.b.c(c31Var);
                }
            });
        }
    }

    public static final class c implements ns2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MethodCall f9167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoManagerPlugin f9168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o83 f9169c;
        final /* synthetic */ boolean d;
        final /* synthetic */ ArrayList<String> e;

        c(MethodCall methodCall, PhotoManagerPlugin photoManagerPlugin, o83 o83Var, boolean z, ArrayList<String> arrayList) {
            this.f9167a = methodCall;
            this.f9168b = photoManagerPlugin;
            this.f9169c = o83Var;
            this.d = z;
            this.e = arrayList;
        }

        @Override // defpackage.ns2
        public void a(List<String> list, List<String> list2) {
            pn1.f(list, "deniedPermissions");
            pn1.f(list2, "grantedPermissions");
            qz1.d("onDenied call.method = " + this.f9167a.method);
            if (pn1.a(this.f9167a.method, "requestPermissionExtend")) {
                this.f9169c.i(Integer.valueOf(PermissionResult.Denied.getValue()));
                return;
            }
            if (!list2.containsAll(this.e)) {
                this.f9168b.m(this.f9169c);
                return;
            }
            qz1.d("onGranted call.method = " + this.f9167a.method);
            this.f9168b.l(this.f9167a, this.f9169c, this.d);
        }

        @Override // defpackage.ns2
        public void onGranted() {
            qz1.d("onGranted call.method = " + this.f9167a.method);
            this.f9168b.l(this.f9167a, this.f9169c, this.d);
        }
    }

    public PhotoManagerPlugin(Context context, BinaryMessenger binaryMessenger, Activity activity, os2 os2Var) {
        pn1.f(context, "applicationContext");
        pn1.f(binaryMessenger, "messenger");
        pn1.f(os2Var, "permissionsUtils");
        this.f9164a = context;
        this.f9165b = activity;
        this.f9166c = os2Var;
        os2Var.m(new a());
        this.d = new PhotoManagerDeleteManager(context, this.f9165b);
        this.e = new cu2(context, binaryMessenger, new Handler(Looper.getMainLooper()));
        this.f = new au2(context);
    }

    private final int h(MethodCall methodCall, String str) {
        Object objArgument = methodCall.argument(str);
        pn1.c(objArgument);
        return ((Number) objArgument).intValue();
    }

    private final xw0 i(MethodCall methodCall) {
        Object objArgument = methodCall.argument("option");
        pn1.c(objArgument);
        return u40.f26706a.e((Map) objArgument);
    }

    private final String j(MethodCall methodCall, String str) {
        Object objArgument = methodCall.argument(str);
        pn1.c(objArgument);
        return (String) objArgument;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void k(MethodCall methodCall, o83 o83Var, boolean z) {
        boolean zBooleanValue;
        String str = methodCall.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -2060338679:
                    if (str.equals("saveImageWithPath")) {
                        try {
                            Object objArgument = methodCall.argument(FileAttachment.KEY_PATH);
                            pn1.c(objArgument);
                            String str2 = (String) objArgument;
                            String str3 = (String) methodCall.argument("title");
                            if (str3 == null) {
                                str3 = "";
                            }
                            String str4 = (String) methodCall.argument(IBaseDBOperator.ORDER_BY_DESC);
                            if (str4 == null) {
                                str4 = "";
                            }
                            String str5 = (String) methodCall.argument("relativePath");
                            if (str5 == null) {
                                str5 = "";
                            }
                            of ofVarY = this.f.y(str2, str3, str4, str5);
                            if (ofVarY == null) {
                                o83Var.i(null);
                                return;
                            } else {
                                o83Var.i(u40.f26706a.a(ofVarY));
                                return;
                            }
                        } catch (Exception e) {
                            qz1.c("save image error", e);
                            o83Var.i(null);
                            return;
                        }
                    }
                    break;
                case -1793329916:
                    if (str.equals("removeNoExistsAssets")) {
                        this.f.v(o83Var);
                        return;
                    }
                    break;
                case -1491271588:
                    if (str.equals("getColumnNames")) {
                        this.f.m(o83Var);
                        return;
                    }
                    break;
                case -1283288098:
                    if (str.equals("getLatLngAndroidQ")) {
                        Object objArgument2 = methodCall.argument("id");
                        pn1.c(objArgument2);
                        o83Var.i(this.f.p((String) objArgument2));
                        return;
                    }
                    break;
                case -1167306339:
                    if (str.equals("getAssetListPaged")) {
                        Object objArgument3 = methodCall.argument("id");
                        pn1.c(objArgument3);
                        String str6 = (String) objArgument3;
                        Object objArgument4 = methodCall.argument("type");
                        pn1.c(objArgument4);
                        int iIntValue = ((Number) objArgument4).intValue();
                        Object objArgument5 = methodCall.argument("page");
                        pn1.c(objArgument5);
                        int iIntValue2 = ((Number) objArgument5).intValue();
                        Object objArgument6 = methodCall.argument("size");
                        pn1.c(objArgument6);
                        o83Var.i(u40.f26706a.b(this.f.i(str6, iIntValue, iIntValue2, ((Number) objArgument6).intValue(), i(methodCall))));
                        return;
                    }
                    break;
                case -1165452507:
                    if (str.equals("getAssetListRange")) {
                        o83Var.i(u40.f26706a.b(this.f.j(j(methodCall, "id"), h(methodCall, "type"), h(methodCall, cj.r), h(methodCall, cj.s), i(methodCall))));
                        return;
                    }
                    break;
                case -1039689911:
                    if (str.equals(AgooConstants.MESSAGE_NOTIFICATION)) {
                        if (pn1.a((Boolean) methodCall.argument(AgooConstants.MESSAGE_NOTIFICATION), Boolean.TRUE)) {
                            this.e.e();
                        } else {
                            this.e.f();
                        }
                        o83Var.i(null);
                        return;
                    }
                    break;
                case -948382752:
                    if (str.equals("requestCacheAssetsThumb")) {
                        Object objArgument7 = methodCall.argument(MemberChangeAttachment.TAG_ACCOUNTS);
                        pn1.c(objArgument7);
                        Object objArgument8 = methodCall.argument("option");
                        pn1.c(objArgument8);
                        this.f.w((List) objArgument7, cx3.f.a((Map) objArgument8), o83Var);
                        return;
                    }
                    break;
                case -886445535:
                    if (str.equals("getFullFile")) {
                        Object objArgument9 = methodCall.argument("id");
                        pn1.c(objArgument9);
                        String str7 = (String) objArgument9;
                        if (z) {
                            Object objArgument10 = methodCall.argument("isOrigin");
                            pn1.c(objArgument10);
                            zBooleanValue = ((Boolean) objArgument10).booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        this.f.o(str7, zBooleanValue, o83Var);
                        return;
                    }
                    break;
                case -626940993:
                    if (str.equals("moveAssetToPath")) {
                        Object objArgument11 = methodCall.argument("assetId");
                        pn1.c(objArgument11);
                        Object objArgument12 = methodCall.argument("albumId");
                        pn1.c(objArgument12);
                        this.f.u((String) objArgument11, (String) objArgument12, o83Var);
                        return;
                    }
                    break;
                case -151967598:
                    if (str.equals("fetchPathProperties")) {
                        Object objArgument13 = methodCall.argument("id");
                        pn1.c(objArgument13);
                        Object objArgument14 = methodCall.argument("type");
                        pn1.c(objArgument14);
                        qf qfVarG = this.f.g((String) objArgument13, ((Number) objArgument14).intValue(), i(methodCall));
                        if (qfVarG != null) {
                            o83Var.i(u40.f26706a.c(n.e(qfVarG)));
                            return;
                        } else {
                            o83Var.i(null);
                            return;
                        }
                    }
                    break;
                case 163601886:
                    if (str.equals("saveImage")) {
                        try {
                            Object objArgument15 = methodCall.argument("image");
                            pn1.c(objArgument15);
                            byte[] bArr = (byte[]) objArgument15;
                            String str8 = (String) methodCall.argument("title");
                            if (str8 == null) {
                                str8 = "";
                            }
                            String str9 = (String) methodCall.argument(IBaseDBOperator.ORDER_BY_DESC);
                            if (str9 == null) {
                                str9 = "";
                            }
                            String str10 = (String) methodCall.argument("relativePath");
                            if (str10 == null) {
                                str10 = "";
                            }
                            of ofVarZ = this.f.z(bArr, str8, str9, str10);
                            if (ofVarZ == null) {
                                o83Var.i(null);
                                return;
                            } else {
                                o83Var.i(u40.f26706a.a(ofVarZ));
                                return;
                            }
                        } catch (Exception e2) {
                            qz1.c("save image error", e2);
                            o83Var.i(null);
                            return;
                        }
                    }
                    break;
                case 175491326:
                    if (str.equals("saveVideo")) {
                        try {
                            Object objArgument16 = methodCall.argument(FileAttachment.KEY_PATH);
                            pn1.c(objArgument16);
                            String str11 = (String) objArgument16;
                            Object objArgument17 = methodCall.argument("title");
                            pn1.c(objArgument17);
                            String str12 = (String) objArgument17;
                            String str13 = (String) methodCall.argument(IBaseDBOperator.ORDER_BY_DESC);
                            if (str13 == null) {
                                str13 = "";
                            }
                            String str14 = (String) methodCall.argument("relativePath");
                            if (str14 == null) {
                                str14 = "";
                            }
                            of ofVarA = this.f.A(str11, str12, str13, str14);
                            if (ofVarA == null) {
                                o83Var.i(null);
                                return;
                            } else {
                                o83Var.i(u40.f26706a.a(ofVarA));
                                return;
                            }
                        } catch (Exception e3) {
                            qz1.c("save video error", e3);
                            o83Var.i(null);
                            return;
                        }
                    }
                    break;
                case 326673488:
                    if (str.equals("fetchEntityProperties")) {
                        Object objArgument18 = methodCall.argument("id");
                        pn1.c(objArgument18);
                        of ofVarF = this.f.f((String) objArgument18);
                        o83Var.i(ofVarF != null ? u40.f26706a.a(ofVarF) : null);
                        return;
                    }
                    break;
                case 624480877:
                    if (str.equals("getAssetsByRange")) {
                        this.f.l(o83Var, i(methodCall), h(methodCall, cj.r), h(methodCall, cj.s), h(methodCall, "type"));
                        return;
                    }
                    break;
                case 857200492:
                    if (str.equals("assetExists")) {
                        Object objArgument19 = methodCall.argument("id");
                        pn1.c(objArgument19);
                        this.f.b((String) objArgument19, o83Var);
                        return;
                    }
                    break;
                case 972925196:
                    if (str.equals("cancelCacheRequests")) {
                        this.f.c();
                        o83Var.i(null);
                        return;
                    }
                    break;
                case 1063055279:
                    if (str.equals("getOriginBytes")) {
                        Object objArgument20 = methodCall.argument("id");
                        pn1.c(objArgument20);
                        this.f.r((String) objArgument20, o83Var, z);
                        return;
                    }
                    break;
                case 1150344167:
                    if (str.equals("deleteWithIds")) {
                        try {
                            Object objArgument21 = methodCall.argument(MemberChangeAttachment.TAG_ACCOUNTS);
                            pn1.c(objArgument21);
                            List<String> list = (List) objArgument21;
                            if (Build.VERSION.SDK_INT < 30) {
                                this.d.b(list);
                                o83Var.i(list);
                                return;
                            }
                            List<String> list2 = list;
                            ArrayList arrayList = new ArrayList(p.s(list2, 10));
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(this.f.t((String) it.next()));
                            }
                            this.d.c(CollectionsKt___CollectionsKt.i0(arrayList), o83Var);
                            return;
                        } catch (Exception e4) {
                            qz1.c("deleteWithIds failed", e4);
                            o83.l(o83Var, "deleteWithIds failed", null, null, 6, null);
                            return;
                        }
                    }
                    break;
                case 1177116769:
                    if (str.equals("getMediaUrl")) {
                        Object objArgument22 = methodCall.argument("id");
                        pn1.c(objArgument22);
                        Object objArgument23 = methodCall.argument("type");
                        pn1.c(objArgument23);
                        o83Var.i(this.f.q(Long.parseLong((String) objArgument22), ((Number) objArgument23).intValue()));
                        return;
                    }
                    break;
                case 1375013309:
                    if (str.equals("getAssetPathList")) {
                        Object objArgument24 = methodCall.argument("type");
                        pn1.c(objArgument24);
                        int iIntValue3 = ((Number) objArgument24).intValue();
                        Object objArgument25 = methodCall.argument("hasAll");
                        pn1.c(objArgument25);
                        boolean zBooleanValue2 = ((Boolean) objArgument25).booleanValue();
                        xw0 xw0VarI = i(methodCall);
                        Object objArgument26 = methodCall.argument("onlyAll");
                        pn1.c(objArgument26);
                        o83Var.i(u40.f26706a.c(this.f.k(iIntValue3, zBooleanValue2, ((Boolean) objArgument26).booleanValue(), xw0VarI)));
                        return;
                    }
                    break;
                case 1477946491:
                    if (str.equals("copyAsset")) {
                        Object objArgument27 = methodCall.argument("assetId");
                        pn1.c(objArgument27);
                        Object objArgument28 = methodCall.argument("galleryId");
                        pn1.c(objArgument28);
                        this.f.e((String) objArgument27, (String) objArgument28, o83Var);
                        return;
                    }
                    break;
                case 1806009333:
                    if (str.equals("getAssetCount")) {
                        this.f.h(o83Var, i(methodCall), h(methodCall, "type"));
                        return;
                    }
                    break;
                case 1966168096:
                    if (str.equals("getThumb")) {
                        Object objArgument29 = methodCall.argument("id");
                        pn1.c(objArgument29);
                        Object objArgument30 = methodCall.argument("option");
                        pn1.c(objArgument30);
                        this.f.s((String) objArgument29, cx3.f.a((Map) objArgument30), o83Var);
                        return;
                    }
                    break;
            }
        }
        o83Var.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(final MethodCall methodCall, final o83 o83Var, final boolean z) {
        if (pn1.a(methodCall.method, "requestPermissionExtend")) {
            o83Var.i(Integer.valueOf(PermissionResult.Authorized.getValue()));
        } else {
            h.b(new c31<k34>() { // from class: com.fluttercandies.photo_manager.core.PhotoManagerPlugin$onHandlePermissionResult$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // defpackage.c31
                public /* bridge */ /* synthetic */ k34 invoke() {
                    invoke2();
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    try {
                        this.this$0.k(methodCall, o83Var, z);
                    } catch (Exception e) {
                        MethodCall methodCall2 = methodCall;
                        String str = methodCall2.method;
                        Object obj = methodCall2.arguments;
                        o83Var.k("The " + str + " method has an error: " + e.getMessage(), qq0.b(e), obj);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(o83 o83Var) {
        o83Var.k("Request for permission failed.", "User denied permission.", null);
    }

    public final void f(Activity activity) {
        this.f9165b = activity;
        this.d.a(activity);
    }

    public final PhotoManagerDeleteManager g() {
        return this.d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean z;
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        final o83 o83Var = new o83(result, methodCall);
        if (pn1.a(methodCall.method, "ignorePermissionCheck")) {
            Object objArgument = methodCall.argument("ignore");
            pn1.c(objArgument);
            boolean zBooleanValue = ((Boolean) objArgument).booleanValue();
            this.g = zBooleanValue;
            o83Var.i(Boolean.valueOf(zBooleanValue));
            return;
        }
        String str = methodCall.method;
        boolean z2 = false;
        if (str != null) {
            switch (str.hashCode()) {
                case -1914421335:
                    if (str.equals("systemVersion")) {
                        o83Var.i(String.valueOf(Build.VERSION.SDK_INT));
                        z = true;
                    }
                    z = false;
                    break;
                case -582375106:
                    if (str.equals("forceOldApi")) {
                        this.f.B(true);
                        o83Var.i(1);
                        z = true;
                    }
                    z = false;
                    break;
                case 107332:
                    if (str.equals("log")) {
                        qz1 qz1Var = qz1.f25761a;
                        Boolean bool = (Boolean) methodCall.arguments();
                        qz1Var.g(bool == null ? false : bool.booleanValue());
                        o83Var.i(1);
                        z = true;
                    }
                    z = false;
                    break;
                case 1541932953:
                    if (str.equals("clearFileCache")) {
                        com.bumptech.glide.a.d(this.f9164a).c();
                        h.b(new c31<k34>() { // from class: com.fluttercandies.photo_manager.core.PhotoManagerPlugin$onMethodCall$handleResult$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // defpackage.c31
                            public /* bridge */ /* synthetic */ k34 invoke() {
                                invoke2();
                                return k34.f23233a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                this.this$0.f.d();
                                o83Var.i(1);
                            }
                        });
                        z = true;
                    }
                    z = false;
                    break;
                case 1789114534:
                    if (str.equals("openSetting")) {
                        this.f9166c.e(this.f9165b);
                        o83Var.i(1);
                        z = true;
                    }
                    z = false;
                    break;
                case 1920532602:
                    if (str.equals("releaseMemoryCache")) {
                        o83Var.i(1);
                        z = true;
                    }
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
        }
        if (z) {
            return;
        }
        if (this.g) {
            if (Build.VERSION.SDK_INT >= 29 && this.f9166c.h(this.f9164a, "android.permission.ACCESS_MEDIA_LOCATION")) {
                z2 = true;
            }
            l(methodCall, o83Var, z2);
            return;
        }
        if (this.f9166c.i()) {
            o83Var.k("PERMISSION_REQUESTING", "Another permission request is still ongoing. Please request after the existing one is done.", null);
            return;
        }
        boolean z3 = this.f9166c.k(methodCall) && Build.VERSION.SDK_INT <= 29 && this.f9166c.h(this.f9164a, "android.permission.WRITE_EXTERNAL_STORAGE");
        int i2 = Build.VERSION.SDK_INT;
        boolean z4 = i2 < 33 && this.f9166c.h(this.f9164a, "android.permission.READ_EXTERNAL_STORAGE");
        if (this.f9166c.j(methodCall) && i2 >= 29 && this.f9166c.h(this.f9164a, "android.permission.ACCESS_MEDIA_LOCATION")) {
            z2 = true;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        if (z4) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        if (z3) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (z2 && i2 >= 29) {
            arrayList.add("android.permission.ACCESS_MEDIA_LOCATION");
        }
        if (i2 >= 33) {
            this.f9166c.a(this.f9164a, arrayList, methodCall, o83Var);
            if (o83Var.f()) {
                return;
            }
        }
        os2 os2Var = this.f9166c;
        os2Var.n(this.f9165b);
        os2Var.m(new c(methodCall, this, o83Var, z2, arrayList));
        os2Var.f(3001, arrayList);
    }
}
