package com.beizi.ad.internal.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.ad.AdActivity;
import com.beizi.ad.internal.h.o;
import com.beizi.ad.internal.h.u;
import com.beizi.ad.internal.h.v;
import com.beizi.ad.internal.k;
import com.beizi.ad.internal.view.AdWebView;
import com.beizi.fusion.R;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.compress.Checker;
import com.umeng.analytics.pro.cj;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"InlinedApi"})
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String[] f6916a = {"default", "expanded"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final AdWebView f6917b;
    int e;
    int f;
    int g;
    boolean j;
    private int l;
    private int m;
    private Activity n;
    private ViewGroup o;
    private int q;
    private boolean k = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f6918c = false;
    boolean d = false;
    boolean h = false;
    boolean i = false;
    private int[] p = new int[4];
    private boolean r = false;
    private g s = null;

    /* JADX INFO: renamed from: com.beizi.ad.internal.view.f$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6925a;

        static {
            int[] iArr = new int[AdActivity.b.values().length];
            f6925a = iArr;
            try {
                iArr[AdActivity.b.landscape.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6925a[AdActivity.b.portrait.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6925a[AdActivity.b.none.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum a {
        top_left,
        top_right,
        center,
        bottom_left,
        bottom_right,
        top_center,
        bottom_center
    }

    protected enum b {
        STARTING_DEFAULT,
        STARTING_EXPANDED
    }

    public f(AdWebView adWebView) {
        this.f6917b = adWebView;
    }

    private void c(ArrayList<Pair<String, String>> arrayList) {
        String strDecode = null;
        for (Pair<String, String> pair : arrayList) {
            if (((String) pair.first).equals("uri")) {
                strDecode = Uri.decode((String) pair.second);
            }
        }
        if (o.a(strDecode)) {
            return;
        }
        this.f6917b.b(strDecode);
        this.f6917b.c();
    }

    private void d(ArrayList<Pair<String, String>> arrayList) {
        String str = null;
        for (Pair<String, String> pair : arrayList) {
            if (((String) pair.first).equals("uri")) {
                str = (String) pair.second;
            }
        }
        if (str == null) {
            return;
        }
        final String strDecode = Uri.decode(str);
        AlertDialog.Builder builder = new AlertDialog.Builder(u.b(this.f6917b));
        builder.setTitle(R.string.beizi_store_picture_title);
        builder.setMessage(R.string.beizi_store_picture_message);
        builder.setPositiveButton(R.string.beizi_store_picture_accept, new DialogInterface.OnClickListener() { // from class: com.beizi.ad.internal.view.f.2
            /* JADX WARN: Code restructure failed: missing block: B:46:0x00dc, code lost:
            
                if (r6 == null) goto L55;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00de, code lost:
            
                r6.close();
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
            
                if (r6 == null) goto L55;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x00e7, code lost:
            
                if (r6 == null) goto L55;
             */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
            @Override // android.content.DialogInterface.OnClickListener
            @SuppressLint({"NewApi"})
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onClick(DialogInterface dialogInterface, int i) throws Throwable {
                String str2;
                FileOutputStream fileOutputStream;
                Throwable th;
                byte[] bArrDecode;
                try {
                    if (strDecode.startsWith("data:")) {
                        if (strDecode.contains("image/gif")) {
                            str2 = ".gif";
                        } else if (strDecode.contains(Checker.MIME_TYPE_JPEG) || strDecode.contains("image/pjpeg")) {
                            str2 = ".jpg";
                        } else if (!strDecode.contains("image/png")) {
                            str2 = strDecode.contains("image/tiff") ? ".tif" : strDecode.contains("image/svg+xml") ? ".svg" : ".png";
                        }
                        boolean zContains = strDecode.contains("base64");
                        File file = new File(com.beizi.ad.lance.a.h.b(f.this.f6917b.getContext()), System.currentTimeMillis() + str2);
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                fileOutputStream = new FileOutputStream(file);
                            } catch (IOException unused) {
                            }
                        } catch (FileNotFoundException unused2) {
                        } catch (IOException unused3) {
                        } catch (IllegalArgumentException unused4) {
                        } catch (Throwable th2) {
                            fileOutputStream = null;
                            th = th2;
                        }
                        try {
                            if (file.canWrite()) {
                                if (zContains) {
                                    String str3 = strDecode;
                                    bArrDecode = Base64.decode(str3.substring(str3.lastIndexOf(Constants.ACCEPT_TIME_SEPARATOR_SP) + 1, strDecode.length()), 0);
                                } else {
                                    String str4 = strDecode;
                                    bArrDecode = com.beizi.ad.internal.h.g.a(str4.substring(str4.lastIndexOf(Constants.ACCEPT_TIME_SEPARATOR_SP) + 1, strDecode.length()));
                                }
                                fileOutputStream.write(bArrDecode);
                            }
                            fileOutputStream.close();
                        } catch (FileNotFoundException unused5) {
                            fileOutputStream2 = fileOutputStream;
                        } catch (IOException unused6) {
                            fileOutputStream2 = fileOutputStream;
                        } catch (IllegalArgumentException unused7) {
                            fileOutputStream2 = fileOutputStream;
                        } catch (Throwable th3) {
                            th = th3;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused8) {
                                }
                            }
                            throw th;
                        }
                    }
                    f.this.f6917b.c();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        builder.setNegativeButton(R.string.beizi_store_picture_decline, new DialogInterface.OnClickListener() { // from class: com.beizi.ad.internal.view.f.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.create().show();
    }

    private void e() {
        if (this.f6917b.getContextFromMutableContext() instanceof Activity) {
            Activity activity = (Activity) this.f6917b.getContextFromMutableContext();
            int[] iArr = new int[2];
            this.f6917b.getLocationOnScreen(iArr);
            iArr[1] = iArr[1] - activity.getWindow().findViewById(android.R.id.content).getTop();
            this.f6917b.measure(0, 0);
            int[] iArr2 = {this.f6917b.getMeasuredWidth(), this.f6917b.getMeasuredHeight()};
            u.a(activity, iArr2);
            this.f6917b.c(String.format("javascript:window.mraid.util.setDefaultPosition(%d, %d, %d, %d)", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]), Integer.valueOf(iArr2[0]), Integer.valueOf(iArr2[1])));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f(ArrayList<Pair<String, String>> arrayList) {
        v vVarJ;
        if (arrayList != null) {
            try {
                vVarJ = arrayList.size() > 0 ? v.j(URLDecoder.decode((String) arrayList.get(0).second, "UTF-8")) : null;
            } catch (UnsupportedEncodingException unused) {
                return;
            }
        }
        if (vVarJ != null) {
            try {
                Intent intentJ = vVarJ.j();
                intentJ.setFlags(268435456);
                this.f6917b.getContext().startActivity(intentJ);
                this.f6917b.c();
            } catch (Exception unused2) {
            }
        }
    }

    private void g(ArrayList<Pair<String, String>> arrayList) {
        AdActivity.b bVarA = AdActivity.b.none;
        int i = 1;
        boolean z = true;
        for (Pair<String, String> pair : arrayList) {
            if (((String) pair.first).equals("allow_orientation_change")) {
                z = Boolean.parseBoolean((String) pair.second);
            } else if (((String) pair.first).equals("force_orientation")) {
                bVarA = a((String) pair.second);
            }
        }
        try {
            if (this.f6918c || this.f6917b.adViewImpl.e()) {
                AdWebView adWebView = this.f6917b;
                Activity activityC = adWebView.f6849a ? c() : (Activity) u.b(adWebView);
                if (z) {
                    AdActivity.b(activityC);
                    return;
                }
                int i2 = AnonymousClass4.f6925a[bVarA.ordinal()];
                if (i2 == 1) {
                    i = 2;
                } else if (i2 != 2) {
                    i = 0;
                }
                AdActivity.a(activityC, i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void h(ArrayList<Pair<String, String>> arrayList) {
        String str = "top-right";
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        boolean z = true;
        for (Pair<String, String> pair : arrayList) {
            try {
                if (((String) pair.first).equals("w")) {
                    i = Integer.parseInt((String) pair.second);
                } else if (((String) pair.first).equals("h")) {
                    i2 = Integer.parseInt((String) pair.second);
                } else if (((String) pair.first).equals("offset_x")) {
                    i3 = Integer.parseInt((String) pair.second);
                } else if (((String) pair.first).equals("offset_y")) {
                    i4 = Integer.parseInt((String) pair.second);
                } else if (((String) pair.first).equals("custom_close_position")) {
                    str = (String) pair.second;
                } else if (((String) pair.first).equals("allow_offscreen")) {
                    z = Boolean.parseBoolean((String) pair.second);
                }
            } catch (NumberFormatException unused) {
                return;
            }
        }
        if (i > this.l && i2 > this.m) {
            this.f6917b.c("javascript:mraid.util.errorEvent('Resize called with resizeProperties larger than the screen.', 'mraid.resize()')");
            return;
        }
        a aVarValueOf = a.top_right;
        try {
            aVarValueOf = a.valueOf(str.replace('-', '_'));
        } catch (IllegalArgumentException unused2) {
        }
        this.f6917b.resize(i, i2, i3, i4, aVarValueOf, z);
        this.f6917b.c();
        this.f6917b.c("javascript:window.mraid.util.stateChangeEvent('resized');");
        this.d = true;
    }

    void b(ArrayList<Pair<String, String>> arrayList) {
        AdActivity.b bVar = AdActivity.b.none;
        String strDecode = null;
        final AdActivity.b bVarA = bVar;
        int i = -1;
        int i2 = -1;
        boolean z = false;
        final boolean z2 = true;
        for (Pair<String, String> pair : arrayList) {
            if (((String) pair.first).equals("w")) {
                try {
                    i = Integer.parseInt((String) pair.second);
                } catch (NumberFormatException unused) {
                }
            } else if (((String) pair.first).equals("h")) {
                i2 = Integer.parseInt((String) pair.second);
            } else if (((String) pair.first).equals("useCustomClose")) {
                z = Boolean.parseBoolean((String) pair.second);
            } else if (((String) pair.first).equals("url")) {
                strDecode = Uri.decode((String) pair.second);
            } else if (((String) pair.first).equals("allow_orientation_change")) {
                z2 = Boolean.parseBoolean((String) pair.second);
            } else if (((String) pair.first).equals("force_orientation")) {
                bVarA = a((String) pair.second);
            }
        }
        if (o.a(strDecode)) {
            this.f6917b.a(i, i2, z, this, z2, bVarA);
        } else {
            try {
                g gVar = new g(this.f6917b.adViewImpl, this);
                this.s = gVar;
                gVar.a(strDecode);
                this.f6917b.adViewImpl.a(this.s.getMRAIDImplementation(), z, new AdWebView.b() { // from class: com.beizi.ad.internal.view.f.1
                    @Override // com.beizi.ad.internal.view.AdWebView.b
                    public void a() {
                        if (f.this.c() != null) {
                            f.this.s.a(f.this.c(), z2, bVarA);
                            AdViewImpl.setMRAIDFullscreenListener(null);
                        }
                    }
                });
            } catch (Exception unused2) {
            }
        }
        this.f6917b.c("javascript:window.mraid.util.stateChangeEvent('expanded');");
        this.f6918c = true;
        if (this.f6917b.adViewImpl.e()) {
            return;
        }
        this.f6917b.adViewImpl.getAdDispatcher().c();
    }

    void a(AdWebView adWebView, String str) {
        if (this.k) {
            return;
        }
        String str2 = this.f6917b.adViewImpl.d() ? "inline" : MediationConstant.RIT_TYPE_INTERSTITIAL;
        boolean zEquals = str.equals(f6916a[b.STARTING_EXPANDED.ordinal()]);
        this.r = zEquals;
        this.f6917b.f6849a = zEquals;
        adWebView.c("javascript:window.mraid.util.setPlacementType('" + str2 + "')");
        if (!this.r) {
            a(adWebView);
            g();
            f();
            e();
        }
        this.f6917b.f();
        adWebView.c("javascript:window.mraid.util.stateChangeEvent('" + str + "')");
        adWebView.c("javascript:window.mraid.util.readyEvent();");
        this.e = this.f6917b.getLayoutParams().width;
        this.f = this.f6917b.getLayoutParams().height;
        if (this.f6917b.adViewImpl.getMediaType().equals(k.BANNER)) {
            this.g = ((FrameLayout.LayoutParams) this.f6917b.getLayoutParams()).gravity;
        }
        this.k = true;
        a(this.f6917b.g());
    }

    private void f() {
        if (this.f6917b.getContextFromMutableContext() instanceof Activity) {
            Activity activity = (Activity) this.f6917b.getContextFromMutableContext();
            int[] iArrA = u.a(activity);
            int i = iArrA[0];
            int top = iArrA[1] - activity.getWindow().findViewById(android.R.id.content).getTop();
            float f = activity.getResources().getDisplayMetrics().density;
            int i2 = (int) ((top / f) + 0.5f);
            int i3 = (int) ((i / f) + 0.5f);
            this.f6917b.c("javascript:window.mraid.util.setMaxSize(" + i3 + ", " + i2 + ")");
        }
    }

    Activity c() {
        return this.n;
    }

    private void e(ArrayList<Pair<String, String>> arrayList) {
        String str = null;
        for (Pair<String, String> pair : arrayList) {
            if (((String) pair.first).equals("uri")) {
                str = (String) pair.second;
            }
        }
        if (str == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setFlags(268435456);
        try {
            intent.setDataAndType(Uri.parse(URLDecoder.decode(str, "UTF-8")), "video/mp4");
            this.f6917b.getContext().startActivity(intent);
            this.f6917b.c();
        } catch (UnsupportedEncodingException | Exception unused) {
        }
    }

    ViewGroup d() {
        return this.o;
    }

    private void g() {
        if (this.f6917b.getContextFromMutableContext() instanceof Activity) {
            int[] iArrB = u.b((Activity) this.f6917b.getContextFromMutableContext());
            this.l = iArrB[0];
            this.m = iArrB[1];
            this.f6917b.c("javascript:window.mraid.util.setScreenSize(" + this.l + ", " + this.m + ")");
        }
    }

    private void a(AdWebView adWebView, String str, boolean z) {
        adWebView.c(String.format("javascript:window.mraid.util.setSupports('%s', %s)", str, String.valueOf(z)));
    }

    @SuppressLint({"NewApi"})
    private void a(AdWebView adWebView) {
        if (a(new Intent("android.intent.action.VIEW", Uri.parse("sms:5555555555")))) {
            a(adWebView, "sms", true);
        }
        if (a(new Intent("android.intent.action.VIEW", Uri.parse("tel:5555555555")))) {
            a(adWebView, "tel", true);
        }
        try {
            if (a(new Intent("android.intent.action.EDIT").setData(Uri.parse(com.beizi.ad.lance.a.b.b("Y29udGVudDovL2NvbS5hbmRyb2lkLmNhbGVuZGFyL2V2ZW50cw=="))))) {
                a(adWebView, "calendar", true);
                this.i = true;
            } else if (a(new Intent("android.intent.action.EDIT").setType("vnd.android.cursor.item/event"))) {
                a(adWebView, "calendar", true);
                this.i = true;
                v.f6663a = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        a(adWebView, "inlineVideo", true);
    }

    void b() {
        boolean zG = this.f6917b.g();
        if (this.j != zG) {
            a(zG);
        }
    }

    boolean a(Intent intent) {
        return this.f6917b.getContext().getPackageManager().queryIntentActivities(intent, 0).size() > 0;
    }

    void a(boolean z) {
        if (this.k) {
            this.j = z;
            this.f6917b.c("javascript:window.mraid.util.setIsViewable(" + z + ")");
        }
    }

    void a(int i, int i2, int i3, int i4) {
        if (this.f6917b.getContextFromMutableContext() instanceof Activity) {
            int[] iArr = this.p;
            if (iArr[0] == i && iArr[1] == i2 && iArr[2] == i3 && iArr[3] == i4) {
                return;
            }
            iArr[0] = i;
            iArr[1] = i2;
            iArr[2] = i3;
            iArr[3] = i4;
            Activity activity = (Activity) this.f6917b.getContextFromMutableContext();
            int[] iArr2 = {i, i2 - activity.getWindow().findViewById(android.R.id.content).getTop(), i3, i4};
            u.a(activity, iArr2);
            int i5 = iArr2[0];
            int i6 = iArr2[1];
            int i7 = iArr2[2];
            int i8 = iArr2[3];
            this.f6917b.c(String.format("javascript:window.mraid.util.setCurrentPosition(%d, %d, %d, %d)", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)));
            this.f6917b.c(String.format("javascript:window.mraid.util.sizeChangeEvent(%d, %d)", Integer.valueOf(i7), Integer.valueOf(i8)));
        }
    }

    public void a() {
        Activity activity;
        Activity activity2;
        if (!this.f6918c && !this.d && !this.r) {
            if (this.f6917b.adViewImpl.e()) {
                this.f6917b.adViewImpl.getAdDispatcher().b();
                if (!(this.f6917b.getContextFromMutableContext() instanceof Activity) || (activity2 = (Activity) this.f6917b.getContextFromMutableContext()) == null || activity2.isFinishing()) {
                    return;
                }
                activity2.finish();
                return;
            }
            this.f6917b.d();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f6917b.getLayoutParams());
        layoutParams.height = this.f;
        layoutParams.width = this.e;
        if (this.f6917b.adViewImpl.getMediaType().equals(k.BANNER)) {
            layoutParams.gravity = this.g;
        } else {
            layoutParams.gravity = 17;
        }
        this.f6917b.setLayoutParams(layoutParams);
        this.f6917b.e();
        this.f6917b.c("javascript:window.mraid.util.stateChangeEvent('default');");
        if (!this.f6917b.adViewImpl.e() && !this.r) {
            this.f6917b.adViewImpl.getAdDispatcher().b();
        }
        if ((this.f6917b.getContextFromMutableContext() instanceof Activity) && (activity = (Activity) this.f6917b.getContextFromMutableContext()) != null) {
            activity.setRequestedOrientation(-1);
        }
        this.f6918c = false;
        this.d = false;
        this.s = null;
    }

    void a(ArrayList<Pair<String, String>> arrayList) {
        this.f6917b.setMRAIDUseCustomClose(Boolean.parseBoolean((String) arrayList.get(0).second));
    }

    void a(String str, boolean z) {
        String strReplaceFirst = str.replaceFirst("mraid://", "");
        String[] strArrSplit = strReplaceFirst.split("\\?");
        String strReplaceAll = strArrSplit[0].replaceAll(HXBridgeUtil.SPLIT_MARK, "");
        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
        if (strArrSplit.length > 1) {
            for (String str2 : strReplaceFirst.substring(strReplaceFirst.indexOf("?") + 1).split("&")) {
                String[] strArrSplit2 = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                if (strArrSplit2.length >= 2 && !o.a(strArrSplit2[1]) && !"undefined".equals(strArrSplit2[1])) {
                    arrayList.add(new Pair<>(strArrSplit2[0], strArrSplit2[1]));
                }
            }
        }
        if (strReplaceAll.equals("expand")) {
            if (z) {
                b(arrayList);
                return;
            }
            return;
        }
        if (strReplaceAll.equals("close")) {
            a();
            return;
        }
        if (strReplaceAll.equals("resize")) {
            if (z) {
                h(arrayList);
                return;
            }
            return;
        }
        if (strReplaceAll.equals("setOrientationProperties")) {
            g(arrayList);
            return;
        }
        if (this.i && strReplaceAll.equals("createCalendarEvent")) {
            if (z) {
                f(arrayList);
                return;
            }
            return;
        }
        if (strReplaceAll.equals("playVideo")) {
            if (z) {
                e(arrayList);
                return;
            }
            return;
        }
        if (this.h && strReplaceAll.equals("storePicture")) {
            if (z) {
                d(arrayList);
            }
        } else if (strReplaceAll.equals("open")) {
            if (z) {
                c(arrayList);
            }
        } else if (strReplaceAll.equals("setUseCustomClose")) {
            a(arrayList);
        } else {
            strReplaceAll.equals(cj.q);
        }
    }

    private AdActivity.b a(String str) {
        AdActivity.b bVar = AdActivity.b.none;
        if (str.equals("landscape")) {
            return AdActivity.b.landscape;
        }
        return str.equals("portrait") ? AdActivity.b.portrait : bVar;
    }

    void a(int i) {
        if (this.q != i) {
            this.q = i;
            f();
            g();
        }
    }

    public void a(Activity activity) {
        this.n = activity;
    }

    void a(ViewGroup viewGroup) {
        this.o = viewGroup;
    }
}
