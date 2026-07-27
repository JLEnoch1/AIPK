package com.google.zxing.integration.android;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.journeyapps.barcodescanner.CaptureActivity;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final Collection<String> h = g("UPC_A", "UPC_E", "EAN_8", "EAN_13", "RSS_14");
    public static final Collection<String> i = g("UPC_A", "UPC_E", "EAN_8", "EAN_13", "RSS_14", "CODE_39", "CODE_93", "CODE_128", "ITF", "RSS_14", "RSS_EXPANDED");
    public static final Collection<String> j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f11834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Fragment f11835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.fragment.app.Fragment f11836c;
    private Collection<String> e;
    private Class<?> f;
    private final Map<String, Object> d = new HashMap(3);
    private int g = 49374;

    public a(Activity activity) {
        this.f11834a = activity;
    }

    private void b(Intent intent) {
        for (Map.Entry<String, Object> entry : this.d.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Integer) {
                intent.putExtra(key, (Integer) value);
            } else if (value instanceof Long) {
                intent.putExtra(key, (Long) value);
            } else if (value instanceof Boolean) {
                intent.putExtra(key, (Boolean) value);
            } else if (value instanceof Double) {
                intent.putExtra(key, (Double) value);
            } else if (value instanceof Float) {
                intent.putExtra(key, (Float) value);
            } else if (value instanceof Bundle) {
                intent.putExtra(key, (Bundle) value);
            } else if (value instanceof int[]) {
                intent.putExtra(key, (int[]) value);
            } else if (value instanceof long[]) {
                intent.putExtra(key, (long[]) value);
            } else if (value instanceof boolean[]) {
                intent.putExtra(key, (boolean[]) value);
            } else if (value instanceof double[]) {
                intent.putExtra(key, (double[]) value);
            } else if (value instanceof float[]) {
                intent.putExtra(key, (float[]) value);
            } else if (value instanceof String[]) {
                intent.putExtra(key, (String[]) value);
            } else {
                intent.putExtra(key, value.toString());
            }
        }
    }

    private static List<String> g(String... strArr) {
        return Collections.unmodifiableList(Arrays.asList(strArr));
    }

    public static b h(int i2, int i3, Intent intent) {
        if (i2 == 49374) {
            return i(i3, intent);
        }
        return null;
    }

    public static b i(int i2, Intent intent) {
        if (i2 != -1) {
            return new b(intent);
        }
        String stringExtra = intent.getStringExtra("SCAN_RESULT");
        String stringExtra2 = intent.getStringExtra("SCAN_RESULT_FORMAT");
        byte[] byteArrayExtra = intent.getByteArrayExtra("SCAN_RESULT_BYTES");
        int intExtra = intent.getIntExtra("SCAN_RESULT_ORIENTATION", Integer.MIN_VALUE);
        return new b(stringExtra, stringExtra2, byteArrayExtra, intExtra == Integer.MIN_VALUE ? null : Integer.valueOf(intExtra), intent.getStringExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL"), intent.getStringExtra("SCAN_RESULT_IMAGE_PATH"), intent);
    }

    public final a a(String str, Object obj) {
        this.d.put(str, obj);
        return this;
    }

    public Intent c() {
        Intent intent = new Intent(this.f11834a, d());
        intent.setAction("com.google.zxing.client.android.SCAN");
        if (this.e != null) {
            StringBuilder sb = new StringBuilder();
            for (String str : this.e) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                sb.append(str);
            }
            intent.putExtra("SCAN_FORMATS", sb.toString());
        }
        intent.addFlags(TTAdConstant.KEY_CLICK_AREA);
        intent.addFlags(524288);
        b(intent);
        return intent;
    }

    public Class<?> d() {
        if (this.f == null) {
            this.f = e();
        }
        return this.f;
    }

    protected Class<?> e() {
        return CaptureActivity.class;
    }

    public final void f() {
        startActivityForResult(c(), this.g);
    }

    public a j(boolean z) {
        a("BARCODE_IMAGE_ENABLED", Boolean.valueOf(z));
        return this;
    }

    public a k(boolean z) {
        a("BEEP_ENABLED", Boolean.valueOf(z));
        return this;
    }

    public a l(Class<?> cls) {
        this.f = cls;
        return this;
    }

    public a m(String... strArr) {
        this.e = Arrays.asList(strArr);
        return this;
    }

    public a n(boolean z) {
        a("SCAN_ORIENTATION_LOCKED", Boolean.valueOf(z));
        return this;
    }

    public final a o(String str) {
        if (str != null) {
            a("PROMPT_MESSAGE", str);
        }
        return this;
    }

    protected void startActivity(Intent intent) {
        Fragment fragment = this.f11835b;
        if (fragment != null) {
            fragment.startActivity(intent);
            return;
        }
        androidx.fragment.app.Fragment fragment2 = this.f11836c;
        if (fragment2 != null) {
            fragment2.startActivity(intent);
        } else {
            this.f11834a.startActivity(intent);
        }
    }

    protected void startActivityForResult(Intent intent, int i2) {
        Fragment fragment = this.f11835b;
        if (fragment != null) {
            fragment.startActivityForResult(intent, i2);
            return;
        }
        androidx.fragment.app.Fragment fragment2 = this.f11836c;
        if (fragment2 != null) {
            fragment2.startActivityForResult(intent, i2);
        } else {
            this.f11834a.startActivityForResult(intent, i2);
        }
    }
}
