package com.bytedance.sdk.openadsdk.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Loader;
import com.bykv.vk.openvk.api.proto.Manager;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.AdConfig;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.downloadnew.core.ExitInstallListener;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.bytedance.sdk.openadsdk.mediation.bridge.init.MediationInitCLassLoader;
import defpackage.xk5;
import defpackage.xy4;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    private TTAdSdk.InitCallback j;

    public static abstract class cw implements TTAdManager {
        private List<WeakReference<xt<Manager>>> cw = new CopyOnWriteArrayList();
        private volatile Manager j;
        private volatile boolean xt;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.api.j$cw$1, reason: invalid class name */
        class AnonymousClass1 extends AbstractC0305j<Loader> {
            final /* synthetic */ SoftReference cw;
            Loader j;
            final xt<Manager> xt;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(SoftReference softReference) {
                super();
                this.cw = softReference;
                this.xt = new xt<Manager>() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.1.1
                    @Override // com.bytedance.sdk.openadsdk.api.j.xt
                    public void j(Manager manager) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        anonymousClass1.j = manager.createLoader((Context) anonymousClass1.cw.get());
                    }
                };
            }

            @Override // com.bytedance.sdk.openadsdk.api.j.AbstractC0305j
            public void j(final xt<Loader> xtVar, int i) {
                Loader loader = this.j;
                if (loader != null) {
                    xtVar.j(loader);
                } else {
                    cw.this.call(new xt<Manager>() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.1.2
                        @Override // com.bytedance.sdk.openadsdk.api.j.xt
                        public void j(Manager manager) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            cw.this.j(anonymousClass1.xt);
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            anonymousClass12.j = manager.createLoader((Context) anonymousClass12.cw.get());
                            xtVar.j(AnonymousClass1.this.j);
                        }
                    }, i + 10000);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void call(final xt<Manager> xtVar, final int i) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return;
            }
            if (this.j == null) {
                if (!this.xt && i > 10000) {
                    throw new IllegalStateException("广告SDK未Ready, 请在load(请求广告）之前，先调用init and start方法，以避免无法请求广告");
                }
                com.bytedance.sdk.openadsdk.mi.j.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.7
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (cw.this.j != null) {
                                xtVar.j(cw.this.j);
                                return;
                            }
                            m.r("_tt_ad_sdk_", "Not ready, no manager: " + i);
                        } catch (Throwable th) {
                            m.r("_tt_ad_sdk_", "Unexpected manager call error: " + th.getMessage());
                            cw.this.j(th);
                        }
                    }
                });
                return;
            }
            try {
                xtVar.j(this.j);
            } catch (Throwable th) {
                m.r("_tt_ad_sdk_", "Unexpected manager call error: " + th.getMessage());
                j(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T xt(Manager manager, Class<T> cls, Bundle bundle) {
            Function<SparseArray<Object>, Object> functionJ;
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return null;
            }
            SparseArray<Object> sparseArray = xy4.b(3).g(9, cls).g(10, bundle).e(-99999987, 6).g(-99999985, cls).k().sparseArray();
            if (!(manager instanceof com.bytedance.sdk.openadsdk.api.cw) || (functionJ = ((com.bytedance.sdk.openadsdk.api.cw) manager).j(1)) == null) {
                return null;
            }
            return (T) functionJ.apply(sparseArray);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public TTAdNative createAdNative(Context context) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return null;
            }
            return new up(new AnonymousClass1(new SoftReference(context))).j();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getBiddingToken(AdSlot adSlot) {
            return getBiddingToken(adSlot, false, adSlot.getAdType() > 0 ? adSlot.getAdType() : adSlot.getNativeAdType());
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public <T> T getExtra(final Class<T> cls, final Bundle bundle) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return null;
            }
            if (this.j != null) {
                return (T) xt(this.j, cls, bundle);
            }
            call(new xt<Manager>() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.4
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Manager manager) {
                    cw.xt(cw.this.j, cls, bundle);
                }
            }, 6);
            return null;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getPluginVersion() {
            return this.j != null ? this.j.values().stringValue(12) : "";
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getSDKVersion() {
            return "7.0.1.2";
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public int getThemeStatus() {
            if (this.j != null) {
                return this.j.values().intValue(11);
            }
            return 0;
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public Bundle handleEvent(Bundle bundle) {
            Function<SparseArray<Object>, Object> functionJ;
            ValueSet valueSetK = xy4.a().g(20, bundle).e(-99999987, 19).g(-99999985, Bundle.class).k();
            if ((this.j instanceof com.bytedance.sdk.openadsdk.api.cw) && (functionJ = ((com.bytedance.sdk.openadsdk.api.cw) this.j).j(1)) != null) {
                Object objApply = functionJ.apply(valueSetK.sparseArray());
                if (objApply instanceof Bundle) {
                    return (Bundle) objApply;
                }
            }
            return null;
        }

        protected Object j(Object obj) {
            return obj;
        }

        protected void j(Throwable th) {
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void register(final Object obj) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return;
            }
            call(new xt<Manager>() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.2
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Manager manager) {
                    Function<SparseArray<Object>, Object> functionJ;
                    SparseArray<Object> sparseArray = xy4.b(2).g(8, cw.this.j(obj)).e(-99999987, 4).g(-99999985, Void.class).k().sparseArray();
                    if (!(manager instanceof com.bytedance.sdk.openadsdk.api.cw) || (functionJ = ((com.bytedance.sdk.openadsdk.api.cw) manager).j(1)) == null) {
                        return;
                    }
                    functionJ.apply(sparseArray);
                }
            }, 4);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void requestPermissionIfNecessary(final Context context) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return;
            }
            call(new xt<Manager>() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.5
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Manager manager) {
                    Function<SparseArray<Object>, Object> functionJ;
                    SparseArray<Object> sparseArray = xy4.b(2).g(7, context).e(-99999987, 3).g(-99999985, Void.class).k().sparseArray();
                    if (!(manager instanceof com.bytedance.sdk.openadsdk.api.cw) || (functionJ = ((com.bytedance.sdk.openadsdk.api.cw) manager).j(1)) == null) {
                        return;
                    }
                    functionJ.apply(sparseArray);
                }
            }, 3);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void setThemeStatus(final int i) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return;
            }
            call(new xt<Manager>() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.6
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Manager manager) {
                    Function<SparseArray<Object>, Object> functionJ;
                    ValueSet valueSetK = xy4.a().e(11, i).e(-99999987, 1).g(-99999985, Void.class).k();
                    if (!(manager instanceof com.bytedance.sdk.openadsdk.api.cw) || (functionJ = ((com.bytedance.sdk.openadsdk.api.cw) manager).j(1)) == null) {
                        return;
                    }
                    functionJ.apply(valueSetK.sparseArray());
                }
            }, 1);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public boolean tryShowInstallDialogWhenExit(Activity activity, ExitInstallListener exitInstallListener) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return false;
            }
            HashMap map = new HashMap();
            map.put("activity", activity);
            map.put(TTDownloadField.TT_EXIT_INSTALL_LISTENER, new com.bytedance.sdk.openadsdk.i.j.xt.j(exitInstallListener));
            Object objApply = com.bytedance.sdk.openadsdk.downloadnew.cw.j(TTAppContextHolder.getContext()).apply(xy4.b(2).g(0, map).e(-99999987, 0).g(-99999985, Boolean.class).k().sparseArray());
            if (objApply == null) {
                return false;
            }
            return ((Boolean) objApply).booleanValue();
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public void unregister(final Object obj) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return;
            }
            call(new xt<Manager>() { // from class: com.bytedance.sdk.openadsdk.api.j.cw.3
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Manager manager) {
                    Function<SparseArray<Object>, Object> functionJ;
                    Object xtVar = obj;
                    if (com.bytedance.sdk.openadsdk.p.xt.j(xtVar)) {
                        xtVar = new com.bytedance.sdk.openadsdk.p.xt(obj);
                    }
                    SparseArray<Object> sparseArray = xy4.b(2).g(8, xtVar).e(-99999987, 5).g(-99999985, Void.class).k().sparseArray();
                    if (!(manager instanceof com.bytedance.sdk.openadsdk.api.cw) || (functionJ = ((com.bytedance.sdk.openadsdk.api.cw) manager).j(1)) == null) {
                        return;
                    }
                    functionJ.apply(sparseArray);
                }
            }, 5);
        }

        @Override // com.bytedance.sdk.openadsdk.TTAdManager
        public String getBiddingToken(AdSlot adSlot, boolean z, int i) {
            Function<SparseArray<Object>, Object> functionJ;
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return null;
            }
            if (i <= 0) {
                i = adSlot.getAdType() > 0 ? adSlot.getAdType() : adSlot.getNativeAdType();
            }
            ValueSet valueSetK = xy4.j(com.bytedance.sdk.openadsdk.i.j.cw.xt.j(adSlot)).i(13, z).e(14, i).e(-99999987, 2).g(-99999985, String.class).k();
            if ((this.j instanceof com.bytedance.sdk.openadsdk.api.cw) && (functionJ = ((com.bytedance.sdk.openadsdk.api.cw) this.j).j(1)) != null) {
                Object objApply = functionJ.apply(valueSetK.sparseArray());
                if (objApply instanceof String) {
                    return (String) objApply;
                }
            }
            return null;
        }

        public void j(boolean z) {
            this.xt = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Manager manager) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return;
            }
            this.j = manager;
            if (this.j != null) {
                Iterator<WeakReference<xt<Manager>>> it = this.cw.iterator();
                while (it.hasNext()) {
                    WeakReference<xt<Manager>> next = it.next();
                    xt<Manager> xtVar = next != null ? next.get() : null;
                    if (xtVar != null) {
                        xtVar.j(manager);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(xt<Manager> xtVar) {
            if (com.bytedance.sdk.openadsdk.api.up.j()) {
                return;
            }
            this.cw.add(new WeakReference<>(xtVar));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.api.j$j, reason: collision with other inner class name */
    private static abstract class AbstractC0305j<T> {
        private AbstractC0305j() {
        }

        abstract void j(xt<T> xtVar, int i);
    }

    private class r implements Function<SparseArray<Object>, Object> {
        private r() {
        }

        @Override // java.util.function.Function
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Object apply(SparseArray<Object> sparseArray) {
            SparseArray sparseArray2;
            if (sparseArray == null || (sparseArray2 = (SparseArray) xy4.j(sparseArray).k().objectValue(-99999979, SparseArray.class)) == null) {
                return null;
            }
            ValueSet valueSetK = xy4.j(sparseArray2).k();
            j.this.xt(xk5.a().b(valueSetK.intValue(-999900)).d(valueSetK.stringValue(-999901)).e(valueSetK.booleanValue(-999903)).c(xy4.j((SparseArray) valueSetK.objectValue(-999902, SparseArray.class)).k()).f());
            return null;
        }
    }

    private interface xt<T> {
        void j(T t);
    }

    protected abstract com.bytedance.sdk.openadsdk.cw.cw cw();

    public void j(final Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        if (com.bytedance.sdk.openadsdk.api.up.j()) {
            if (initCallback != null) {
                initCallback.fail(4209, "init csj sdk fail, that only support android os >= android 7.0（API-24）");
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.cw.r.j().j(cw());
        if (xt(context, adConfig, initCallback)) {
            this.j = initCallback;
            final xy4 xy4VarJ = xy4.j(com.bytedance.sdk.openadsdk.i.j.cw.j.j(adConfig));
            xy4VarJ.f(1, SystemClock.elapsedRealtime());
            xy4VarJ.h(5, "main");
            xy4VarJ.i(4, true);
            xy4VarJ.e(6, 999);
            xy4VarJ.e(10, 7012);
            xy4VarJ.h(11, "7.0.1.2");
            xy4VarJ.h(12, "com.byted.pangle");
            xy4VarJ.i(14, true);
            xy4VarJ.g(16, com.bytedance.sdk.openadsdk.cw.r.j());
            xy4VarJ.g(17, com.bytedance.sdk.openadsdk.mi.j.j().xt());
            Thread threadCurrentThread = Thread.currentThread();
            xy4VarJ.h(2, threadCurrentThread.getName());
            xy4VarJ.e(3, threadCurrentThread.getPriority());
            xy4VarJ.g(15, new r());
            xy4VarJ.g(8301, new MediationInitCLassLoader());
            if (!j(context, xy4VarJ)) {
                com.bytedance.sdk.openadsdk.mi.j.j().j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.xt(context, xy4VarJ);
                    }
                });
            }
            xt().j(true);
        }
    }

    protected void j(Result result) {
    }

    public abstract boolean j();

    public abstract boolean j(Context context, xy4 xy4Var);

    public abstract cw xt();

    public abstract void xt(Context context, xy4 xy4Var);

    /* JADX INFO: Access modifiers changed from: protected */
    public void xt(Result result) {
        j(result);
        if (result.isSuccess()) {
            m.xt("_tt_ad_sdk_", "init sdk success ");
            TTAdSdk.InitCallback initCallback = this.j;
            if (initCallback != null) {
                initCallback.success();
            }
        } else {
            m.up("_tt_ad_sdk_", "int sdk failed, code: " + result.code() + ", message: " + result.message());
            TTAdSdk.InitCallback initCallback2 = this.j;
            if (initCallback2 != null) {
                initCallback2.fail(result.code(), result.message() != null ? result.message() : "");
            }
        }
        this.j = null;
    }

    protected boolean xt(Context context, AdConfig adConfig, TTAdSdk.InitCallback initCallback) {
        return false;
    }

    private static class up extends com.bytedance.sdk.openadsdk.i.j.j {
        private AbstractC0305j<Loader> j;

        up(AbstractC0305j<Loader> abstractC0305j) {
            this.j = abstractC0305j;
        }

        private void j(xt<Loader> xtVar, int i) {
            m.xt("_tt_ad_sdk_", "load ad slot type: ".concat(String.valueOf(i)));
            this.j.j(xtVar, i);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void ae(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.9
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(5, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).i(2, true).g(1, function).k(), null);
                }
            }, 5);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void cw(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.4
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(9, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).g(1, function).k(), null);
                }
            }, 9);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void g(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.2
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(1, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).i(2, true).g(1, function).k(), null);
                }
            }, 1);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void m(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.8
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(8, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).g(1, function).k(), null);
                }
            }, 8);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void r(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.5
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(1, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).g(1, function).k(), null);
                }
            }, 1);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void tl(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.10
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(9, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).i(2, true).g(1, function).k(), null);
                }
            }, 9);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void up(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.7
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(7, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).g(1, function).k(), null);
                }
            }, 7);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void xt(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.3
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(6, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).g(1, function).k(), null);
                }
            }, 6);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void j(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.1
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(5, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).g(1, function).k(), null);
                }
            }, 5);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public void j(final ValueSet valueSet, final Function<SparseArray<Object>, Object> function, final int i) {
            j(new xt<Loader>() { // from class: com.bytedance.sdk.openadsdk.api.j.up.6
                @Override // com.bytedance.sdk.openadsdk.api.j.xt
                public void j(Loader loader) {
                    ValueSet valueSet2 = valueSet;
                    loader.load(3, xy4.j(valueSet2 != null ? valueSet2.sparseArray() : new SparseArray<>()).e(3, i).g(1, function).k(), null);
                }
            }, 3);
        }

        @Override // com.bytedance.sdk.openadsdk.i.j.j
        public Pair<Integer, String> j(Exception exc) {
            m.r("_tt_ad_sdk_", "Load ad failed: " + exc.getMessage());
            if ((exc instanceof IllegalStateException) && "广告SDK未Ready, 请在load(请求广告）之前，先调用init and start方法，以避免无法请求广告".equals(exc.getMessage())) {
                return new Pair<>(4208, exc.getMessage());
            }
            return new Pair<>(Integer.valueOf(TTAdConstant.INIT_FAILED_CREATE_INVOKE_FAILED), "Load ad failed: " + exc.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j(Manager manager) {
        m.xt("_tt_ad_sdk_", "update manager");
        xt().j(manager);
        xt().register(com.bytedance.sdk.openadsdk.cw.r.j());
    }
}
