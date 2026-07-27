package com.luck.picture.lib.compress;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.entity.LocalMedia;
import defpackage.c90;
import defpackage.im2;
import defpackage.jq3;
import defpackage.jv2;
import defpackage.l8;
import defpackage.md3;
import defpackage.ml1;
import defpackage.ol1;
import defpackage.u10;
import defpackage.wm2;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f13101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f13102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13103c;
    private boolean d;
    private int e;
    private im2 f;
    private List<ol1> g;
    private List<String> h;
    private List<LocalMedia> i;
    private int j;
    private int k;
    private Handler l;
    private int m;

    /* JADX INFO: renamed from: com.luck.picture.lib.compress.b$b, reason: collision with other inner class name */
    public static class C0496b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f13104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f13105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f13106c;
        private boolean d;
        private boolean e;
        private int f;
        private im2 h;
        private int l;
        private int g = 100;
        private List<String> j = new ArrayList();
        private List<LocalMedia> k = new ArrayList();
        private List<ol1> i = new ArrayList();

        /* JADX INFO: renamed from: com.luck.picture.lib.compress.b$b$a */
        class a extends ml1 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ LocalMedia f13107b;

            a(LocalMedia localMedia) {
                this.f13107b = localMedia;
            }

            @Override // defpackage.ol1
            public LocalMedia a() {
                return this.f13107b;
            }

            @Override // defpackage.ml1
            public InputStream b() throws IOException {
                if (jv2.e(this.f13107b.o()) && !this.f13107b.w()) {
                    return !TextUtils.isEmpty(this.f13107b.a()) ? new FileInputStream(this.f13107b.a()) : C0496b.this.f13104a.getContentResolver().openInputStream(Uri.parse(this.f13107b.o()));
                }
                if (jv2.h(this.f13107b.o())) {
                    return null;
                }
                return new FileInputStream(this.f13107b.w() ? this.f13107b.d() : this.f13107b.o());
            }

            @Override // defpackage.ol1
            public String getPath() {
                return this.f13107b.w() ? this.f13107b.d() : TextUtils.isEmpty(this.f13107b.a()) ? this.f13107b.o() : this.f13107b.a();
            }
        }

        C0496b(Context context) {
            this.f13104a = context;
        }

        static /* synthetic */ wm2 j(C0496b c0496b) {
            c0496b.getClass();
            return null;
        }

        static /* synthetic */ u10 n(C0496b c0496b) {
            c0496b.getClass();
            return null;
        }

        private b o() {
            return new b(this);
        }

        private C0496b t(LocalMedia localMedia) {
            this.i.add(new a(localMedia));
            return this;
        }

        public List<File> p() throws Exception {
            return o().f(this.f13104a);
        }

        public C0496b q(int i) {
            this.g = i;
            return this;
        }

        public C0496b r(boolean z) {
            this.e = z;
            return this;
        }

        public void s() {
            o().k(this.f13104a);
        }

        public <T> C0496b u(List<LocalMedia> list) {
            this.k = list;
            this.l = list.size();
            Iterator<LocalMedia> it = list.iterator();
            while (it.hasNext()) {
                t(it.next());
            }
            return this;
        }

        public C0496b v(im2 im2Var) {
            this.h = im2Var;
            return this;
        }

        public C0496b w(int i) {
            this.f = i;
            return this;
        }

        public C0496b x(boolean z) {
            this.d = z;
            return this;
        }

        public C0496b y(String str) {
            this.f13106c = str;
            return this;
        }

        public C0496b z(String str) {
            this.f13105b = str;
            return this;
        }
    }

    private File d(Context context, ol1 ol1Var) throws Exception {
        try {
            return e(context, ol1Var);
        } finally {
            ol1Var.close();
        }
    }

    private File e(Context context, ol1 ol1Var) throws Exception {
        String str;
        LocalMedia localMediaA = ol1Var.a();
        String strQ = (!localMediaA.w() || TextUtils.isEmpty(localMediaA.d())) ? localMediaA.q() : localMediaA.d();
        Checker checker = Checker.SINGLE;
        String strExtSuffix = checker.extSuffix(localMediaA.i());
        if (TextUtils.isEmpty(strExtSuffix)) {
            strExtSuffix = checker.extSuffix(ol1Var);
        }
        File fileH = h(context, ol1Var, strExtSuffix);
        if (TextUtils.isEmpty(this.f13102b)) {
            str = "";
        } else {
            String strD = (this.d || this.m == 1) ? this.f13102b : jq3.d(this.f13102b);
            str = strD;
            fileH = i(context, strD);
        }
        if (fileH.exists()) {
            return fileH;
        }
        if (!checker.extSuffix(ol1Var).startsWith(".gif")) {
            return checker.needCompressToLocalMedia(this.e, strQ) ? new com.luck.picture.lib.compress.a(ol1Var, fileH, this.f13103c, this.k).a() : new File(strQ);
        }
        if (!md3.a()) {
            return new File(strQ);
        }
        String strD2 = localMediaA.w() ? localMediaA.d() : l8.a(context, ol1Var.getPath(), localMediaA.t(), localMediaA.f(), localMediaA.i(), str);
        if (strD2 != null) {
            return new File(strD2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<File> f(Context context) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator<ol1> it = this.g.iterator();
        while (it.hasNext()) {
            ol1 next = it.next();
            if (next.a() != null) {
                if (next.open() == null) {
                    arrayList.add(new File(next.a().o()));
                } else if (!next.a().v() || TextUtils.isEmpty(next.a().c())) {
                    arrayList.add(jv2.j(next.a().i()) ? new File(next.a().o()) : d(context, next));
                } else {
                    arrayList.add(!next.a().w() && new File(next.a().c()).exists() ? new File(next.a().c()) : d(context, next));
                }
                it.remove();
            }
        }
        return arrayList;
    }

    private static File g(Context context) {
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        if (externalFilesDir == null) {
            if (Log.isLoggable("Luban", 6)) {
                Log.e("Luban", "default disk cache dir is null");
            }
            return null;
        }
        if (externalFilesDir.mkdirs() || (externalFilesDir.exists() && externalFilesDir.isDirectory())) {
            return externalFilesDir;
        }
        return null;
    }

    private File h(Context context, ol1 ol1Var, String str) {
        String string;
        File fileG;
        if (TextUtils.isEmpty(this.f13101a) && (fileG = g(context)) != null) {
            this.f13101a = fileG.getAbsolutePath();
        }
        try {
            LocalMedia localMediaA = ol1Var.a();
            String strA = jq3.a(localMediaA.o(), localMediaA.t(), localMediaA.f());
            if (TextUtils.isEmpty(strA) || localMediaA.w()) {
                StringBuilder sb = new StringBuilder();
                sb.append(this.f13101a);
                sb.append(HXBridgeUtil.SPLIT_MARK);
                sb.append(c90.d("IMG_CMP_"));
                if (TextUtils.isEmpty(str)) {
                    str = ".jpg";
                }
                sb.append(str);
                string = sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f13101a);
                sb2.append("/IMG_CMP_");
                sb2.append(strA);
                if (TextUtils.isEmpty(str)) {
                    str = ".jpg";
                }
                sb2.append(str);
                string = sb2.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
            string = "";
        }
        return new File(string);
    }

    private File i(Context context, String str) {
        if (TextUtils.isEmpty(this.f13101a)) {
            this.f13101a = g(context).getAbsolutePath();
        }
        return new File(this.f13101a + HXBridgeUtil.SPLIT_MARK + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ol1 ol1Var, Context context) {
        String path;
        try {
            boolean z = true;
            this.j++;
            Handler handler = this.l;
            handler.sendMessage(handler.obtainMessage(1));
            if (ol1Var.open() == null || ol1Var.a() == null) {
                path = ol1Var.getPath();
            } else if (!ol1Var.a().v() || TextUtils.isEmpty(ol1Var.a().c())) {
                path = (jv2.j(ol1Var.a().i()) ? new File(ol1Var.getPath()) : d(context, ol1Var)).getAbsolutePath();
            } else {
                path = (!ol1Var.a().w() && new File(ol1Var.a().c()).exists() ? new File(ol1Var.a().c()) : d(context, ol1Var)).getAbsolutePath();
            }
            List<LocalMedia> list = this.i;
            if (list == null || list.size() <= 0) {
                Handler handler2 = this.l;
                handler2.sendMessage(handler2.obtainMessage(2, new IOException()));
                return;
            }
            LocalMedia localMedia = this.i.get(this.j);
            boolean zH = jv2.h(path);
            boolean zJ = jv2.j(localMedia.i());
            localMedia.D((zH || zJ) ? false : true);
            if (zH || zJ) {
                path = null;
            }
            localMedia.C(path);
            localMedia.y(md3.a() ? localMedia.c() : null);
            if (this.j != this.i.size() - 1) {
                z = false;
            }
            if (z) {
                Handler handler3 = this.l;
                handler3.sendMessage(handler3.obtainMessage(0, this.i));
            }
        } catch (Exception e) {
            Handler handler4 = this.l;
            handler4.sendMessage(handler4.obtainMessage(2, e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(final Context context) {
        List<ol1> list = this.g;
        if (list == null || this.h == null || (list.size() == 0 && this.f != null)) {
            this.f.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<ol1> it = this.g.iterator();
        this.j = -1;
        while (it.hasNext()) {
            final ol1 next = it.next();
            AsyncTask.SERIAL_EXECUTOR.execute(new Runnable() { // from class: l02
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23771a.j(next, context);
                }
            });
            it.remove();
        }
    }

    public static C0496b l(Context context) {
        return new C0496b(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        im2 im2Var = this.f;
        if (im2Var == null) {
            return false;
        }
        int i = message.what;
        if (i == 0) {
            im2Var.a((List) message.obj);
        } else if (i == 1) {
            im2Var.onStart();
        } else if (i == 2) {
            im2Var.onError((Throwable) message.obj);
        }
        return false;
    }

    private b(C0496b c0496b) {
        this.j = -1;
        this.h = c0496b.j;
        this.i = c0496b.k;
        this.m = c0496b.l;
        this.f13101a = c0496b.f13105b;
        this.f13102b = c0496b.f13106c;
        C0496b.j(c0496b);
        this.g = c0496b.i;
        this.f = c0496b.h;
        this.e = c0496b.g;
        C0496b.n(c0496b);
        this.k = c0496b.f;
        this.f13103c = c0496b.d;
        this.d = c0496b.e;
        this.l = new Handler(Looper.getMainLooper(), this);
    }
}
