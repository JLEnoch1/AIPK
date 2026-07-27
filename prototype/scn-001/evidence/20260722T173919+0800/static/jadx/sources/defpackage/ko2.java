package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.b;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.d;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.android.gms.internal.mlkit_common.zzai;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class ko2 {
    private static final zzai A;
    private static final zzai B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public static final Feature[] f23422a = new Feature[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final Feature f23423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public static final Feature f23424c;

    @NonNull
    public static final Feature d;

    @NonNull
    public static final Feature e;

    @NonNull
    public static final Feature f;

    @NonNull
    public static final Feature g;

    @NonNull
    public static final Feature h;

    @NonNull
    public static final Feature i;

    @NonNull
    public static final Feature j;

    @NonNull
    public static final Feature k;

    @NonNull
    public static final Feature l;

    @NonNull
    public static final Feature m;

    @NonNull
    public static final Feature n;

    @NonNull
    public static final Feature o;

    @NonNull
    public static final Feature p;

    @NonNull
    public static final Feature q;

    @NonNull
    public static final Feature r;

    @NonNull
    public static final Feature s;

    @NonNull
    public static final Feature t;

    @NonNull
    public static final Feature u;

    @NonNull
    public static final Feature v;

    @NonNull
    public static final Feature w;

    @NonNull
    public static final Feature x;

    @NonNull
    public static final Feature y;

    @NonNull
    public static final Feature z;

    static {
        Feature feature = new Feature("vision.barcode", 1L);
        f23423b = feature;
        Feature feature2 = new Feature("vision.custom.ica", 1L);
        f23424c = feature2;
        Feature feature3 = new Feature("vision.face", 1L);
        d = feature3;
        Feature feature4 = new Feature("vision.ica", 1L);
        e = feature4;
        Feature feature5 = new Feature("vision.ocr", 1L);
        f = feature5;
        g = new Feature("mlkit.ocr.chinese", 1L);
        h = new Feature("mlkit.ocr.common", 1L);
        i = new Feature("mlkit.ocr.devanagari", 1L);
        j = new Feature("mlkit.ocr.japanese", 1L);
        k = new Feature("mlkit.ocr.korean", 1L);
        Feature feature6 = new Feature("mlkit.langid", 1L);
        l = feature6;
        Feature feature7 = new Feature("mlkit.nlclassifier", 1L);
        m = feature7;
        Feature feature8 = new Feature("tflite_dynamite", 1L);
        n = feature8;
        Feature feature9 = new Feature("mlkit.barcode.ui", 1L);
        o = feature9;
        Feature feature10 = new Feature("mlkit.smartreply", 1L);
        p = feature10;
        q = new Feature("mlkit.image.caption", 1L);
        r = new Feature("mlkit.docscan.detect", 1L);
        s = new Feature("mlkit.docscan.crop", 1L);
        t = new Feature("mlkit.docscan.enhance", 1L);
        u = new Feature("mlkit.docscan.ui", 1L);
        v = new Feature("mlkit.docscan.stain", 1L);
        w = new Feature("mlkit.docscan.shadow", 1L);
        x = new Feature("mlkit.quality.aesthetic", 1L);
        y = new Feature("mlkit.quality.technical", 1L);
        z = new Feature("mlkit.segmentation.subject", 1L);
        d dVar = new d();
        dVar.a("barcode", feature);
        dVar.a("custom_ica", feature2);
        dVar.a("face", feature3);
        dVar.a("ica", feature4);
        dVar.a("ocr", feature5);
        dVar.a("langid", feature6);
        dVar.a("nlclassifier", feature7);
        dVar.a("tflite_dynamite", feature8);
        dVar.a("barcode_ui", feature9);
        dVar.a("smart_reply", feature10);
        A = dVar.b();
        d dVar2 = new d();
        dVar2.a("com.google.android.gms.vision.barcode", feature);
        dVar2.a("com.google.android.gms.vision.custom.ica", feature2);
        dVar2.a("com.google.android.gms.vision.face", feature3);
        dVar2.a("com.google.android.gms.vision.ica", feature4);
        dVar2.a("com.google.android.gms.vision.ocr", feature5);
        dVar2.a("com.google.android.gms.mlkit.langid", feature6);
        dVar2.a("com.google.android.gms.mlkit.nlclassifier", feature7);
        dVar2.a("com.google.android.gms.tflite_dynamite", feature8);
        dVar2.a("com.google.android.gms.mlkit_smartreply", feature10);
        B = dVar2.b();
    }

    @WorkerThread
    @Deprecated
    public static boolean a(@NonNull Context context, @NonNull List<String> list) {
        if (b.f().a(context) >= 221500000) {
            return b(context, f(B, list));
        }
        try {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                DynamiteModule.d(context, DynamiteModule.f10608b, it.next());
            }
            return true;
        } catch (DynamiteModule.LoadingException unused) {
            return false;
        }
    }

    @WorkerThread
    public static boolean b(@NonNull Context context, @NonNull final Feature[] featureArr) {
        try {
            return ((ModuleAvailabilityResponse) vs3.a(ub2.a(context).b(new jo2() { // from class: mn6
                @Override // defpackage.jo2
                public final Feature[] h() {
                    Feature[] featureArr2 = ko2.f23422a;
                    return featureArr;
                }
            }).d(new lm2() { // from class: so6
                @Override // defpackage.lm2
                public final void onFailure(Exception exc) {
                    Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
                }
            }))).q();
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e2);
            return false;
        }
    }

    @Deprecated
    public static void c(@NonNull Context context, @NonNull String str) {
        d(context, zzaf.zzh(str));
    }

    @Deprecated
    public static void d(@NonNull Context context, @NonNull List<String> list) {
        if (b.f().a(context) >= 221500000) {
            e(context, f(A, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void e(@NonNull Context context, @NonNull final Feature[] featureArr) {
        ub2.a(context).c(wb2.d().a(new jo2() { // from class: uk6
            @Override // defpackage.jo2
            public final Feature[] h() {
                Feature[] featureArr2 = ko2.f23422a;
                return featureArr;
            }
        }).b()).d(new lm2() { // from class: dm6
            @Override // defpackage.lm2
            public final void onFailure(Exception exc) {
                Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
            }
        });
    }

    private static Feature[] f(Map map, List list) {
        Feature[] featureArr = new Feature[list.size()];
        for (int i2 = 0; i2 < list.size(); i2++) {
            featureArr[i2] = (Feature) mz2.k((Feature) map.get(list.get(i2)));
        }
        return featureArr;
    }
}
