package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.memleaksdk.monitor.internal.bx;
import com.vivo.push.PushClientConstants;
import defpackage.e31;
import defpackage.pn1;
import java.lang.ref.PhantomReference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import org.android.agoo.common.AgooConstants;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ak {
    public static final ak A;
    public static final ak B;
    public static final ak C;
    public static final ak D;
    public static final ak E;
    public static final ak F;
    public static final ak G;
    public static final ak H;
    public static final ak I;
    public static final ak J;
    public static final ak K;
    public static final ak L;
    public static final ak M;
    public static final ak N;
    public static final ak O;
    public static final ak P;
    public static final ak Q;
    public static final ak R;
    public static final ak S;
    public static final ak T;
    public static final ak U;
    public static final ak V;
    public static final ak W;
    public static final ak X;
    public static final ak Y;
    public static final ak Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f8385a;
    public static final ak aa;
    public static final ak ab;
    public static final ak ac;
    public static final ak ad;
    public static final ak ae;
    public static final ak af;
    public static final ak ag;
    public static final ak ah;
    public static final ak ai;
    public static final ak aj;
    public static final ak ak;
    public static final ak al;
    public static final ak am;
    public static final ak an;
    public static final v ao;
    private static final /* synthetic */ ak[] ap;
    private static final e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> aq;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ak f8386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ak f8387c;
    public static final ak d;
    public static final ak e;
    public static final ak f;
    public static final ak g;
    public static final ak h;
    public static final ak i;
    public static final ak j;
    public static final ak k;
    public static final ak l;
    public static final ak m;
    public static final ak n;
    public static final ak o;
    public static final ak p;
    public static final ak q;
    public static final ak r;
    public static final ak s;
    public static final ak t;
    public static final ak u;
    public static final ak v;
    public static final ak w;
    public static final ak x;
    public static final ak y;
    public static final ak z;

    public static final class v {

        static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.au, Boolean> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ e31 f8453a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e31 e31Var) {
                super(1);
                this.f8453a = e31Var;
            }

            public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.au auVar) {
                pn1.f(auVar, "graph");
                return ((Boolean) this.f8453a.invoke(com.efs.sdk.memleaksdk.monitor.internal.aj.f8381c.a(auVar))).booleanValue();
            }

            @Override // defpackage.e31
            public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.au auVar) {
                return Boolean.valueOf(a(auVar));
            }
        }

        private v() {
        }

        public /* synthetic */ v(byte b2) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.efs.sdk.memleaksdk.monitor.internal.bn b(v vVar, String str, String str2, String str3, e31 e31Var, int i) {
            if ((i & 4) != 0) {
                str3 = "";
            }
            if ((i & 8) != 0) {
                e31Var = ak.aq;
            }
            return vVar.b(str, str2, str3, e31Var);
        }

        public final List<bw> a() {
            v vVar = ak.ao;
            EnumSet enumSetAllOf = EnumSet.allOf(ak.class);
            pn1.e(enumSetAllOf, "EnumSet.allOf(AndroidRef…enceMatchers::class.java)");
            return vVar.a(enumSetAllOf);
        }

        public final List<bw> a(Set<? extends ak> set) {
            pn1.f(set, "referenceMatchers");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                ((ak) it.next()).a(arrayList);
            }
            return arrayList;
        }

        public final com.efs.sdk.memleaksdk.monitor.internal.bn b(String str, String str2, String str3, e31<? super com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> e31Var) {
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            pn1.f(str2, "fieldName");
            pn1.f(str3, "description");
            pn1.f(e31Var, "patternApplies");
            return a(new bx.b(str, str2), str3, e31Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.efs.sdk.memleaksdk.monitor.internal.bn a(v vVar, String str, String str2, String str3, e31 e31Var, int i) {
            if ((i & 4) != 0) {
                str3 = "";
            }
            if ((i & 8) != 0) {
                e31Var = ak.aq;
            }
            return vVar.a(str, str2, str3, e31Var);
        }

        public final com.efs.sdk.memleaksdk.monitor.internal.bn a(String str, String str2, String str3, e31<? super com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> e31Var) {
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            pn1.f(str2, "fieldName");
            pn1.f(str3, "description");
            pn1.f(e31Var, "patternApplies");
            return a(new bx.e(str, str2), str3, e31Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.efs.sdk.memleaksdk.monitor.internal.bn a(v vVar, String str, String str2, e31 e31Var, int i) {
            if ((i & 2) != 0) {
                str2 = "";
            }
            if ((i & 4) != 0) {
                e31Var = ak.aq;
            }
            return vVar.a(str, str2, (e31<? super com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean>) e31Var);
        }

        public final com.efs.sdk.memleaksdk.monitor.internal.bn a(String str, String str2, e31<? super com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> e31Var) {
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            pn1.f(str2, "description");
            pn1.f(e31Var, "patternApplies");
            return a(new bx.d(str), str2, e31Var);
        }

        private final com.efs.sdk.memleaksdk.monitor.internal.bn a(bx bxVar, String str, e31<? super com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> e31Var) {
            return new com.efs.sdk.memleaksdk.monitor.internal.bn(bxVar, str, new a(e31Var));
        }

        public final com.efs.sdk.memleaksdk.monitor.internal.be a(String str, String str2) {
            pn1.f(str, PushClientConstants.TAG_CLASS_NAME);
            pn1.f(str2, "fieldName");
            return new com.efs.sdk.memleaksdk.monitor.internal.be(new bx.b(str, str2));
        }

        public final com.efs.sdk.memleaksdk.monitor.internal.be a(String str) {
            pn1.f(str, "threadName");
            return new com.efs.sdk.memleaksdk.monitor.internal.be(new bx.c(str));
        }
    }

    static {
        byte b2 = 0;
        ak akVar = new ak("IREQUEST_FINISH_CALLBACK", b2) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.af

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8399a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 29;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.app.Activity$1", "this$0", "Android Q added a new android.app.IRequestFinishCallback$Stub class. android.app.Activity creates an implementation of that interface as an anonymous subclass. That anonymous subclass has a reference to the activity. Another process is keeping the android.app.IRequestFinishCallback$Stub reference alive long after Activity.onDestroyed() has been called, causing the activity to leak. Fix: You can \"fix\" this leak by overriding Activity.onBackPressed() and calling Activity.finishAfterTransition(); instead of super if the activity is task root and the fragment stack is empty. Tracked here: https://issuetracker.google.com/issues/139738913", a.f8399a));
            }
        };
        f8385a = akVar;
        ak akVar2 = new ak("ACTIVITY_CLIENT_RECORD__NEXT_IDLE", 1) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.f

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8437a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 19 <= i && 27 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.app.ActivityThread$ActivityClientRecord", "nextIdle", "Android AOSP sometimes keeps a reference to a destroyed activity as a nextIdle client record in the android.app.ActivityThread.mActivities map. Not sure what's going on there, input welcome.", a.f8437a));
            }
        };
        f8386b = akVar2;
        ak akVar3 = new ak("SPAN_CONTROLLER", 2) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bc

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8419a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class b extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final b f8420a = new b();

                b() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                List<bw> list2 = list;
                v vVar = ak.ao;
                list2.add(vVar.b("android.widget.Editor$SpanController", "this$0", "Editor inserts a special span, which has a reference to the EditText. That span is a NoCopySpan, which makes sure it gets dropped when creating a new SpannableStringBuilder from a given CharSequence. TextView.onSaveInstanceState() does a copy of its mText before saving it in the bundle. Prior to KitKat, that copy was done using the SpannableString constructor, instead of SpannableStringBuilder. The SpannableString constructor does not drop NoCopySpan spans. So we end up with a saved state that holds a reference to the textview and therefore the entire view hierarchy & activity context. Fix: https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b . To fix this, you could override TextView.onSaveInstanceState(), and then use reflection to access TextView.SavedState.mText and clear the NoCopySpan spans.", a.f8419a));
                list2.add(vVar.b("android.widget.Editor$EasyEditSpanController", "this$0", "Editor inserts a special span, which has a reference to the EditText. That span is a NoCopySpan, which makes sure it gets dropped when creating a new SpannableStringBuilder from a given CharSequence. TextView.onSaveInstanceState() does a copy of its mText before saving it in the bundle. Prior to KitKat, that copy was done using the SpannableString constructor, instead of SpannableStringBuilder. The SpannableString constructor does not drop NoCopySpan spans. So we end up with a saved state that holds a reference to the textview and therefore the entire view hierarchy & activity context. Fix: https://github.com/android/platform_frameworks_base/commit/af7dcdf35a37d7a7dbaad7d9869c1c91bce2272b . To fix this, you could override TextView.onSaveInstanceState(), and then use reflection to access TextView.SavedState.mText and clear the NoCopySpan spans.", b.f8420a));
            }
        };
        f8387c = akVar3;
        ak akVar4 = new ak("MEDIA_SESSION_LEGACY_HELPER__SINSTANCE", 3) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aq

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8406a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 21;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.media.session.MediaSessionLegacyHelper", "sInstance", "MediaSessionLegacyHelper is a static singleton that is lazily instantiated and keeps a reference to the context it's given the first time MediaSessionLegacyHelper.getHelper() is called. This leak was introduced in android-5.0.1_r1 and fixed in Android 5.1.0_r1 by calling context.getApplicationContext(). Fix: https://github.com/android/platform_frameworks_base/commit/9b5257c9c99c4cb541d8e8e78fb04f008b1a9091 To fix this, you could call MediaSessionLegacyHelper.getHelper() early in Application.onCreate() and pass it the application context.", a.f8406a));
            }
        };
        d = akVar4;
        ak akVar5 = new ak("TEXT_LINE__SCACHED", 4) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bj

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8427a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 22;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.text.TextLine", "sCached", "TextLine.sCached is a pool of 3 TextLine instances. TextLine.recycle() has had at least two bugs that created memory leaks by not correctly clearing the recycled TextLine instances. The first was fixed in android-5.1.0_r1: https://github.com/android/platform_frameworks_base/commit/893d6fe48d37f71e683f722457bea646994a10 The second was fixed, not released yet: https://github.com/android/platform_frameworks_base/commit/b3a9bc038d3a218b1dbdf7b5668e3d6c12be5e To fix this, you could access TextLine.sCached and clear the pool every now and then (e.g. on activity destroy).", a.f8427a));
            }
        };
        e = akVar5;
        ak akVar6 = new ak("BLOCKING_QUEUE", 5) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.p
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(v.b(ak.ao, "android.os.Message", MapBundleKey.MapObjKey.OBJ_SL_OBJ, "A thread waiting on a blocking queue will leak the last dequeued object as a stack local reference. So when a HandlerThread becomes idle, it keeps a local reference to the last message it received. That message then gets recycled and can be used again. As long as all messages are recycled after being used, this won't be a problem, because these references are cleared when being recycled. However, dialogs create template Message instances to be copied when a message needs to be sent. These Message templates holds references to the dialog listeners, which most likely leads to holding a reference onto the activity in some way. Dialogs never recycle their template Message, assuming these Message instances will get GCed when the dialog is GCed. The combination of these two things creates a high potential for memory leaks as soon as you use dialogs. These memory leaks might be temporary, but some handler threads sleep for a long time. To fix this, you could post empty messages to the idle handler threads from time to time. This won't be easy because you cannot access all handler threads, but a library that is widely used should consider doing this for its own handler threads. This leaks has been shown to happen in both Dalvik and ART.", null, 8));
            }
        };
        f = akVar6;
        ak akVar7 = new ak("INPUT_METHOD_MANAGER_IS_TERRIBLE", 6) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ad

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8391a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 15 <= i && 27 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class b extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final b f8392a = new b();

                b() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 15 <= i && 27 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class c extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final c f8393a = new c();

                c() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 15 <= i && 27 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class d extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final d f8394a = new d();

                d() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "HUAWEI") && 23 <= (i = ajVar.f8383b) && 28 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class e extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final e f8395a = new e();

                e() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 15 <= i && 28 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class f extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final f f8396a = new f();

                f() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 28;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class g extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final g f8397a = new g();

                g() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 28 <= i && 29 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                List<bw> list2 = list;
                v vVar = ak.ao;
                list2.add(vVar.b("android.view.inputmethod.InputMethodManager", "mNextServedView", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", a.f8391a));
                list2.add(vVar.b("android.view.inputmethod.InputMethodManager", "mServedView", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", b.f8392a));
                list2.add(vVar.b("android.view.inputmethod.InputMethodManager", "mServedInputConnection", "When we detach a view that receives keyboard input, the InputMethodManager leaks a reference to it until a new view asks for keyboard input. Tracked here: https://code.google.com/p/android/issues/detail?id=171190 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", c.f8393a));
                list2.add(vVar.b("android.view.inputmethod.InputMethodManager", "mLastSrvView", "HUAWEI added a mLastSrvView field to InputMethodManager that leaks a reference to the last served view.", d.f8394a));
                list2.add(vVar.b("android.view.inputmethod.InputMethodManager", "mCurRootView", "The singleton InputMethodManager is holding a reference to mCurRootView long after the activity has been destroyed. Observed on ICS MR1: https://github.com/square/leakcanary/issues/1#issuecomment-100579429 Hack: https://gist.github.com/pyricau/4df64341cc978a7de414", e.f8395a));
                list2.add(vVar.b("android.view.inputmethod.InputMethodManager", "mImeInsetsConsumer", "Android Q Beta has a leak where InputMethodManager.mImeInsetsConsumer isn't set to\nnull when the activity is destroyed.", f.f8396a));
                list2.add(vVar.b("android.view.inputmethod.InputMethodManager", "mCurrentInputConnection", "In Android Q Beta InputMethodManager keeps its EditableInputConnection after the\nactivity has been destroyed.", g.f8397a));
            }
        };
        g = akVar7;
        ak akVar8 = new ak("LAYOUT_TRANSITION", 7) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ag

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8400a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 14 <= i && 22 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.animation.LayoutTransition$1", "val$parent", "LayoutTransition leaks parent ViewGroup through ViewTreeObserver.OnPreDrawListener When triggered, this leaks stays until the window is destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=171830", a.f8400a));
            }
        };
        h = akVar8;
        ak akVar9 = new ak("SPELL_CHECKER_SESSION", 8) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bf

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8423a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 16 <= i && 24 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.view.textservice.SpellCheckerSession$1", "this$0", "SpellCheckerSessionListenerImpl.mHandler is leaking destroyed Activity when the SpellCheckerSession is closed before the service is connected. Tracked here: https://code.google.com/p/android/issues/detail?id=172542", a.f8423a));
            }
        };
        i = akVar9;
        ak akVar10 = new ak("SPELL_CHECKER", 9) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.be

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8422a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 22;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.widget.SpellChecker$1", "this$0", "SpellChecker holds on to a detached view that points to a destroyed activity. mSpellRunnable is being enqueued, and that callback should be removed when  closeSession() is called. Maybe closeSession() wasn't called, or maybe it was  called after the view was detached.", a.f8422a));
            }
        };
        j = akVar10;
        ak akVar11 = new ak("ACTIVITY_CHOOSE_MODEL", 10) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.e

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8436a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 15 <= i && 22 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                List<bw> list2 = list;
                v vVar = ak.ao;
                list2.add(vVar.b("androidx.appcompat.internal.widget.ActivityChooserModel", "mActivityChoserModelPolicy", "ActivityChooserModel holds a static reference to the last set ActivityChooserModelPolicy which can be an activity context. Tracked here: https://code.google.com/p/android/issues/detail?id=172659 Hack: https://gist.github.com/andaag/b05ab66ed0f06167d6e0", a.f8436a));
                list2.add(v.b(vVar, "android.widget.ActivityChooserModel", "mActivityChoserModelPolicy", "ActivityChooserModel holds a static reference to the last set ActivityChooserModelPolicy which can be an activity context. Tracked here: https://code.google.com/p/android/issues/detail?id=172659 Hack: https://gist.github.com/andaag/b05ab66ed0f06167d6e0", null, 8));
            }
        };
        k = akVar11;
        ak akVar12 = new ak("MEDIA_PROJECTION_CALLBACK", 11) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ao

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8404a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 22 <= i && 28 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.media.projection.MediaProjection$MediaProjectionCallback", "this$0", "MediaProjectionCallback is held by another process, and holds on to MediaProjection\nwhich has an activity as its context.", a.f8404a));
            }
        };
        l = akVar12;
        ak akVar13 = new ak("SPEECH_RECOGNIZER", 12) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bd

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8421a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b < 21;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.speech.SpeechRecognizer$InternalListener", "this$0", "Prior to Android 5, SpeechRecognizer.InternalListener was a non static inner class and leaked the SpeechRecognizer which leaked an activity context. Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit /b37866db469e81aca534ff6186bdafd44352329b", a.f8421a));
            }
        };
        m = akVar13;
        ak akVar14 = new ak("ACCOUNT_MANAGER", 13) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.d

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8435a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 27;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.accounts.AccountManager$AmsTask$Response", "this$1", "AccountManager$AmsTask$Response is a stub and is held in memory by native code, probably because the reference to the response in the other process hasn't been cleared. AccountManager$AmsTask is holding on to the activity reference to use for launching a new sub- Activity. Tracked here: https://code.google.com/p/android/issues/detail?id=173689 Fix: Pass a null activity reference to the AccountManager methods and then deal with the returned future to to get the result and correctly start an activity when it's available.", a.f8435a));
            }
        };
        n = akVar14;
        ak akVar15 = new ak("MEDIA_SCANNER_CONNECTION", 14) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ap

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8405a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 22;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.media.MediaScannerConnection", "mContext", "The static method MediaScannerConnection.scanFile() takes an activity context but the service might not disconnect after the activity has been destroyed. Tracked here: https://code.google.com/p/android/issues/detail?id=173788 Fix: Create an instance of MediaScannerConnection yourself and pass in the application context. Call connect() and disconnect() manually.", a.f8405a));
            }
        };
        o = akVar15;
        ak akVar16 = new ak("USER_MANAGER__SINSTANCE", 15) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bn

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8431a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 18 <= i && 25 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.os.UserManager", "mContext", "UserManager has a static sInstance field that creates an instance and caches it the first time UserManager.get() is called. This instance is created with the outer context (which is an activity base context). Tracked here: https://code.google.com/p/android/issues/detail?id=173789 Introduced by: https://github.com/android/platform_frameworks_base/commit/27db46850b708070452c0ce49daf5f79503fbde6 Fix: trigger a call to UserManager.get() in Application.onCreate(), so that the UserManager instance gets cached with a reference to the application context.", a.f8431a));
            }
        };
        p = akVar16;
        ak akVar17 = new ak("APP_WIDGET_HOST_CALLBACKS", 16) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.i

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8440a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b < 22;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.appwidget.AppWidgetHost$Callbacks", "this$0", "android.appwidget.AppWidgetHost$Callbacks is a stub and is held in memory native code. The reference to the `mContext` was not being cleared, which caused the Callbacks instance to retain this reference Fixed in AOSP: https://github.com/android/platform_frameworks_base/commit/7a96f3c917e0001ee739b65da37b2fadec7d7765", a.f8440a));
            }
        };
        q = akVar17;
        ak akVar18 = new ak("AUDIO_MANAGER", 17) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.k

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8442a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 22;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.media.AudioManager$1", "this$0", "Prior to Android M, VideoView required audio focus from AudioManager and never abandoned it, which leaks the Activity context through the AudioManager. The root of the problem is that AudioManager uses whichever context it receives, which in the case of the VideoView example is an Activity, even though it only needs the application's context. The issue is fixed in Android M, and the AudioManager now uses the application's context. Tracked here: https://code.google.com/p/android/issues/detail?id=152173 Fix: https://gist.github.com/jankovd/891d96f476f7a9ce24e2", a.f8442a));
            }
        };
        r = akVar18;
        ak akVar19 = new ak("EDITTEXT_BLINK_MESSAGEQUEUE", 18) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.y

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8456a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 23;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.widget.Editor$Blink", "this$0", "The EditText Blink of the Cursor is implemented using a callback and Messages, which trigger the display of the Cursor. If an AlertDialog or DialogFragment that contains a blinking cursor is detached, a message is posted with a delay after the dialog has been closed and as a result leaks the Activity. This can be fixed manually by calling TextView.setCursorVisible(false) in the dismiss() method of the dialog. Tracked here: https://code.google.com/p/android/issues/detail?id=188551 Fixed in AOSP: https://android.googlesource.com/platform/frameworks/base/+/5b734f2430e9f26c769d6af8ea5645e390fcf5af%5E%21/", a.f8456a));
            }
        };
        s = akVar19;
        ak akVar20 = new ak("CONNECTIVITY_MANAGER__SINSTANCE", 19) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.t

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8452a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b <= 23;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.net.ConnectivityManager", "sInstance", "ConnectivityManager has a sInstance field that is set when the first ConnectivityManager instance is created. ConnectivityManager has a mContext field. When calling activity.getSystemService(Context.CONNECTIVITY_SERVICE) , the first ConnectivityManager instance is created with the activity context and stored in sInstance. That activity context then leaks forever. Until this is fixed, app developers can prevent this leak by making sure the ConnectivityManager is first created with an App Context. E.g. in some static init do: context.getApplicationContext().getSystemService(Context.CONNECTIVITY_SERVICE) Tracked here: https://code.google.com/p/android/issues/detail?id=198852 Introduced here: https://github.com/android/platform_frameworks_base/commit/e0bef71662d81caaaa0d7214fb0bef5d39996a69", a.f8452a));
            }
        };
        t = akVar20;
        ak akVar21 = new ak("ACCESSIBILITY_NODE_INFO__MORIGINALTEXT", 20) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.c

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8434a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 26 <= i && 27 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.view.accessibility.AccessibilityNodeInfo", "mOriginalText", "AccessibilityNodeInfo has a static sPool of AccessibilityNodeInfo. When AccessibilityNodeInfo instances are released back in the pool, AccessibilityNodeInfo.clear() does not clear the mOriginalText field, which causes spans to leak which in turns causes TextView.ChangeWatcher to leak and the whole view hierarchy. Introduced here: https://android.googlesource.com/platform/frameworks/base/+/193520e3dff5248ddcf8435203bf99d2ba667219%5E%21/core/java/android/view/accessibility/AccessibilityNodeInfo.java", a.f8434a));
            }
        };
        u = akVar21;
        ak akVar22 = new ak("ASSIST_STRUCTURE", 21) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.j

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8441a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 24 <= i && 29 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.app.assist.AssistStructure$ViewNodeText", "mText", "AssistStructure (google assistant / autofill) holds on to text spannables on the screen. TextView.ChangeWatcher and android.widget.Editor end up in spans and typically hold on to the view hierarchy", a.f8441a));
            }
        };
        v = akVar22;
        ak akVar23 = new ak("ACCESSIBILITY_ITERATORS", 22) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.a

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$a$a, reason: collision with other inner class name */
            static final class C0391a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0391a f8388a = new C0391a();

                C0391a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 27;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.widget.AccessibilityIterators$LineTextSegmentIterator", "mLayout", "AccessibilityIterators holds on to text layouts which can hold on to spans TextView.ChangeWatcher and android.widget.Editor end up in spans and typically hold on to the view hierarchy", C0391a.f8388a));
            }
        };
        w = akVar23;
        ak akVar24 = new ak("BIOMETRIC_PROMPT", 23) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.o

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8446a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 28;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.hardware.biometrics.BiometricPrompt", "mFingerprintManager", "BiometricPrompt holds on to a FingerprintManager which holds on to a destroyed activity.", a.f8446a));
            }
        };
        x = akVar24;
        ak akVar25 = new ak("MAGNIFIER", 24) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.al

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8402a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 28;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.widget.Magnifier$InternalPopupWindow", "mCallback", "android.widget.Magnifier.InternalPopupWindow registers a frame callback on android.view.ThreadedRenderer.SimpleRenderer which holds it as a native reference. android.widget.Editor$InsertionHandleView registers an OnOperationCompleteCallback on Magnifier.InternalPopupWindow. These references are held after the activity has been destroyed.", a.f8402a));
            }
        };
        y = akVar25;
        ak akVar26 = new ak("BACKDROP_FRAME_RENDERER__MDECORVIEW", 25) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.n

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8445a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 24 <= i && 26 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("com.android.internal.policy.BackdropFrameRenderer", "mDecorView", "When BackdropFrameRenderer.releaseRenderer() is called, there's an unknown case where mRenderer becomes null but mChoreographer doesn't and the thread doesn't stop and ends up leaking mDecorView which itself holds on to a destroyed activity", a.f8445a));
            }
        };
        z = akVar26;
        ak akVar27 = new ak("VIEWLOCATIONHOLDER_ROOT", 26) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bo

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8432a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 28;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.view.ViewGroup$ViewLocationHolder", "mRoot", "In Android P, ViewLocationHolder has an mRoot field that is not cleared in its clear() method. Introduced in https://github.com/aosp-mirror/platform_frameworks_base/commit/86b326012813f09d8f1de7d6d26c986a909d Bug report: https://issuetracker.google.com/issues/112792715", a.f8432a));
            }
        };
        A = akVar27;
        ak akVar28 = new ak("ACCESSIBILITY_NODE_ID_MANAGER", 27) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.b

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8416a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    int i = ajVar.f8383b;
                    return 28 <= i && 29 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.view.accessibility.AccessibilityNodeIdManager", "mIdsToViews", "Android Q Beta added AccessibilityNodeIdManager which stores all views from their\nonAttachedToWindow() call, until detached. Unfortunately it's possible to trigger\nthe view framework to call detach before attach (by having a view removing itself\nfrom its parent in onAttach, which then causes AccessibilityNodeIdManager to keep\nchildren view forever. Future releases of Q will hold weak references.", a.f8416a));
            }
        };
        B = akVar28;
        ak akVar29 = new ak("TEXT_TO_SPEECH", 28) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bk

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8428a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 24;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class b extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final b f8429a = new b();

                b() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 24;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                List<bw> list2 = list;
                v vVar = ak.ao;
                list2.add(vVar.b("android.speech.tts.TextToSpeech", "mContext", "TextToSpeech.shutdown() does not release its references to context objects. Furthermore, TextToSpeech instances cannot be garbage collected due to other process keeping the references, resulting the context objects leaked. Developers might be able to mitigate the issue by passing application context to TextToSpeech constructor. Tracked at: https://github.com/square/leakcanary/issues/1210 and https://issuetracker.google.com/issues/129250419", a.f8428a));
                list2.add(vVar.b("android.speech.tts.TtsEngines", "mContext", "TextToSpeech.shutdown() does not release its references to context objects. Furthermore, TextToSpeech instances cannot be garbage collected due to other process keeping the references, resulting the context objects leaked. Developers might be able to mitigate the issue by passing application context to TextToSpeech constructor. Tracked at: https://github.com/square/leakcanary/issues/1210 and https://issuetracker.google.com/issues/129250419", b.f8429a));
            }
        };
        C = akVar29;
        ak akVar30 = new ak("CONTROLLED_INPUT_CONNECTION_WRAPPER", 29) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.u
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(v.a(ak.ao, "android.view.inputmethod.InputMethodManager$ControlledInputConnectionWrapper", "ControlledInputConnectionWrapper is held by a global variable in native code. ", null, 4));
            }
        };
        D = akVar30;
        ak akVar31 = new ak("TOAST_TN", 30) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bm
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(v.a(ak.ao, "android.widget.Toast$TN", "Toast.TN is held by a global variable in native code due to an IPC call to show the toast.", null, 4));
            }
        };
        E = akVar31;
        ak akVar32 = new ak("APPLICATION_PACKAGE_MANAGER__HAS_SYSTEM_FEATURE_QUERY", 31) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.h

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8439a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return ajVar.f8383b == 29;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.app.ApplicationPackageManager$HasSystemFeatureQuery", "this$0", "In Android 11 DP 2 ApplicationPackageManager.HasSystemFeatureQuery was an inner class.\nIntroduced in https://cs.android.com/android/_/android/platform/frameworks/base/+/89608118192580ffca026b5dacafa637a556d578\nFixed in https://cs.android.com/android/_/android/platform/frameworks/base/+/1f771846c51148b7cb6283e6dc82a216ffaa5353\nRelated blog: https://dev.to/pyricau/beware-packagemanager-leaks-223g", a.f8439a));
            }
        };
        F = akVar32;
        ak akVar33 = new ak("SPEN_GESTURE_MANAGER", 32) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bg

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8424a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("com.samsung.android.smartclip.SpenGestureManager", "mContext", "SpenGestureManager has a static mContext field that leaks a reference to the activity. Yes, a STATIC mContext field.", a.f8424a));
            }
        };
        G = akVar33;
        ak akVar34 = new ak("CLIPBOARD_UI_MANAGER__SINSTANCE", 33) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.s

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8451a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 19 <= (i = ajVar.f8383b) && 21 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.sec.clipboard.ClipboardUIManager", "mContext", "ClipboardUIManager is a static singleton that leaks an activity context. Fix: trigger a call to ClipboardUIManager.getInstance() in Application.onCreate() , so that the ClipboardUIManager instance gets cached with a reference to the application context. Example: https://gist.github.com/cypressious/91c4fb1455470d803a602838dfcd5774", a.f8451a));
            }
        };
        H = akVar34;
        ak akVar35 = new ak("SEM_CLIPBOARD_MANAGER__MCONTEXT", 34) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ay

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8413a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 19 <= (i = ajVar.f8383b) && 28 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class b extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final b f8414a = new b();

                b() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 19 <= (i = ajVar.f8383b) && 28 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                List<bw> list2 = list;
                v vVar = ak.ao;
                list2.add(vVar.a("com.samsung.android.content.clipboard.SemClipboardManager$1", "SemClipboardManager inner classes are held by native references due to IPC calls ", a.f8413a));
                list2.add(vVar.a("com.samsung.android.content.clipboard.SemClipboardManager$3", "SemClipboardManager inner classes are held by native references due to IPC calls ", b.f8414a));
            }
        };
        I = akVar35;
        ak akVar36 = new ak("CLIPBOARD_EX_MANAGER", 35) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.r

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8448a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 23;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class b extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final b f8449a = new b();

                b() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 23;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            static final class c extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final c f8450a = new c();

                c() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 22;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                List<bw> list2 = list;
                v vVar = ak.ao;
                list2.add(vVar.b("android.sec.clipboard.ClipboardExManager", "mContext", "android.sec.clipboard.ClipboardExManager$IClipboardDataPasteEventImpl$1 is a native callback that holds IClipboardDataPasteEventImpl which holds ClipboardExManager which has a destroyed activity as mContext", a.f8448a));
                list2.add(vVar.b("android.sec.clipboard.ClipboardExManager", "mPersonaManager", "android.sec.clipboard.ClipboardExManager$IClipboardDataPasteEventImpl$1 is a native callback that holds IClipboardDataPasteEventImpl which holds ClipboardExManager which holds PersonaManager which has a destroyed activity as mContext", b.f8449a));
                list2.add(vVar.b("android.widget.TextView$IClipboardDataPasteEventImpl", "this$0", "TextView$IClipboardDataPasteEventImpl$1 is held by a native ref, and IClipboardDataPasteEventImpl ends up leaking a detached textview", c.f8450a));
            }
        };
        J = akVar36;
        ak akVar37 = new ak("SEM_EMERGENCY_MANAGER__MCONTEXT", 36) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.az

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8415a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 19 <= (i = ajVar.f8383b) && 24 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("com.samsung.android.emergencymode.SemEmergencyManager", "mContext", "SemEmergencyManager is a static singleton that leaks a DecorContext. Fix: https://gist.github.com/jankovd/a210460b814c04d500eb12025902d60d", a.f8415a));
            }
        };
        K = akVar37;
        ak akVar38 = new ak("SEM_PERSONA_MANAGER", 37) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ba

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8417a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 24;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(v.b(ak.ao, "com.samsung.android.knox.SemPersonaManager", "mContext", null, a.f8417a, 4));
            }
        };
        L = akVar38;
        ak akVar39 = new ak("SEM_APP_ICON_SOLUTION", 38) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ax

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8412a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 28 <= (i = ajVar.f8383b) && 29 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(v.b(ak.ao, "android.app.SemAppIconSolution", "mContext", null, a.f8412a, 4));
            }
        };
        M = akVar39;
        ak akVar40 = new ak("AW_RESOURCE__SRESOURCES", 39) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.m

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8444a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(v.a(ak.ao, "com.android.org.chromium.android_webview.AwResource", "sResources", null, a.f8444a, 4));
            }
        };
        N = akVar40;
        ak akVar41 = new ak("TEXT_VIEW__MLAST_HOVERED_VIEW", 40) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bl

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8430a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 19 <= (i = ajVar.f8383b) && 29 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.widget.TextView", "mLastHoveredView", "mLastHoveredView is a static field in TextView that leaks the last hovered view.", a.f8430a));
            }
        };
        O = akVar41;
        ak akVar42 = new ak("PERSONA_MANAGER", 41) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.at

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8409a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.os.PersonaManager", "mContext", "android.app.LoadedApk.mResources has a reference to android.content.res.Resources.mPersonaManager which has a reference to android.os.PersonaManager.mContext which is an activity.", a.f8409a));
            }
        };
        P = akVar42;
        ak akVar43 = new ak("RESOURCES__MCONTEXT", 42) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aw

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8411a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.content.res.Resources", "mContext", "In AOSP the Resources class does not have a context. Here we have ZygoteInit.mResources (static field) holding on to a Resources instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issue-74450184", a.f8411a));
            }
        };
        Q = akVar43;
        ak akVar44 = new ak("VIEW_CONFIGURATION__MCONTEXT", 43) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bp

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8433a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.view.ViewConfiguration", "mContext", "In AOSP the ViewConfiguration class does not have a context. Here we have ViewConfiguration.sConfigurations (static field) holding on to a ViewConfiguration instance that has a context that is the activity. Observed here: https://github.com/square/leakcanary/issues/1#issuecomment-100324683", a.f8433a));
            }
        };
        R = akVar44;
        ak akVar45 = new ak("AUDIO_MANAGER__MCONTEXT_STATIC", 44) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.l

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8443a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.media.AudioManager", "mContext_static", "Samsung added a static mContext_static field to AudioManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/32", a.f8443a));
            }
        };
        S = akVar45;
        ak akVar46 = new ak("ACTIVITY_MANAGER_MCONTEXT", 45) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.g

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8438a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 22 <= (i = ajVar.f8383b) && 23 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.app.ActivityManager", "mContext", "Samsung added a static mContext field to ActivityManager, holds a reference to the activity. Observed here: https://github.com/square/leakcanary/issues/177 Fix in comment: https://github.com/square/leakcanary/issues/177#issuecomment-222724283", a.f8438a));
            }
        };
        T = akVar46;
        ak akVar47 = new ak("STATIC_MTARGET_VIEW", 46) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bh

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8425a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && ajVar.f8383b == 27;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.widget.TextView", "mTargetView", "Samsung added a static mTargetView field to TextView which holds on to detached views.", a.f8425a));
            }
        };
        U = akVar47;
        ak akVar48 = new ak("MULTI_WINDOW_DECOR_SUPPORT__MWINDOW", 47) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ar

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8407a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "samsung") && 26 <= (i = ajVar.f8383b) && 29 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("com.android.internal.policy.MultiWindowDecorSupport", "mWindow", "DecorView isn't leaking but its mDecorViewSupport field holds\na MultiWindowDecorSupport which has a mWindow field which holds a leaking PhoneWindow.\nDecorView.mDecorViewSupport doesn't exist in AOSP.\nFiled here: https://github.com/square/leakcanary/issues/1819", a.f8407a));
            }
        };
        V = akVar48;
        ak akVar49 = new ak("GESTURE_BOOST_MANAGER", 48) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ac

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8390a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "HUAWEI") && 24 <= (i = ajVar.f8383b) && 25 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.gestureboost.GestureBoostManager", "mContext", "GestureBoostManager is a static singleton that leaks an activity context. Fix: https://github.com/square/leakcanary/issues/696#issuecomment-296420756", a.f8390a));
            }
        };
        W = akVar49;
        ak akVar50 = new ak("BUBBLE_POPUP_HELPER__SHELPER", 49) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.q

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8447a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "LGE") && 19 <= (i = ajVar.f8383b) && 22 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.widget.BubblePopupHelper", "sHelper", "A static helper for EditText bubble popups leaks a reference to the latest focused view.", a.f8447a));
            }
        };
        X = akVar50;
        ak akVar51 = new ak("LGCONTEXT__MCONTEXT", 50) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ak

            /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.ak$ak$a */
            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8401a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "LGE") && ajVar.f8383b == 21;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("com.lge.systemservice.core.LGContext", "mContext", "LGContext is a static singleton that leaks an activity context.", a.f8401a));
            }
        };
        Y = akVar51;
        ak akVar52 = new ak("SMART_COVER_MANAGER", 51) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bb

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8418a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "LGE") && ajVar.f8383b == 27;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("com.lge.systemservice.core.SmartCoverManager", "mContext", "SmartCoverManager$CallbackRegister is a callback held by a native ref, and SmartCoverManager ends up leaking an activity context.", a.f8418a));
            }
        };
        Z = akVar52;
        ak akVar53 = new ak("MAPPER_CLIENT", 52) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.an

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8403a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "NVIDIA") && ajVar.f8383b == 19;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("com.nvidia.ControllerMapper.MapperClient$ServiceClient", "this$0", "Not sure exactly what ControllerMapper is about, but there is an anonymous Handler in ControllerMapper.MapperClient.ServiceClient, which leaks ControllerMapper.MapperClient which leaks the activity context.", a.f8403a));
            }
        };
        aa = akVar53;
        ak akVar54 = new ak("SYSTEM_SENSOR_MANAGER__MAPPCONTEXTIMPL", 53) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.bi

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8426a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return (pn1.a(ajVar.f8382a, "LENOVO") && ajVar.f8383b == 19) || (pn1.a(ajVar.f8382a, AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO) && ajVar.f8383b == 22);
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.hardware.SystemSensorManager", "mAppContextImpl", "SystemSensorManager stores a reference to context in a static field in its constructor. Fix: use application context to get SensorManager", a.f8426a));
            }
        };
        ab = akVar54;
        ak akVar55 = new ak("INSTRUMENTATION_RECOMMEND_ACTIVITY", 54) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ae

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8398a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "Meizu") && 21 <= (i = ajVar.f8383b) && 22 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.app.Instrumentation", "mRecommendActivity", "Instrumentation would leak com.android.internal.app.RecommendActivity (in framework.jar) in Meizu FlymeOS 4.5 and above, which is based on Android 5.0 and  above", a.f8398a));
            }
        };
        ac = akVar55;
        ak akVar56 = new ak("DEVICE_POLICY_MANAGER__SETTINGS_OBSERVER", 55) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.x

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8455a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    int i;
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "motorola") && 19 <= (i = ajVar.f8383b) && 22 >= i;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.app.admin.DevicePolicyManager$SettingsObserver", "this$0", "DevicePolicyManager keeps a reference to the context it has been created with instead of extracting the application context. In this Motorola build, DevicePolicyManager has an inner SettingsObserver class that is a content observer, which is held into memory by a binder transport object.", a.f8455a));
            }
        };
        ad = akVar56;
        ak akVar57 = new ak("EXTENDED_STATUS_BAR_MANAGER", 56) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aa

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8389a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "SHARP") && ajVar.f8383b == 29;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.app.ExtendedStatusBarManager", "sInstance", "ExtendedStatusBarManager is held in a static sInstance field and has a mContext\nfield which references a decor context which references a destroyed activity.", a.f8389a));
            }
        };
        ae = akVar57;
        ak akVar58 = new ak("OEM_SCENE_CALL_BLOCKER", 57) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.as

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8408a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "OnePlus") && ajVar.f8383b == 28;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("com.oneplus.util.OemSceneCallBlocker", "sContext", "OemSceneCallBlocker has a sContext static field which holds on to an activity instance.", a.f8408a));
            }
        };
        af = akVar58;
        ak akVar59 = new ak("RAZER_TEXT_KEY_LISTENER__MCONTEXT", 58) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.au

            static final class a extends Lambda implements e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final a f8410a = new a();

                a() {
                    super(1);
                }

                public final boolean a(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    pn1.f(ajVar, "$receiver");
                    return pn1.a(ajVar.f8382a, "Razer") && ajVar.f8383b == 28;
                }

                @Override // defpackage.e31
                public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                    return Boolean.valueOf(a(ajVar));
                }
            }

            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.b("android.text.method.TextKeyListener", "mContext", "In AOSP, TextKeyListener instances are held in a TextKeyListener.sInstances static\narray. The Razer implementation added a mContext field, creating activity leaks.", a.f8410a));
            }
        };
        ag = akVar59;
        ak akVar60 = new ak("REFERENCES", 59) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.av
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                List<bw> list2 = list;
                v vVar = ak.ao;
                String name = WeakReference.class.getName();
                pn1.e(name, "WeakReference::class.java.name");
                list2.add(vVar.a(name, "referent"));
                list2.add(vVar.a("leakcanary.KeyedWeakReference", "referent"));
                String name2 = SoftReference.class.getName();
                pn1.e(name2, "SoftReference::class.java.name");
                list2.add(vVar.a(name2, "referent"));
                String name3 = PhantomReference.class.getName();
                pn1.e(name3, "PhantomReference::class.java.name");
                list2.add(vVar.a(name3, "referent"));
                list2.add(vVar.a("java.lang.ref.Finalizer", "prev"));
                list2.add(vVar.a("java.lang.ref.Finalizer", "element"));
                list2.add(vVar.a("java.lang.ref.Finalizer", "next"));
                list2.add(vVar.a("java.lang.ref.FinalizerReference", "prev"));
                list2.add(vVar.a("java.lang.ref.FinalizerReference", "element"));
                list2.add(vVar.a("java.lang.ref.FinalizerReference", "next"));
                list2.add(vVar.a("sun.misc.Cleaner", "prev"));
                list2.add(vVar.a("sun.misc.Cleaner", "next"));
            }
        };
        ah = akVar60;
        ak akVar61 = new ak("FINALIZER_WATCHDOG_DAEMON", 60) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ab
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("FinalizerWatchdogDaemon"));
            }
        };
        ai = akVar61;
        ak akVar62 = new ak("MAIN", 61) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.am
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("main"));
            }
        };
        aj = akVar62;
        ak akVar63 = new ak("LEAK_CANARY_THREAD", 62) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.aj
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("LeakCanary-Heap-Dump"));
            }
        };
        ak = akVar63;
        ak akVar64 = new ak("LEAK_CANARY_HEAP_DUMPER", 63) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ah
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("leakcanary.internal.AndroidHeapDumper", "resumedActivity"));
            }
        };
        al = akVar64;
        ak akVar65 = new ak("LEAK_CANARY_INTERNAL", 64) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.ai
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("leakcanary.internal.InternalLeakCanary", "application"));
            }
        };
        am = akVar65;
        ak akVar66 = new ak("EVENT_RECEIVER__MMESSAGE_QUEUE", 65) { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.z
            {
                byte b3 = 0;
            }

            @Override // com.efs.sdk.memleaksdk.monitor.internal.ak
            public void a(List<bw> list) {
                pn1.f(list, "references");
                list.add(ak.ao.a("android.view.Choreographer$FrameDisplayEventReceiver", "mMessageQueue"));
            }
        };
        an = akVar66;
        ap = new ak[]{akVar, akVar2, akVar3, akVar4, akVar5, akVar6, akVar7, akVar8, akVar9, akVar10, akVar11, akVar12, akVar13, akVar14, akVar15, akVar16, akVar17, akVar18, akVar19, akVar20, akVar21, akVar22, akVar23, akVar24, akVar25, akVar26, akVar27, akVar28, akVar29, akVar30, akVar31, akVar32, akVar33, akVar34, akVar35, akVar36, akVar37, akVar38, akVar39, akVar40, akVar41, akVar42, akVar43, akVar44, akVar45, akVar46, akVar47, akVar48, akVar49, akVar50, akVar51, akVar52, akVar53, akVar54, akVar55, akVar56, akVar57, akVar58, akVar59, akVar60, akVar61, akVar62, akVar63, akVar64, akVar65, akVar66};
        ao = new v(b2);
        aq = new e31<com.efs.sdk.memleaksdk.monitor.internal.aj, Boolean>() { // from class: com.efs.sdk.memleaksdk.monitor.internal.ak.w
            @Override // defpackage.e31
            public /* synthetic */ Boolean invoke(com.efs.sdk.memleaksdk.monitor.internal.aj ajVar) {
                pn1.f(ajVar, "$receiver");
                return Boolean.TRUE;
            }
        };
    }

    private ak(String str, int i2) {
    }

    public static final List<bw> b() {
        return ao.a();
    }

    public static ak valueOf(String str) {
        return (ak) Enum.valueOf(ak.class, str);
    }

    public static ak[] values() {
        return (ak[]) ap.clone();
    }

    public abstract void a(List<bw> list);

    public /* synthetic */ ak(String str, int i2, byte b2) {
        this(str, i2);
    }
}
