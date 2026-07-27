package defpackage;

import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.core.view.ViewCompat;
import com.baidu.mapapi.map.WeightedLatLng;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class ak implements Cloneable {
    kt1 D;
    View t;
    View u;

    @ColorInt
    int v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ColorInt
    int f1304a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ColorInt
    int f1305b = ViewCompat.MEASURED_STATE_MASK;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1306c = ViewCompat.MEASURED_STATE_MASK;

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    float d = 0.0f;

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    float e = 0.0f;
    public boolean f = false;
    boolean g = false;
    public int h = 3;
    boolean i = false;
    boolean j = true;

    @ColorInt
    int k = ViewCompat.MEASURED_STATE_MASK;

    @ColorInt
    int l = ViewCompat.MEASURED_STATE_MASK;
    Map<View, Map<Integer, Integer>> m = new HashMap();

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    float n = 0.0f;

    @ColorInt
    int o = 0;

    @ColorInt
    int p = ViewCompat.MEASURED_STATE_MASK;

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    float q = 0.0f;
    int r = this.f1305b;
    public boolean s = false;
    boolean w = false;
    public boolean x = false;
    int y = 18;
    boolean z = true;
    boolean A = true;

    @Deprecated
    boolean B = false;
    boolean C = false;

    ak() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ak clone() {
        try {
            return (ak) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
