package com.luck.picture.lib.widget.longimage;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.f00;
import defpackage.mi1;
import defpackage.nm3;
import defpackage.om3;
import defpackage.yj1;
import defpackage.z90;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class SubsamplingScaleImageView extends View {
    private static final String D0 = "SubsamplingScaleImageView";
    private static final List<Integer> E0 = Arrays.asList(0, 90, 180, 270, -1);
    private static final List<Integer> F0 = Arrays.asList(1, 2, 3);
    private static final List<Integer> G0 = Arrays.asList(2, 1);
    private static final List<Integer> H0 = Arrays.asList(1, 2, 3);
    private static final List<Integer> I0 = Arrays.asList(2, 1, 3);
    public static int J0 = Integer.MAX_VALUE;
    private PointF A;
    private float[] A0;
    private Float B;
    private float[] B0;
    private PointF C;
    private float C0;
    private PointF D;
    private int E;
    private int F;
    private int G;
    private Rect H;
    private Rect I;
    private boolean J;
    private boolean K;
    private boolean L;
    private int M;
    private GestureDetector N;
    private yj1 O;
    private final Object P;
    private z90<? extends mi1> Q;
    private z90<? extends yj1> R;
    private PointF S;
    private float T;
    private final float U;
    private float V;
    private boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bitmap f13153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13155c;
    private Uri d;
    private int e;
    private Map<Integer, List<j>> f;
    private boolean g;
    private int h;
    private float i;
    private float j;
    private int k;
    private PointF k0;
    private int l;
    private int m;
    private int n;
    private PointF n0;
    private int o;
    private PointF o0;
    private boolean p;
    private c p0;
    private boolean q;
    private boolean q0;
    private boolean r;
    private boolean r0;
    private boolean s;
    private View.OnLongClickListener s0;
    private float t;
    private Handler t0;
    private int u;
    private Paint u0;
    private int v;
    private Paint v0;
    private float w;
    private Paint w0;
    private float x;
    private i x0;
    private PointF y;
    private Matrix y0;
    private PointF z;
    private RectF z0;

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what == 1 && SubsamplingScaleImageView.this.s0 != null) {
                SubsamplingScaleImageView.this.M = 0;
                SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                SubsamplingScaleImageView.super.setOnLongClickListener(subsamplingScaleImageView.s0);
                SubsamplingScaleImageView.this.performLongClick();
                SubsamplingScaleImageView.super.setOnLongClickListener(null);
            }
            return true;
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f13157a;

        b(Context context) {
            this.f13157a = context;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (!SubsamplingScaleImageView.this.r || !SubsamplingScaleImageView.this.q0 || SubsamplingScaleImageView.this.y == null) {
                return super.onDoubleTapEvent(motionEvent);
            }
            SubsamplingScaleImageView.this.setGestureDetector(this.f13157a);
            if (!SubsamplingScaleImageView.this.s) {
                SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                subsamplingScaleImageView.W(subsamplingScaleImageView.P0(new PointF(motionEvent.getX(), motionEvent.getY())), new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
            SubsamplingScaleImageView.this.S = new PointF(motionEvent.getX(), motionEvent.getY());
            SubsamplingScaleImageView.this.z = new PointF(SubsamplingScaleImageView.this.y.x, SubsamplingScaleImageView.this.y.y);
            SubsamplingScaleImageView subsamplingScaleImageView2 = SubsamplingScaleImageView.this;
            subsamplingScaleImageView2.x = subsamplingScaleImageView2.w;
            SubsamplingScaleImageView.this.L = true;
            SubsamplingScaleImageView.this.J = true;
            SubsamplingScaleImageView.this.V = -1.0f;
            SubsamplingScaleImageView subsamplingScaleImageView3 = SubsamplingScaleImageView.this;
            subsamplingScaleImageView3.n0 = subsamplingScaleImageView3.P0(subsamplingScaleImageView3.S);
            SubsamplingScaleImageView.this.o0 = new PointF(motionEvent.getX(), motionEvent.getY());
            SubsamplingScaleImageView.this.k0 = new PointF(SubsamplingScaleImageView.this.n0.x, SubsamplingScaleImageView.this.n0.y);
            SubsamplingScaleImageView.this.W = false;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (!SubsamplingScaleImageView.this.q || !SubsamplingScaleImageView.this.q0 || SubsamplingScaleImageView.this.y == null || motionEvent == null || motionEvent2 == null || ((Math.abs(motionEvent.getX() - motionEvent2.getX()) <= 50.0f && Math.abs(motionEvent.getY() - motionEvent2.getY()) <= 50.0f) || ((Math.abs(f) <= 500.0f && Math.abs(f2) <= 500.0f) || SubsamplingScaleImageView.this.J))) {
                return super.onFling(motionEvent, motionEvent2, f, f2);
            }
            PointF pointF = new PointF(SubsamplingScaleImageView.this.y.x + (f * 0.25f), SubsamplingScaleImageView.this.y.y + (f2 * 0.25f));
            new d(SubsamplingScaleImageView.this, new PointF(((SubsamplingScaleImageView.this.getWidth() / 2) - pointF.x) / SubsamplingScaleImageView.this.w, ((SubsamplingScaleImageView.this.getHeight() / 2) - pointF.y) / SubsamplingScaleImageView.this.w), (a) null).e(1).h(false).g(3).c();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            SubsamplingScaleImageView.this.performClick();
            return true;
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f13162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final PointF f13163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PointF f13164c;
        private long d;
        private int e;
        private int f;
        private boolean g;
        private boolean h;

        /* synthetic */ d(SubsamplingScaleImageView subsamplingScaleImageView, float f, PointF pointF, PointF pointF2, a aVar) {
            this(f, pointF, pointF2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public d g(int i) {
            this.f = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public d h(boolean z) {
            this.h = z;
            return this;
        }

        public void c() {
            PointF pointFK0;
            if (SubsamplingScaleImageView.this.p0 != null) {
                c.c(SubsamplingScaleImageView.this.p0);
            }
            int paddingLeft = SubsamplingScaleImageView.this.getPaddingLeft() + (((SubsamplingScaleImageView.this.getWidth() - SubsamplingScaleImageView.this.getPaddingRight()) - SubsamplingScaleImageView.this.getPaddingLeft()) / 2);
            int paddingTop = SubsamplingScaleImageView.this.getPaddingTop() + (((SubsamplingScaleImageView.this.getHeight() - SubsamplingScaleImageView.this.getPaddingBottom()) - SubsamplingScaleImageView.this.getPaddingTop()) / 2);
            float fL0 = SubsamplingScaleImageView.this.l0(this.f13162a);
            if (this.h) {
                SubsamplingScaleImageView subsamplingScaleImageView = SubsamplingScaleImageView.this;
                PointF pointF = this.f13163b;
                pointFK0 = subsamplingScaleImageView.k0(pointF.x, pointF.y, fL0, new PointF());
            } else {
                pointFK0 = this.f13163b;
            }
            a aVar = null;
            SubsamplingScaleImageView.this.p0 = new c(aVar);
            SubsamplingScaleImageView.this.p0.f13159a = SubsamplingScaleImageView.this.w;
            SubsamplingScaleImageView.this.p0.f13160b = fL0;
            SubsamplingScaleImageView.this.p0.l = System.currentTimeMillis();
            SubsamplingScaleImageView.this.p0.e = pointFK0;
            SubsamplingScaleImageView.this.p0.f13161c = SubsamplingScaleImageView.this.getCenter();
            SubsamplingScaleImageView.this.p0.d = pointFK0;
            SubsamplingScaleImageView.this.p0.f = SubsamplingScaleImageView.this.H0(pointFK0);
            SubsamplingScaleImageView.this.p0.g = new PointF(paddingLeft, paddingTop);
            SubsamplingScaleImageView.this.p0.h = this.d;
            SubsamplingScaleImageView.this.p0.i = this.g;
            SubsamplingScaleImageView.this.p0.j = this.e;
            SubsamplingScaleImageView.this.p0.k = this.f;
            SubsamplingScaleImageView.this.p0.l = System.currentTimeMillis();
            c.d(SubsamplingScaleImageView.this.p0, null);
            PointF pointF2 = this.f13164c;
            if (pointF2 != null) {
                float f = pointF2.x - (SubsamplingScaleImageView.this.p0.f13161c.x * fL0);
                float f2 = this.f13164c.y - (SubsamplingScaleImageView.this.p0.f13161c.y * fL0);
                i iVar = new i(fL0, new PointF(f, f2), aVar);
                SubsamplingScaleImageView.this.d0(true, iVar);
                SubsamplingScaleImageView.this.p0.g = new PointF(this.f13164c.x + (iVar.f13169b.x - f), this.f13164c.y + (iVar.f13169b.y - f2));
            }
            SubsamplingScaleImageView.this.invalidate();
        }

        public d d(long j) {
            this.d = j;
            return this;
        }

        public d e(int i) {
            if (SubsamplingScaleImageView.G0.contains(Integer.valueOf(i))) {
                this.e = i;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + i);
        }

        public d f(boolean z) {
            this.g = z;
            return this;
        }

        /* synthetic */ d(SubsamplingScaleImageView subsamplingScaleImageView, float f, PointF pointF, a aVar) {
            this(f, pointF);
        }

        /* synthetic */ d(SubsamplingScaleImageView subsamplingScaleImageView, PointF pointF, a aVar) {
            this(pointF);
        }

        private d(PointF pointF) {
            this.d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.f13162a = SubsamplingScaleImageView.this.w;
            this.f13163b = pointF;
            this.f13164c = null;
        }

        private d(float f, PointF pointF) {
            this.d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.f13162a = f;
            this.f13163b = pointF;
            this.f13164c = null;
        }

        private d(float f, PointF pointF, PointF pointF2) {
            this.d = 500L;
            this.e = 2;
            this.f = 1;
            this.g = true;
            this.h = true;
            this.f13162a = f;
            this.f13163b = pointF;
            this.f13164c = pointF2;
        }
    }

    private static class e extends AsyncTask<Void, Void, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<SubsamplingScaleImageView> f13165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference<Context> f13166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference<z90<? extends mi1>> f13167c;
        private final Uri d;
        private final boolean e;
        private Bitmap f;
        private Exception g;

        e(SubsamplingScaleImageView subsamplingScaleImageView, Context context, z90<? extends mi1> z90Var, Uri uri, boolean z) {
            this.f13165a = new WeakReference<>(subsamplingScaleImageView);
            this.f13166b = new WeakReference<>(context);
            this.f13167c = new WeakReference<>(z90Var);
            this.d = uri;
            this.e = z;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(Void... voidArr) {
            try {
                String string = this.d.toString();
                Context context = this.f13166b.get();
                z90<? extends mi1> z90Var = this.f13167c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.f13165a.get();
                if (context == null || z90Var == null || subsamplingScaleImageView == null) {
                    return null;
                }
                subsamplingScaleImageView.U("BitmapLoadTask.doInBackground", new Object[0]);
                this.f = z90Var.a().a(context, this.d);
                return Integer.valueOf(subsamplingScaleImageView.e0(context, string));
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageView.D0, "Failed to load bitmap", e);
                this.g = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageView.D0, "Failed to load bitmap - OutOfMemoryError", e2);
                this.g = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Integer num) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.f13165a.get();
            if (subsamplingScaleImageView != null) {
                Bitmap bitmap = this.f;
                if (bitmap == null || num == null) {
                    if (this.g != null) {
                        SubsamplingScaleImageView.z(subsamplingScaleImageView);
                    }
                } else if (this.e) {
                    subsamplingScaleImageView.p0(bitmap);
                } else {
                    subsamplingScaleImageView.o0(bitmap, num.intValue(), false);
                }
            }
        }
    }

    public interface f {
    }

    public interface g {
    }

    public interface h {
    }

    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f13168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PointF f13169b;

        /* synthetic */ i(float f, PointF pointF, a aVar) {
            this(f, pointF);
        }

        private i(float f, PointF pointF) {
            this.f13168a = f;
            this.f13169b = pointF;
        }
    }

    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f13170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f13171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap f13172c;
        private boolean d;
        private boolean e;
        private Rect f;
        private Rect g;

        private j() {
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    private static class k extends AsyncTask<Void, Void, Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<SubsamplingScaleImageView> f13173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference<yj1> f13174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference<j> f13175c;
        private Exception d;

        k(SubsamplingScaleImageView subsamplingScaleImageView, yj1 yj1Var, j jVar) {
            this.f13173a = new WeakReference<>(subsamplingScaleImageView);
            this.f13174b = new WeakReference<>(yj1Var);
            this.f13175c = new WeakReference<>(jVar);
            jVar.d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) {
            Bitmap bitmapC;
            try {
                SubsamplingScaleImageView subsamplingScaleImageView = this.f13173a.get();
                yj1 yj1Var = this.f13174b.get();
                j jVar = this.f13175c.get();
                if (yj1Var == null || jVar == null || subsamplingScaleImageView == null || !yj1Var.isReady() || !jVar.e) {
                    if (jVar == null) {
                        return null;
                    }
                    jVar.d = false;
                    return null;
                }
                subsamplingScaleImageView.U("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", jVar.f13170a, Integer.valueOf(jVar.f13171b));
                synchronized (subsamplingScaleImageView.P) {
                    subsamplingScaleImageView.b0(jVar.f13170a, jVar.g);
                    if (subsamplingScaleImageView.H != null) {
                        jVar.g.offset(subsamplingScaleImageView.H.left, subsamplingScaleImageView.H.top);
                    }
                    bitmapC = yj1Var.c(jVar.g, jVar.f13171b);
                }
                return bitmapC;
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageView.D0, "Failed to decode tile", e);
                this.d = e;
                return null;
            } catch (OutOfMemoryError e2) {
                Log.e(SubsamplingScaleImageView.D0, "Failed to decode tile - OutOfMemoryError", e2);
                this.d = new RuntimeException(e2);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.f13173a.get();
            j jVar = this.f13175c.get();
            if (subsamplingScaleImageView == null || jVar == null) {
                return;
            }
            if (bitmap != null) {
                jVar.f13172c = bitmap;
                jVar.d = false;
                subsamplingScaleImageView.r0();
            } else if (this.d != null) {
                SubsamplingScaleImageView.z(subsamplingScaleImageView);
            }
        }
    }

    private static class l extends AsyncTask<Void, Void, int[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<SubsamplingScaleImageView> f13176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference<Context> f13177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final WeakReference<z90<? extends yj1>> f13178c;
        private final Uri d;
        private yj1 e;
        private Exception f;

        l(SubsamplingScaleImageView subsamplingScaleImageView, Context context, z90<? extends yj1> z90Var, Uri uri) {
            this.f13176a = new WeakReference<>(subsamplingScaleImageView);
            this.f13177b = new WeakReference<>(context);
            this.f13178c = new WeakReference<>(z90Var);
            this.d = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int[] doInBackground(Void... voidArr) {
            try {
                String string = this.d.toString();
                Context context = this.f13177b.get();
                z90<? extends yj1> z90Var = this.f13178c.get();
                SubsamplingScaleImageView subsamplingScaleImageView = this.f13176a.get();
                if (context == null || z90Var == null || subsamplingScaleImageView == null) {
                    return null;
                }
                subsamplingScaleImageView.U("TilesInitTask.doInBackground", new Object[0]);
                yj1 yj1VarA = z90Var.a();
                this.e = yj1VarA;
                Point pointB = yj1VarA.b(context, this.d);
                int iWidth = pointB.x;
                int iHeight = pointB.y;
                int iE0 = subsamplingScaleImageView.e0(context, string);
                if (subsamplingScaleImageView.H != null) {
                    iWidth = subsamplingScaleImageView.H.width();
                    iHeight = subsamplingScaleImageView.H.height();
                }
                return new int[]{iWidth, iHeight, iE0};
            } catch (Exception e) {
                Log.e(SubsamplingScaleImageView.D0, "Failed to initialise bitmap decoder", e);
                this.f = e;
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(int[] iArr) {
            SubsamplingScaleImageView subsamplingScaleImageView = this.f13176a.get();
            if (subsamplingScaleImageView != null) {
                yj1 yj1Var = this.e;
                if (yj1Var != null && iArr != null && iArr.length == 3) {
                    subsamplingScaleImageView.s0(yj1Var, iArr[0], iArr[1], iArr[2]);
                } else if (this.f != null) {
                    SubsamplingScaleImageView.z(subsamplingScaleImageView);
                }
            }
        }
    }

    public SubsamplingScaleImageView(Context context, AttributeSet attributeSet) {
        int resourceId;
        String string;
        super(context, attributeSet);
        this.h = 0;
        this.i = 2.0f;
        this.j = m0();
        this.k = -1;
        this.l = 1;
        this.m = 1;
        int i2 = J0;
        this.n = i2;
        this.o = i2;
        this.q = true;
        this.r = true;
        this.s = true;
        this.t = 1.0f;
        this.u = 1;
        this.v = 500;
        this.P = new Object();
        this.Q = new f00(nm3.class);
        this.R = new f00(om3.class);
        this.A0 = new float[8];
        this.B0 = new float[8];
        this.C0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setGestureDetector(context);
        this.t0 = new Handler(new a());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.PictureLongScaleImageView);
            int i3 = R.styleable.PictureLongScaleImageView_assetName;
            if (typedArrayObtainStyledAttributes.hasValue(i3) && (string = typedArrayObtainStyledAttributes.getString(i3)) != null && string.length() > 0) {
                setImage(com.luck.picture.lib.widget.longimage.a.a(string).m());
            }
            int i4 = R.styleable.PictureLongScaleImageView_src;
            if (typedArrayObtainStyledAttributes.hasValue(i4) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i4, 0)) > 0) {
                setImage(com.luck.picture.lib.widget.longimage.a.k(resourceId).m());
            }
            int i5 = R.styleable.PictureLongScaleImageView_panEnabled;
            if (typedArrayObtainStyledAttributes.hasValue(i5)) {
                setPanEnabled(typedArrayObtainStyledAttributes.getBoolean(i5, true));
            }
            int i6 = R.styleable.PictureLongScaleImageView_zoomEnabled;
            if (typedArrayObtainStyledAttributes.hasValue(i6)) {
                setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(i6, true));
            }
            int i7 = R.styleable.PictureLongScaleImageView_quickScaleEnabled;
            if (typedArrayObtainStyledAttributes.hasValue(i7)) {
                setQuickScaleEnabled(typedArrayObtainStyledAttributes.getBoolean(i7, true));
            }
            int i8 = R.styleable.PictureLongScaleImageView_tileBackgroundColor;
            if (typedArrayObtainStyledAttributes.hasValue(i8)) {
                setTileBackgroundColor(typedArrayObtainStyledAttributes.getColor(i8, Color.argb(0, 0, 0, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.U = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    private int A0() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.F : this.E;
    }

    private void B0(float f2, PointF pointF, int i2) {
    }

    private void E0(float[] fArr, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        fArr[0] = f2;
        fArr[1] = f3;
        fArr[2] = f4;
        fArr[3] = f5;
        fArr[4] = f6;
        fArr[5] = f7;
        fArr[6] = f8;
        fArr[7] = f9;
    }

    private Rect I0(Rect rect, Rect rect2) {
        rect2.set((int) J0(rect.left), (int) K0(rect.top), (int) J0(rect.right), (int) K0(rect.bottom));
        return rect2;
    }

    private float J0(float f2) {
        PointF pointF = this.y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 * this.w) + pointF.x;
    }

    private float K0(float f2) {
        PointF pointF = this.y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 * this.w) + pointF.y;
    }

    private boolean L0(j jVar) {
        return Q0(0.0f) <= ((float) jVar.f13170a.right) && ((float) jVar.f13170a.left) <= Q0((float) getWidth()) && R0(0.0f) <= ((float) jVar.f13170a.bottom) && ((float) jVar.f13170a.top) <= R0((float) getHeight());
    }

    private PointF M0(float f2, float f3, float f4) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.x0 == null) {
            this.x0 = new i(0.0f, new PointF(0.0f, 0.0f), null);
        }
        this.x0.f13168a = f4;
        this.x0.f13169b.set(paddingLeft - (f2 * f4), paddingTop - (f3 * f4));
        d0(true, this.x0);
        return this.x0.f13169b;
    }

    private int Q(float f2) {
        int iRound;
        if (this.k > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            f2 *= this.k / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int iA0 = (int) (A0() * f2);
        int iZ0 = (int) (z0() * f2);
        if (iA0 == 0 || iZ0 == 0) {
            return 32;
        }
        int i2 = 1;
        if (z0() > iZ0 || A0() > iA0) {
            iRound = Math.round(z0() / iZ0);
            int iRound2 = Math.round(A0() / iA0);
            if (iRound >= iRound2) {
                iRound = iRound2;
            }
        } else {
            iRound = 1;
        }
        while (true) {
            int i3 = i2 * 2;
            if (i3 >= iRound) {
                return i2;
            }
            i2 = i3;
        }
    }

    private float Q0(float f2) {
        PointF pointF = this.y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 - pointF.x) / this.w;
    }

    private boolean R() {
        boolean zI0 = i0();
        if (!this.r0 && zI0) {
            u0();
            this.r0 = true;
            n0();
        }
        return zI0;
    }

    private float R0(float f2) {
        PointF pointF = this.y;
        if (pointF == null) {
            return Float.NaN;
        }
        return (f2 - pointF.y) / this.w;
    }

    private boolean S() {
        boolean z = getWidth() > 0 && getHeight() > 0 && this.E > 0 && this.F > 0 && (this.f13153a != null || i0());
        if (!this.q0 && z) {
            u0();
            this.q0 = true;
            q0();
        }
        return z;
    }

    private void T() {
        if (this.u0 == null) {
            Paint paint = new Paint();
            this.u0 = paint;
            paint.setAntiAlias(true);
            this.u0.setFilterBitmap(true);
            this.u0.setDither(true);
        }
        if (this.v0 == null && this.g) {
            Paint paint2 = new Paint();
            this.v0 = paint2;
            paint2.setTextSize(18.0f);
            this.v0.setColor(-65281);
            this.v0.setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void U(String str, Object... objArr) {
        if (this.g) {
            Log.d(D0, String.format(str, objArr));
        }
    }

    private float V(float f2, float f3, float f4, float f5) {
        float f6 = f2 - f3;
        float f7 = f4 - f5;
        return (float) Math.sqrt((f6 * f6) + (f7 * f7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W(PointF pointF, PointF pointF2) {
        if (!this.q) {
            PointF pointF3 = this.D;
            if (pointF3 != null) {
                pointF.x = pointF3.x;
                pointF.y = pointF3.y;
            } else {
                pointF.x = A0() / 2;
                pointF.y = z0() / 2;
            }
        }
        float fMin = Math.min(this.i, this.t);
        boolean z = ((double) this.w) <= ((double) fMin) * 0.9d;
        if (!z) {
            fMin = m0();
        }
        float f2 = fMin;
        int i2 = this.u;
        if (i2 == 3) {
            F0(f2, pointF);
        } else if (i2 == 2 || !z || !this.q) {
            new d(this, f2, pointF, (a) null).f(false).d(this.v).g(4).c();
        } else if (i2 == 1) {
            new d(this, f2, pointF, pointF2, null).f(false).d(this.v).g(4).c();
        }
        invalidate();
    }

    private float X(int i2, long j2, float f2, float f3, long j3) {
        if (i2 == 1) {
            return Z(j2, f2, f3, j3);
        }
        if (i2 == 2) {
            return Y(j2, f2, f3, j3);
        }
        throw new IllegalStateException("Unexpected easing type: " + i2);
    }

    private float Y(long j2, float f2, float f3, long j3) {
        float f4;
        float f5 = j2 / (j3 / 2.0f);
        if (f5 < 1.0f) {
            f4 = (f3 / 2.0f) * f5;
        } else {
            float f6 = f5 - 1.0f;
            f4 = (-f3) / 2.0f;
            f5 = (f6 * (f6 - 2.0f)) - 1.0f;
        }
        return (f4 * f5) + f2;
    }

    private float Z(long j2, float f2, float f3, long j3) {
        float f4 = j2 / j3;
        return ((-f3) * f4 * (f4 - 2.0f)) + f2;
    }

    private void a0(AsyncTask<Void, Void, ?> asyncTask) {
        if (this.p) {
            try {
                AsyncTask.class.getMethod("executeOnExecutor", Executor.class, Object[].class).invoke(asyncTask, (Executor) AsyncTask.class.getField("THREAD_POOL_EXECUTOR").get(null), null);
                return;
            } catch (Exception e2) {
                Log.i(D0, "Failed to execute AsyncTask on thread pool executor, falling back to single threaded executor", e2);
            }
        }
        asyncTask.execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void b0(Rect rect, Rect rect2) {
        if (getRequiredRotation() == 0) {
            rect2.set(rect);
            return;
        }
        if (getRequiredRotation() == 90) {
            int i2 = rect.top;
            int i3 = this.F;
            rect2.set(i2, i3 - rect.right, rect.bottom, i3 - rect.left);
        } else if (getRequiredRotation() != 180) {
            int i4 = this.E;
            rect2.set(i4 - rect.bottom, rect.left, i4 - rect.top, rect.right);
        } else {
            int i5 = this.E;
            int i6 = i5 - rect.right;
            int i7 = this.F;
            rect2.set(i6, i7 - rect.bottom, i5 - rect.left, i7 - rect.top);
        }
    }

    private void c0(boolean z) {
        boolean z2;
        float f2 = 0.0f;
        if (this.y == null) {
            this.y = new PointF(0.0f, 0.0f);
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.x0 == null) {
            this.x0 = new i(f2, new PointF(0.0f, 0.0f), null);
        }
        this.x0.f13168a = this.w;
        this.x0.f13169b.set(this.y);
        d0(z, this.x0);
        this.w = this.x0.f13168a;
        this.y.set(this.x0.f13169b);
        if (z2) {
            this.y.set(M0(A0() / 2, z0() / 2, this.w));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(boolean z, i iVar) {
        float fMax;
        int iMax;
        float fMax2;
        if (this.l == 2 && j0()) {
            z = false;
        }
        PointF pointF = iVar.f13169b;
        float fL0 = l0(iVar.f13168a);
        float fA0 = A0() * fL0;
        float fZ0 = z0() * fL0;
        if (this.l == 3 && j0()) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - fA0);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - fZ0);
        } else if (z) {
            pointF.x = Math.max(pointF.x, getWidth() - fA0);
            pointF.y = Math.max(pointF.y, getHeight() - fZ0);
        } else {
            pointF.x = Math.max(pointF.x, -fA0);
            pointF.y = Math.max(pointF.y, -fZ0);
        }
        float paddingLeft = (getPaddingLeft() > 0 || getPaddingRight() > 0) ? getPaddingLeft() / (getPaddingLeft() + getPaddingRight()) : 0.5f;
        float paddingTop = (getPaddingTop() > 0 || getPaddingBottom() > 0) ? getPaddingTop() / (getPaddingTop() + getPaddingBottom()) : 0.5f;
        if (this.l == 3 && j0()) {
            fMax = Math.max(0, getWidth() / 2);
            iMax = Math.max(0, getHeight() / 2);
        } else {
            if (z) {
                fMax = Math.max(0.0f, (getWidth() - fA0) * paddingLeft);
                fMax2 = Math.max(0.0f, (getHeight() - fZ0) * paddingTop);
                pointF.x = Math.min(pointF.x, fMax);
                pointF.y = Math.min(pointF.y, fMax2);
                iVar.f13168a = fL0;
            }
            fMax = Math.max(0, getWidth());
            iMax = Math.max(0, getHeight());
        }
        fMax2 = iMax;
        pointF.x = Math.min(pointF.x, fMax);
        pointF.y = Math.min(pointF.y, fMax2);
        iVar.f13168a = fL0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public int e0(Context context, String str) {
        int i2 = 0;
        if (!str.startsWith("content")) {
            if (!str.startsWith("file:///") || str.startsWith("file:///android_asset/")) {
                return 0;
            }
            try {
                int attributeInt = new ExifInterface(str.substring(7)).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt != 1 && attributeInt != 0) {
                    if (attributeInt == 6) {
                        return 90;
                    }
                    if (attributeInt == 3) {
                        return 180;
                    }
                    if (attributeInt == 8) {
                        return 270;
                    }
                    Log.w(D0, "Unsupported EXIF orientation: " + attributeInt);
                    return 0;
                }
                return 0;
            } catch (Exception unused) {
                Log.w(D0, "Could not get EXIF orientation of image");
                return 0;
            }
        }
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse(str), new String[]{"orientation"}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    int i3 = cursorQuery.getInt(0);
                    if (!E0.contains(Integer.valueOf(i3)) || i3 == -1) {
                        Log.w(D0, "Unsupported orientation: " + i3);
                    } else {
                        i2 = i3;
                    }
                }
                if (cursorQuery == null) {
                    return i2;
                }
            } catch (Exception unused2) {
                Log.w(D0, "Could not get orientation of image from media store");
                if (cursorQuery == null) {
                    return 0;
                }
            }
            cursorQuery.close();
            return i2;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    private Point f0(Canvas canvas) {
        int iIntValue;
        int iIntValue2 = 2048;
        try {
            iIntValue = ((Integer) Canvas.class.getMethod("getMaximumBitmapWidth", new Class[0]).invoke(canvas, new Object[0])).intValue();
            try {
                iIntValue2 = ((Integer) Canvas.class.getMethod("getMaximumBitmapHeight", new Class[0]).invoke(canvas, new Object[0])).intValue();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            iIntValue = 2048;
        }
        return new Point(Math.min(iIntValue, this.n), Math.min(iIntValue2, this.o));
    }

    private synchronized void g0(Point point) {
        U("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        i iVar = new i(0.0f, new PointF(0.0f, 0.0f), null);
        this.x0 = iVar;
        d0(true, iVar);
        int iQ = Q(this.x0.f13168a);
        this.e = iQ;
        if (iQ > 1) {
            this.e = iQ / 2;
        }
        if (this.e != 1 || this.H != null || A0() >= point.x || z0() >= point.y) {
            h0(point);
            Iterator<j> it = this.f.get(Integer.valueOf(this.e)).iterator();
            while (it.hasNext()) {
                a0(new k(this, this.O, it.next()));
            }
            v0(true);
        } else {
            this.O.a();
            this.O = null;
            a0(new e(this, getContext(), this.Q, this.d, false));
        }
    }

    @AnyThread
    private int getRequiredRotation() {
        int i2 = this.h;
        return i2 == -1 ? this.G : i2;
    }

    private void h0(Point point) {
        int i2 = 1;
        U("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(point.x), Integer.valueOf(point.y));
        this.f = new LinkedHashMap();
        int i3 = this.e;
        int i4 = 1;
        int i5 = 1;
        while (true) {
            int iA0 = A0() / i4;
            int iZ0 = z0() / i5;
            int i6 = iA0 / i3;
            int i7 = iZ0 / i3;
            while (true) {
                if (i6 + i4 + i2 <= point.x && (i6 <= ((double) getWidth()) * 1.25d || i3 >= this.e)) {
                    break;
                }
                i4++;
                iA0 = A0() / i4;
                i6 = iA0 / i3;
                i2 = 1;
            }
            while (true) {
                if (i7 + i5 + i2 <= point.y && (i7 <= ((double) getHeight()) * 1.25d || i3 >= this.e)) {
                    break;
                }
                i5++;
                iZ0 = z0() / i5;
                i7 = iZ0 / i3;
                i2 = 1;
            }
            ArrayList arrayList = new ArrayList(i4 * i5);
            int i8 = 0;
            while (i8 < i4) {
                int i9 = 0;
                while (i9 < i5) {
                    j jVar = new j(null);
                    jVar.f13171b = i3;
                    jVar.e = i3 == this.e;
                    jVar.f13170a = new Rect(i8 * iA0, i9 * iZ0, i8 == i4 + (-1) ? A0() : (i8 + 1) * iA0, i9 == i5 + (-1) ? z0() : (i9 + 1) * iZ0);
                    jVar.f = new Rect(0, 0, 0, 0);
                    jVar.g = new Rect(jVar.f13170a);
                    arrayList.add(jVar);
                    i9++;
                }
                i8++;
            }
            this.f.put(Integer.valueOf(i3), arrayList);
            if (i3 == 1) {
                return;
            }
            i3 /= 2;
            i2 = 1;
        }
    }

    private boolean i0() {
        boolean z = true;
        if (this.f13153a != null && !this.f13154b) {
            return true;
        }
        Map<Integer, List<j>> map = this.f;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<j>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.e) {
                for (j jVar : entry.getValue()) {
                    if (jVar.d || jVar.f13172c == null) {
                        z = false;
                    }
                }
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF k0(float f2, float f3, float f4, PointF pointF) {
        PointF pointFM0 = M0(f2, f3, f4);
        pointF.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - pointFM0.x) / f4, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - pointFM0.y) / f4);
        return pointF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float l0(float f2) {
        return Math.min(this.i, Math.max(m0(), f2));
    }

    private float m0() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i2 = this.m;
        if (i2 == 2) {
            return Math.max((getWidth() - paddingLeft) / A0(), (getHeight() - paddingBottom) / z0());
        }
        if (i2 == 3) {
            float f2 = this.j;
            if (f2 > 0.0f) {
                return f2;
            }
        }
        return Math.min((getWidth() - paddingLeft) / A0(), (getHeight() - paddingBottom) / z0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o0(Bitmap bitmap, int i2, boolean z) {
        U("onImageLoaded", new Object[0]);
        int i3 = this.E;
        if (i3 > 0 && this.F > 0 && (i3 != bitmap.getWidth() || this.F != bitmap.getHeight())) {
            x0(false);
        }
        Bitmap bitmap2 = this.f13153a;
        if (bitmap2 != null && !this.f13155c) {
            bitmap2.recycle();
        }
        if (this.f13153a != null) {
            boolean z2 = this.f13155c;
        }
        this.f13154b = false;
        this.f13155c = z;
        this.f13153a = bitmap;
        this.E = bitmap.getWidth();
        this.F = bitmap.getHeight();
        this.G = i2;
        boolean zS = S();
        boolean zR = R();
        if (zS || zR) {
            invalidate();
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void p0(Bitmap bitmap) {
        U("onPreviewLoaded", new Object[0]);
        if (this.f13153a == null && !this.r0) {
            Rect rect = this.I;
            if (rect != null) {
                this.f13153a = Bitmap.createBitmap(bitmap, rect.left, rect.top, rect.width(), this.I.height());
            } else {
                this.f13153a = bitmap;
            }
            this.f13154b = true;
            if (S()) {
                invalidate();
                requestLayout();
            }
            return;
        }
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r0() {
        Bitmap bitmap;
        U("onTileLoaded", new Object[0]);
        S();
        R();
        if (i0() && (bitmap = this.f13153a) != null) {
            if (!this.f13155c) {
                bitmap.recycle();
            }
            this.f13153a = null;
            this.f13154b = false;
            this.f13155c = false;
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void s0(yj1 yj1Var, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        U("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(this.h));
        int i9 = this.E;
        if (i9 > 0 && (i8 = this.F) > 0 && (i9 != i2 || i8 != i3)) {
            x0(false);
            Bitmap bitmap = this.f13153a;
            if (bitmap != null) {
                if (!this.f13155c) {
                    bitmap.recycle();
                }
                this.f13153a = null;
                this.f13154b = false;
                this.f13155c = false;
            }
        }
        this.O = yj1Var;
        this.E = i2;
        this.F = i3;
        this.G = i4;
        S();
        if (!R() && (i5 = this.n) > 0 && i5 != (i6 = J0) && (i7 = this.o) > 0 && i7 != i6 && getWidth() > 0 && getHeight() > 0) {
            g0(new Point(this.n, this.o));
        }
        invalidate();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(Context context) {
        this.N = new GestureDetector(context, new b(context));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r1 != 262) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean t0(@NonNull MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int pointerCount = motionEvent.getPointerCount();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 5) {
                        if (action != 6) {
                            if (action != 261) {
                            }
                        }
                    }
                } else if (this.M <= 0) {
                    z2 = false;
                    if (z2) {
                        this.t0.removeMessages(1);
                        invalidate();
                        return true;
                    }
                } else {
                    if (pointerCount >= 2) {
                        float fV = V(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1));
                        float x = (motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f;
                        float y = (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f;
                        if (this.r) {
                            PointF pointF = this.S;
                            if (V(pointF.x, x, pointF.y, y) > 5.0f || Math.abs(fV - this.T) > 5.0f || this.K) {
                                this.J = true;
                                this.K = true;
                                double d2 = this.w;
                                float fMin = Math.min(this.i, (fV / this.T) * this.x);
                                this.w = fMin;
                                if (fMin <= m0()) {
                                    this.T = fV;
                                    this.x = m0();
                                    this.S.set(x, y);
                                    this.z.set(this.y);
                                } else if (this.q) {
                                    PointF pointF2 = this.S;
                                    float f2 = pointF2.x;
                                    PointF pointF3 = this.z;
                                    float f3 = f2 - pointF3.x;
                                    float f4 = pointF2.y - pointF3.y;
                                    float f5 = this.w;
                                    float f6 = this.x;
                                    float f7 = f3 * (f5 / f6);
                                    float f8 = f4 * (f5 / f6);
                                    PointF pointF4 = this.y;
                                    pointF4.x = x - f7;
                                    pointF4.y = y - f8;
                                    if ((((double) z0()) * d2 < getHeight() && this.w * z0() >= getHeight()) || (d2 * ((double) A0()) < getWidth() && this.w * A0() >= getWidth())) {
                                        c0(true);
                                        this.S.set(x, y);
                                        this.z.set(this.y);
                                        this.x = this.w;
                                        this.T = fV;
                                    }
                                } else if (this.D != null) {
                                    this.y.x = (getWidth() / 2) - (this.w * this.D.x);
                                    this.y.y = (getHeight() / 2) - (this.w * this.D.y);
                                } else {
                                    this.y.x = (getWidth() / 2) - (this.w * (A0() / 2));
                                    this.y.y = (getHeight() / 2) - (this.w * (z0() / 2));
                                }
                                c0(true);
                                v0(false);
                                z2 = true;
                            }
                        }
                        z2 = false;
                    } else {
                        if (this.L) {
                            float fAbs = (Math.abs(this.o0.y - motionEvent.getY()) * 2.0f) + this.U;
                            if (this.V == -1.0f) {
                                this.V = fAbs;
                            }
                            float y2 = motionEvent.getY();
                            PointF pointF5 = this.k0;
                            boolean z3 = y2 > pointF5.y;
                            pointF5.set(0.0f, motionEvent.getY());
                            float fAbs2 = Math.abs(1.0f - (fAbs / this.V)) * 0.5f;
                            if (fAbs2 > 0.03f || this.W) {
                                this.W = true;
                                float f9 = this.V > 0.0f ? z3 ? fAbs2 + 1.0f : 1.0f - fAbs2 : 1.0f;
                                double d3 = this.w;
                                float fMax = Math.max(m0(), Math.min(this.i, this.w * f9));
                                this.w = fMax;
                                if (this.q) {
                                    PointF pointF6 = this.S;
                                    float f10 = pointF6.x;
                                    PointF pointF7 = this.z;
                                    float f11 = f10 - pointF7.x;
                                    float f12 = pointF6.y;
                                    float f13 = f12 - pointF7.y;
                                    float f14 = this.x;
                                    float f15 = f11 * (fMax / f14);
                                    float f16 = f13 * (fMax / f14);
                                    PointF pointF8 = this.y;
                                    pointF8.x = f10 - f15;
                                    pointF8.y = f12 - f16;
                                    if ((((double) z0()) * d3 < getHeight() && this.w * z0() >= getHeight()) || (d3 * ((double) A0()) < getWidth() && this.w * A0() >= getWidth())) {
                                        c0(true);
                                        this.S.set(H0(this.n0));
                                        this.z.set(this.y);
                                        this.x = this.w;
                                        fAbs = 0.0f;
                                    }
                                } else if (this.D != null) {
                                    this.y.x = (getWidth() / 2) - (this.w * this.D.x);
                                    this.y.y = (getHeight() / 2) - (this.w * this.D.y);
                                } else {
                                    this.y.x = (getWidth() / 2) - (this.w * (A0() / 2));
                                    this.y.y = (getHeight() / 2) - (this.w * (z0() / 2));
                                }
                            }
                            this.V = fAbs;
                            c0(true);
                            v0(false);
                        } else {
                            if (!this.J) {
                                float fAbs3 = Math.abs(motionEvent.getX() - this.S.x);
                                float fAbs4 = Math.abs(motionEvent.getY() - this.S.y);
                                float f17 = this.C0 * 5.0f;
                                if (fAbs3 > f17 || fAbs4 > f17 || this.K) {
                                    this.y.x = this.z.x + (motionEvent.getX() - this.S.x);
                                    this.y.y = this.z.y + (motionEvent.getY() - this.S.y);
                                    PointF pointF9 = this.y;
                                    float f18 = pointF9.x;
                                    float f19 = pointF9.y;
                                    c0(true);
                                    PointF pointF10 = this.y;
                                    boolean z4 = f18 != pointF10.x;
                                    float f20 = pointF10.y;
                                    boolean z5 = f19 != f20;
                                    boolean z6 = z4 && fAbs3 > fAbs4 && !this.K;
                                    boolean z7 = z5 && fAbs4 > fAbs3 && !this.K;
                                    boolean z8 = f19 == f20 && fAbs4 > 3.0f * f17;
                                    if (!z6 && !z7 && (!z4 || !z5 || z8 || this.K)) {
                                        this.K = true;
                                    } else if (fAbs3 > f17 || fAbs4 > f17) {
                                        this.M = 0;
                                        this.t0.removeMessages(1);
                                        w0(false);
                                    }
                                    if (!this.q) {
                                        PointF pointF11 = this.y;
                                        PointF pointF12 = this.z;
                                        pointF11.x = pointF12.x;
                                        pointF11.y = pointF12.y;
                                        w0(false);
                                    }
                                    v0(false);
                                }
                            }
                            z2 = false;
                        }
                        z2 = true;
                    }
                    if (z2) {
                    }
                }
                return false;
            }
            this.t0.removeMessages(1);
            if (this.L) {
                this.L = false;
                if (!this.W) {
                    W(this.n0, this.S);
                }
            }
            if (this.M <= 0 || !((z = this.J) || this.K)) {
                if (pointerCount == 1) {
                    this.J = false;
                    this.K = false;
                    this.M = 0;
                }
                return true;
            }
            if (z && pointerCount == 2) {
                this.K = true;
                PointF pointF13 = this.z;
                PointF pointF14 = this.y;
                pointF13.set(pointF14.x, pointF14.y);
                if (motionEvent.getActionIndex() == 1) {
                    this.S.set(motionEvent.getX(0), motionEvent.getY(0));
                } else {
                    this.S.set(motionEvent.getX(1), motionEvent.getY(1));
                }
            }
            if (pointerCount < 3) {
                this.J = false;
            }
            if (pointerCount < 2) {
                this.K = false;
                this.M = 0;
            }
            v0(true);
            return true;
        }
        this.p0 = null;
        w0(true);
        this.M = Math.max(this.M, pointerCount);
        if (pointerCount >= 2) {
            if (this.r) {
                float fV2 = V(motionEvent.getX(0), motionEvent.getX(1), motionEvent.getY(0), motionEvent.getY(1));
                this.x = this.w;
                this.T = fV2;
                PointF pointF15 = this.z;
                PointF pointF16 = this.y;
                pointF15.set(pointF16.x, pointF16.y);
                this.S.set((motionEvent.getX(0) + motionEvent.getX(1)) / 2.0f, (motionEvent.getY(0) + motionEvent.getY(1)) / 2.0f);
            } else {
                this.M = 0;
            }
            this.t0.removeMessages(1);
        } else if (!this.L) {
            PointF pointF17 = this.z;
            PointF pointF18 = this.y;
            pointF17.set(pointF18.x, pointF18.y);
            this.S.set(motionEvent.getX(), motionEvent.getY());
            this.t0.sendEmptyMessageDelayed(1, 600L);
        }
        return true;
    }

    private void u0() {
        Float f2;
        if (getWidth() == 0 || getHeight() == 0 || this.E <= 0 || this.F <= 0) {
            return;
        }
        if (this.C != null && (f2 = this.B) != null) {
            this.w = f2.floatValue();
            if (this.y == null) {
                this.y = new PointF();
            }
            this.y.x = (getWidth() / 2) - (this.w * this.C.x);
            this.y.y = (getHeight() / 2) - (this.w * this.C.y);
            this.C = null;
            this.B = null;
            c0(true);
            v0(true);
        }
        c0(false);
    }

    private void v0(boolean z) {
        if (this.O == null || this.f == null) {
            return;
        }
        int iMin = Math.min(this.e, Q(this.w));
        Iterator<Map.Entry<Integer, List<j>>> it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            for (j jVar : it.next().getValue()) {
                if (jVar.f13171b < iMin || (jVar.f13171b > iMin && jVar.f13171b != this.e)) {
                    jVar.e = false;
                    if (jVar.f13172c != null) {
                        jVar.f13172c.recycle();
                        jVar.f13172c = null;
                    }
                }
                if (jVar.f13171b == iMin) {
                    if (L0(jVar)) {
                        jVar.e = true;
                        if (!jVar.d && jVar.f13172c == null && z) {
                            a0(new k(this, this.O, jVar));
                        }
                    } else if (jVar.f13171b != this.e) {
                        jVar.e = false;
                        if (jVar.f13172c != null) {
                            jVar.f13172c.recycle();
                            jVar.f13172c = null;
                        }
                    }
                } else if (jVar.f13171b == this.e) {
                    jVar.e = true;
                }
            }
        }
    }

    private void w0(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private void x0(boolean z) {
        U("reset newImage=" + z, new Object[0]);
        this.w = 0.0f;
        this.x = 0.0f;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = Float.valueOf(0.0f);
        this.C = null;
        this.D = null;
        this.J = false;
        this.K = false;
        this.L = false;
        this.M = 0;
        this.e = 0;
        this.S = null;
        this.T = 0.0f;
        this.V = 0.0f;
        this.W = false;
        this.n0 = null;
        this.k0 = null;
        this.o0 = null;
        this.p0 = null;
        this.x0 = null;
        this.y0 = null;
        this.z0 = null;
        if (z) {
            this.d = null;
            if (this.O != null) {
                synchronized (this.P) {
                    this.O.a();
                    this.O = null;
                }
            }
            Bitmap bitmap = this.f13153a;
            if (bitmap != null && !this.f13155c) {
                bitmap.recycle();
            }
            if (this.f13153a != null) {
                boolean z2 = this.f13155c;
            }
            this.E = 0;
            this.F = 0;
            this.G = 0;
            this.H = null;
            this.I = null;
            this.q0 = false;
            this.r0 = false;
            this.f13153a = null;
            this.f13154b = false;
            this.f13155c = false;
        }
        Map<Integer, List<j>> map = this.f;
        if (map != null) {
            Iterator<Map.Entry<Integer, List<j>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                for (j jVar : it.next().getValue()) {
                    jVar.e = false;
                    if (jVar.f13172c != null) {
                        jVar.f13172c.recycle();
                        jVar.f13172c = null;
                    }
                }
            }
            this.f = null;
        }
        setGestureDetector(getContext());
    }

    private void y0(ImageViewState imageViewState) {
        if (imageViewState == null || imageViewState.getCenter() == null || !E0.contains(Integer.valueOf(imageViewState.getOrientation()))) {
            return;
        }
        this.h = imageViewState.getOrientation();
        this.B = Float.valueOf(imageViewState.getScale());
        this.C = imageViewState.getCenter();
        invalidate();
    }

    static /* synthetic */ g z(SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.getClass();
        return null;
    }

    private int z0() {
        int requiredRotation = getRequiredRotation();
        return (requiredRotation == 90 || requiredRotation == 270) ? this.E : this.F;
    }

    public final void C0(com.luck.picture.lib.widget.longimage.a aVar, com.luck.picture.lib.widget.longimage.a aVar2, ImageViewState imageViewState) {
        if (aVar == null) {
            throw new NullPointerException("imageSource must not be null");
        }
        x0(true);
        if (imageViewState != null) {
            y0(imageViewState);
        }
        if (aVar2 != null) {
            if (aVar.c() != null) {
                throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
            }
            if (aVar.g() <= 0 || aVar.e() <= 0) {
                throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
            }
            this.E = aVar.g();
            this.F = aVar.e();
            this.I = aVar2.f();
            if (aVar2.c() != null) {
                this.f13155c = aVar2.j();
                p0(aVar2.c());
            } else {
                Uri uriI = aVar2.i();
                if (uriI == null && aVar2.d() != null) {
                    uriI = Uri.parse("android.resource://" + getContext().getPackageName() + HXBridgeUtil.SPLIT_MARK + aVar2.d());
                }
                a0(new e(this, getContext(), this.Q, uriI, true));
            }
        }
        if (aVar.c() != null && aVar.f() != null) {
            o0(Bitmap.createBitmap(aVar.c(), aVar.f().left, aVar.f().top, aVar.f().width(), aVar.f().height()), 0, false);
            return;
        }
        if (aVar.c() != null) {
            o0(aVar.c(), 0, aVar.j());
            return;
        }
        this.H = aVar.f();
        Uri uriI2 = aVar.i();
        this.d = uriI2;
        if (uriI2 == null && aVar.d() != null) {
            this.d = Uri.parse("android.resource://" + getContext().getPackageName() + HXBridgeUtil.SPLIT_MARK + aVar.d());
        }
        if (aVar.h() || this.H != null) {
            a0(new l(this, getContext(), this.R, this.d));
        } else {
            a0(new e(this, getContext(), this.Q, this.d, false));
        }
    }

    public final void D0(com.luck.picture.lib.widget.longimage.a aVar, ImageViewState imageViewState) {
        C0(aVar, null, imageViewState);
    }

    public final void F0(float f2, PointF pointF) {
        this.p0 = null;
        this.B = Float.valueOf(f2);
        this.C = pointF;
        this.D = pointF;
        invalidate();
    }

    public final PointF G0(float f2, float f3, PointF pointF) {
        if (this.y == null) {
            return null;
        }
        pointF.set(J0(f2), K0(f3));
        return pointF;
    }

    public final PointF H0(PointF pointF) {
        return G0(pointF.x, pointF.y, new PointF());
    }

    public final PointF N0(float f2, float f3) {
        return O0(f2, f3, new PointF());
    }

    public final PointF O0(float f2, float f3, PointF pointF) {
        if (this.y == null) {
            return null;
        }
        pointF.set(Q0(f2), R0(f3));
        return pointF;
    }

    public final PointF P0(PointF pointF) {
        return O0(pointF.x, pointF.y, new PointF());
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    public final PointF getCenter() {
        return N0(getWidth() / 2, getHeight() / 2);
    }

    public float getMaxScale() {
        return this.i;
    }

    public final float getMinScale() {
        return m0();
    }

    public final int getOrientation() {
        return this.h;
    }

    public final int getSHeight() {
        return this.F;
    }

    public final int getSWidth() {
        return this.E;
    }

    public final float getScale() {
        return this.w;
    }

    public final ImageViewState getState() {
        if (this.y == null || this.E <= 0 || this.F <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    public final boolean j0() {
        return this.q0;
    }

    protected void n0() {
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float height;
        int i2;
        super.onDraw(canvas);
        T();
        if (this.E == 0 || this.F == 0 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.f == null && this.O != null) {
            g0(f0(canvas));
        }
        if (S()) {
            u0();
            if (this.p0 != null) {
                float f2 = this.w;
                if (this.A == null) {
                    this.A = new PointF(0.0f, 0.0f);
                }
                this.A.set(this.y);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.p0.l;
                boolean z = jCurrentTimeMillis > this.p0.h;
                long jMin = Math.min(jCurrentTimeMillis, this.p0.h);
                this.w = X(this.p0.j, jMin, this.p0.f13159a, this.p0.f13160b - this.p0.f13159a, this.p0.h);
                float fX = X(this.p0.j, jMin, this.p0.f.x, this.p0.g.x - this.p0.f.x, this.p0.h);
                float fX2 = X(this.p0.j, jMin, this.p0.f.y, this.p0.g.y - this.p0.f.y, this.p0.h);
                this.y.x -= J0(this.p0.d.x) - fX;
                this.y.y -= K0(this.p0.d.y) - fX2;
                c0(z || this.p0.f13159a == this.p0.f13160b);
                B0(f2, this.A, this.p0.k);
                v0(z);
                if (z) {
                    c.c(this.p0);
                    this.p0 = null;
                }
                invalidate();
            }
            if (this.f == null || !i0()) {
                if (this.f13153a != null) {
                    float width = this.w;
                    if (this.f13154b) {
                        width *= this.E / r0.getWidth();
                        height = this.w * (this.F / this.f13153a.getHeight());
                    } else {
                        height = width;
                    }
                    if (this.y0 == null) {
                        this.y0 = new Matrix();
                    }
                    this.y0.reset();
                    this.y0.postScale(width, height);
                    this.y0.postRotate(getRequiredRotation());
                    Matrix matrix = this.y0;
                    PointF pointF = this.y;
                    matrix.postTranslate(pointF.x, pointF.y);
                    if (getRequiredRotation() == 180) {
                        Matrix matrix2 = this.y0;
                        float f3 = this.w;
                        matrix2.postTranslate(this.E * f3, f3 * this.F);
                    } else if (getRequiredRotation() == 90) {
                        this.y0.postTranslate(this.w * this.F, 0.0f);
                    } else if (getRequiredRotation() == 270) {
                        this.y0.postTranslate(0.0f, this.w * this.E);
                    }
                    if (this.w0 != null) {
                        if (this.z0 == null) {
                            this.z0 = new RectF();
                        }
                        this.z0.set(0.0f, 0.0f, this.f13154b ? this.f13153a.getWidth() : this.E, this.f13154b ? this.f13153a.getHeight() : this.F);
                        this.y0.mapRect(this.z0);
                        canvas.drawRect(this.z0, this.w0);
                    }
                    canvas.drawBitmap(this.f13153a, this.y0, this.u0);
                }
            } else {
                int iMin = Math.min(this.e, Q(this.w));
                boolean z2 = false;
                for (Map.Entry<Integer, List<j>> entry : this.f.entrySet()) {
                    if (entry.getKey().intValue() == iMin) {
                        for (j jVar : entry.getValue()) {
                            if (jVar.e && (jVar.d || jVar.f13172c == null)) {
                                z2 = true;
                            }
                        }
                    }
                }
                for (Map.Entry<Integer, List<j>> entry2 : this.f.entrySet()) {
                    if (entry2.getKey().intValue() == iMin || z2) {
                        for (j jVar2 : entry2.getValue()) {
                            I0(jVar2.f13170a, jVar2.f);
                            if (jVar2.d || jVar2.f13172c == null) {
                                i2 = iMin;
                                if (jVar2.d && this.g) {
                                    canvas.drawText("LOADING", jVar2.f.left + 5, jVar2.f.top + 35, this.v0);
                                }
                            } else {
                                if (this.w0 != null) {
                                    canvas.drawRect(jVar2.f, this.w0);
                                }
                                if (this.y0 == null) {
                                    this.y0 = new Matrix();
                                }
                                this.y0.reset();
                                i2 = iMin;
                                E0(this.A0, 0.0f, 0.0f, jVar2.f13172c.getWidth(), 0.0f, jVar2.f13172c.getWidth(), jVar2.f13172c.getHeight(), 0.0f, jVar2.f13172c.getHeight());
                                if (getRequiredRotation() == 0) {
                                    E0(this.B0, jVar2.f.left, jVar2.f.top, jVar2.f.right, jVar2.f.top, jVar2.f.right, jVar2.f.bottom, jVar2.f.left, jVar2.f.bottom);
                                } else if (getRequiredRotation() == 90) {
                                    E0(this.B0, jVar2.f.right, jVar2.f.top, jVar2.f.right, jVar2.f.bottom, jVar2.f.left, jVar2.f.bottom, jVar2.f.left, jVar2.f.top);
                                } else if (getRequiredRotation() == 180) {
                                    E0(this.B0, jVar2.f.right, jVar2.f.bottom, jVar2.f.left, jVar2.f.bottom, jVar2.f.left, jVar2.f.top, jVar2.f.right, jVar2.f.top);
                                } else if (getRequiredRotation() == 270) {
                                    E0(this.B0, jVar2.f.left, jVar2.f.bottom, jVar2.f.left, jVar2.f.top, jVar2.f.right, jVar2.f.top, jVar2.f.right, jVar2.f.bottom);
                                }
                                this.y0.setPolyToPoly(this.A0, 0, this.B0, 0, 4);
                                canvas.drawBitmap(jVar2.f13172c, this.y0, this.u0);
                                if (this.g) {
                                    canvas.drawRect(jVar2.f, this.v0);
                                }
                            }
                            if (jVar2.e && this.g) {
                                canvas.drawText("ISS " + jVar2.f13171b + " RECT " + jVar2.f13170a.top + Constants.ACCEPT_TIME_SEPARATOR_SP + jVar2.f13170a.left + Constants.ACCEPT_TIME_SEPARATOR_SP + jVar2.f13170a.bottom + Constants.ACCEPT_TIME_SEPARATOR_SP + jVar2.f13170a.right, jVar2.f.left + 5, jVar2.f.top + 15, this.v0);
                            }
                            iMin = i2;
                        }
                    }
                    iMin = iMin;
                }
            }
            if (this.g) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scale: ");
                Locale locale = Locale.ENGLISH;
                sb.append(String.format(locale, "%.2f", Float.valueOf(this.w)));
                canvas.drawText(sb.toString(), 5.0f, 15.0f, this.v0);
                canvas.drawText("Translate: " + String.format(locale, "%.2f", Float.valueOf(this.y.x)) + Constants.COLON_SEPARATOR + String.format(locale, "%.2f", Float.valueOf(this.y.y)), 5.0f, 35.0f, this.v0);
                PointF center = getCenter();
                canvas.drawText("Source center: " + String.format(locale, "%.2f", Float.valueOf(center.x)) + Constants.COLON_SEPARATOR + String.format(locale, "%.2f", Float.valueOf(center.y)), 5.0f, 55.0f, this.v0);
                this.v0.setStrokeWidth(2.0f);
                c cVar = this.p0;
                if (cVar != null) {
                    PointF pointFH0 = H0(cVar.f13161c);
                    PointF pointFH02 = H0(this.p0.e);
                    PointF pointFH03 = H0(this.p0.d);
                    canvas.drawCircle(pointFH0.x, pointFH0.y, 10.0f, this.v0);
                    this.v0.setColor(SupportMenu.CATEGORY_MASK);
                    canvas.drawCircle(pointFH02.x, pointFH02.y, 20.0f, this.v0);
                    this.v0.setColor(-16776961);
                    canvas.drawCircle(pointFH03.x, pointFH03.y, 25.0f, this.v0);
                    this.v0.setColor(-16711681);
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, 30.0f, this.v0);
                }
                if (this.S != null) {
                    this.v0.setColor(SupportMenu.CATEGORY_MASK);
                    PointF pointF2 = this.S;
                    canvas.drawCircle(pointF2.x, pointF2.y, 20.0f, this.v0);
                }
                if (this.n0 != null) {
                    this.v0.setColor(-16776961);
                    canvas.drawCircle(J0(this.n0.x), K0(this.n0.y), 35.0f, this.v0);
                }
                if (this.o0 != null) {
                    this.v0.setColor(-16711681);
                    PointF pointF3 = this.o0;
                    canvas.drawCircle(pointF3.x, pointF3.y, 30.0f, this.v0);
                }
                this.v0.setColor(-65281);
                this.v0.setStrokeWidth(1.0f);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        boolean z = mode != 1073741824;
        boolean z2 = mode2 != 1073741824;
        if (this.E > 0 && this.F > 0) {
            if (z && z2) {
                size = A0();
                size2 = z0();
            } else if (z2) {
                size2 = (int) ((((double) z0()) / ((double) A0())) * ((double) size));
            } else if (z) {
                size = (int) ((((double) A0()) / ((double) z0())) * ((double) size2));
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        U("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i2), Integer.valueOf(i3));
        PointF center = getCenter();
        if (!this.q0 || center == null) {
            return;
        }
        this.p0 = null;
        this.B = Float.valueOf(this.w);
        this.C = center;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        GestureDetector gestureDetector;
        c cVar = this.p0;
        if (cVar != null && !cVar.i) {
            w0(true);
            return true;
        }
        c cVar2 = this.p0;
        if (cVar2 != null) {
            c.c(cVar2);
        }
        this.p0 = null;
        if (this.y == null) {
            return true;
        }
        if (!this.L && ((gestureDetector = this.N) == null || gestureDetector.onTouchEvent(motionEvent))) {
            this.J = false;
            this.K = false;
            this.M = 0;
            return true;
        }
        if (this.z == null) {
            this.z = new PointF(0.0f, 0.0f);
        }
        if (this.A == null) {
            this.A = new PointF(0.0f, 0.0f);
        }
        if (this.S == null) {
            this.S = new PointF(0.0f, 0.0f);
        }
        float f2 = this.w;
        this.A.set(this.y);
        boolean zT0 = t0(motionEvent);
        B0(f2, this.A, 2);
        return zT0 || super.onTouchEvent(motionEvent);
    }

    protected void q0() {
    }

    public final void setBitmapDecoderClass(Class<? extends mi1> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.Q = new f00(cls);
    }

    public final void setBitmapDecoderFactory(z90<? extends mi1> z90Var) {
        if (z90Var == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.Q = z90Var;
    }

    public final void setDebug(boolean z) {
        this.g = z;
    }

    public final void setDoubleTapZoomDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setDoubleTapZoomDuration(int i2) {
        this.v = Math.max(0, i2);
    }

    public final void setDoubleTapZoomScale(float f2) {
        this.t = f2;
    }

    public final void setDoubleTapZoomStyle(int i2) {
        if (F0.contains(Integer.valueOf(i2))) {
            this.u = i2;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + i2);
    }

    public final void setImage(com.luck.picture.lib.widget.longimage.a aVar) {
        C0(aVar, null, null);
    }

    public final void setMaxScale(float f2) {
        this.i = f2;
    }

    public void setMaxTileSize(int i2) {
        this.n = i2;
        this.o = i2;
    }

    public final void setMaximumDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setMinScale(float f2) {
        this.j = f2;
    }

    public final void setMinimumDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / i2);
    }

    public final void setMinimumScaleType(int i2) {
        if (!I0.contains(Integer.valueOf(i2))) {
            throw new IllegalArgumentException("Invalid scale type: " + i2);
        }
        this.m = i2;
        if (j0()) {
            c0(true);
            invalidate();
        }
    }

    public void setMinimumTileDpi(int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.k = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, i2);
        if (j0()) {
            x0(false);
            invalidate();
        }
    }

    public void setOnImageEventListener(g gVar) {
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.s0 = onLongClickListener;
    }

    public void setOnStateChangedListener(h hVar) {
    }

    public final void setOrientation(int i2) {
        if (!E0.contains(Integer.valueOf(i2))) {
            throw new IllegalArgumentException("Invalid orientation: " + i2);
        }
        this.h = i2;
        x0(false);
        invalidate();
        requestLayout();
    }

    public final void setPanEnabled(boolean z) {
        PointF pointF;
        this.q = z;
        if (z || (pointF = this.y) == null) {
            return;
        }
        pointF.x = (getWidth() / 2) - (this.w * (A0() / 2));
        this.y.y = (getHeight() / 2) - (this.w * (z0() / 2));
        if (j0()) {
            v0(true);
            invalidate();
        }
    }

    public final void setPanLimit(int i2) {
        if (!H0.contains(Integer.valueOf(i2))) {
            throw new IllegalArgumentException("Invalid pan limit: " + i2);
        }
        this.l = i2;
        if (j0()) {
            c0(true);
            invalidate();
        }
    }

    public void setParallelLoadingEnabled(boolean z) {
        this.p = z;
    }

    public final void setQuickScaleEnabled(boolean z) {
        this.s = z;
    }

    public final void setRegionDecoderClass(Class<? extends yj1> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.R = new f00(cls);
    }

    public final void setRegionDecoderFactory(z90<? extends yj1> z90Var) {
        if (z90Var == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.R = z90Var;
    }

    public final void setTileBackgroundColor(int i2) {
        if (Color.alpha(i2) == 0) {
            this.w0 = null;
        } else {
            Paint paint = new Paint();
            this.w0 = paint;
            paint.setStyle(Paint.Style.FILL);
            this.w0.setColor(i2);
        }
        invalidate();
    }

    public final void setZoomEnabled(boolean z) {
        this.r = z;
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f13159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f13160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PointF f13161c;
        private PointF d;
        private PointF e;
        private PointF f;
        private PointF g;
        private long h;
        private boolean i;
        private int j;
        private int k;
        private long l;

        private c() {
            this.h = 500L;
            this.i = true;
            this.j = 2;
            this.k = 1;
            this.l = System.currentTimeMillis();
        }

        static /* synthetic */ f c(c cVar) {
            cVar.getClass();
            return null;
        }

        static /* synthetic */ f d(c cVar, f fVar) {
            cVar.getClass();
            return fVar;
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }
}
