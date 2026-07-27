package com.beizi.ad;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Display;
import android.view.Menu;
import android.view.WindowManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import com.beizi.ad.internal.h.x;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class AdActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6237a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Class f6238b = AdActivity.class;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f6239c;

    /* JADX INFO: renamed from: com.beizi.ad.AdActivity$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6241a;

        static {
            int[] iArr = new int[b.values().length];
            f6241a = iArr;
            try {
                iArr[b.none.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6241a[b.landscape.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6241a[b.portrait.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface a {
        void a();

        void b();

        void c();

        void d();

        void e();

        WebView f();
    }

    public enum b {
        portrait,
        landscape,
        none
    }

    public static Class a() {
        return f6238b;
    }

    public static void b(Activity activity) {
        activity.setRequestedOrientation(-1);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        a aVar = this.f6239c;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            String stringExtra = getIntent().getStringExtra("ACTIVITY_TYPE");
            boolean booleanExtra = getIntent().getBooleanExtra("ACTIVITY_CAN_JUMP", false);
            boolean booleanExtra2 = getIntent().getBooleanExtra("ACTIVITY_CAN_DOWNLOAD", false);
            String stringExtra2 = getIntent().getStringExtra("deeplinkUrl");
            int intExtra = getIntent().getIntExtra("webDeepLink", 0);
            if (TextUtils.isEmpty(stringExtra)) {
                finish();
            } else if ("INTERSTITIAL".equals(stringExtra)) {
                com.beizi.ad.internal.activity.b bVar = new com.beizi.ad.internal.activity.b(this);
                this.f6239c = bVar;
                bVar.a();
            } else if ("BROWSER".equals(stringExtra)) {
                com.beizi.ad.internal.activity.a aVar = new com.beizi.ad.internal.activity.a(this, booleanExtra, booleanExtra2, stringExtra2, intExtra);
                this.f6239c = aVar;
                aVar.a();
            } else if ("MRAID".equals(stringExtra)) {
                com.beizi.ad.internal.activity.c cVar = new com.beizi.ad.internal.activity.c(this);
                this.f6239c = cVar;
                cVar.a();
            } else if ("DOWNLOADBROWSER".equals(stringExtra)) {
                com.beizi.ad.internal.activity.a aVar2 = new com.beizi.ad.internal.activity.a(this, booleanExtra, booleanExtra2, stringExtra2, intExtra);
                this.f6239c = aVar2;
                aVar2.a();
                new Thread(new Runnable() { // from class: com.beizi.ad.AdActivity.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int i = 0;
                        while (i != 3) {
                            i++;
                            if (AdActivity.f6237a) {
                                AdActivity.f6237a = false;
                                AdActivity.this.finish();
                                i = 3;
                            }
                            SystemClock.sleep(500L);
                        }
                    }
                }).start();
            }
            CookieSyncManager.createInstance(this);
            CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
            if (cookieSyncManager != null) {
                cookieSyncManager.startSync();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        return false;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        a aVar = this.f6239c;
        if (aVar != null) {
            aVar.c();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        a aVar = this.f6239c;
        if (aVar != null) {
            x.c(aVar.f());
        }
        CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
        if (cookieSyncManager != null) {
            cookieSyncManager.stopSync();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        a aVar = this.f6239c;
        if (aVar != null) {
            x.b(aVar.f());
        }
        CookieSyncManager cookieSyncManager = CookieSyncManager.getInstance();
        if (cookieSyncManager != null) {
            cookieSyncManager.startSync();
        }
        super.onResume();
    }

    public static void a(Activity activity) {
        b(activity, activity.getResources().getConfiguration().orientation);
    }

    @TargetApi(9)
    private static void b(Activity activity, int i) {
        try {
            String strT = com.beizi.ad.internal.h.a.a().t();
            Locale locale = Locale.US;
            String upperCase = strT.toUpperCase(locale);
            boolean z = com.beizi.ad.internal.h.a.a().s().toUpperCase(locale).equals("AMAZON") && (upperCase.equals("KFTT") || upperCase.equals("KFJWI") || upperCase.equals("KFJWA"));
            Display defaultDisplay = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay();
            if (i == 1) {
                int rotation = defaultDisplay.getRotation();
                if (rotation != 1 && rotation != 2) {
                    activity.setRequestedOrientation(1);
                    return;
                }
                activity.setRequestedOrientation(9);
                return;
            }
            if (i == 2) {
                int rotation2 = defaultDisplay.getRotation();
                if (z) {
                    if (rotation2 != 0 && rotation2 != 1) {
                        activity.setRequestedOrientation(0);
                        return;
                    }
                    activity.setRequestedOrientation(8);
                    return;
                }
                if (rotation2 != 0 && rotation2 != 1) {
                    activity.setRequestedOrientation(8);
                    return;
                }
                activity.setRequestedOrientation(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void a(Activity activity, int i) {
        b(activity, i);
    }

    public static void a(Activity activity, b bVar) {
        int i = activity.getResources().getConfiguration().orientation;
        int i2 = AnonymousClass2.f6241a[bVar.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                i = 2;
            } else if (i2 == 3) {
                i = 1;
            }
            b(activity, i);
            return;
        }
        activity.setRequestedOrientation(-1);
    }
}
