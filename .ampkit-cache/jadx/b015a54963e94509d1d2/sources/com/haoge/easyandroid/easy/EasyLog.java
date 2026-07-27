package com.haoge.easyandroid.easy;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.haoge.easyandroid.easy.EasyFormatter;
import com.haoge.easyandroid.easy.EasyLog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.bt;
import defpackage.c31;
import defpackage.ce0;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import defpackage.t31;
import defpackage.t43;
import defpackage.uk1;
import defpackage.ut1;
import defpackage.ws1;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.p;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class EasyLog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f11922c;
    private boolean d;
    private final Map<String, s31<StackTraceElement, Thread, String>> e;
    private final b f;
    private final b g;
    private final EasyFormatter h;
    public static final a k = new a(null);
    private static final ut1 i = kotlin.b.a(new c31<EasyLog>() { // from class: com.haoge.easyandroid.easy.EasyLog$Companion$DEFAULT$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.c31
        public final EasyLog invoke() {
            String canonicalName = EasyLog.class.getCanonicalName();
            pn1.b(canonicalName, "EasyLog::class.java.canonicalName");
            return new EasyLog.Builder(canonicalName).b();
        }
    });
    private static final ut1 j = kotlin.b.a(new c31<ExecutorService>() { // from class: com.haoge.easyandroid.easy.EasyLog$Companion$EXECUTOR$2

        static final class a implements ThreadFactory {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f11927a = new a();

            /* JADX INFO: renamed from: com.haoge.easyandroid.easy.EasyLog$Companion$EXECUTOR$2$a$a, reason: collision with other inner class name */
            static final class C0473a implements Thread.UncaughtExceptionHandler {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final C0473a f11928a = new C0473a();

                C0473a() {
                }

                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    Log.e("EasyLog Printer ERROR", "EasyLog printer task has occurs some uncaught error. see stack traces for details:", th);
                }
            }

            a() {
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("EasyLog Printer Thread");
                thread.setPriority(1);
                thread.setDaemon(true);
                thread.setUncaughtExceptionHandler(C0473a.f11928a);
                return thread;
            }
        }

        @Override // defpackage.c31
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor(a.f11927a);
        }
    });

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f11924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11925c;
        private final Map<String, s31<StackTraceElement, Thread, String>> d;
        private final EasyFormatter e;
        private final String f;
        public static final a h = new a(null);
        private static final ut1 g = kotlin.b.a(new c31<EasyFormatter>() { // from class: com.haoge.easyandroid.easy.EasyLog$Builder$Companion$DEFAULT_FORMATTER$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final EasyFormatter invoke() {
                EasyFormatter.a aVarA = EasyFormatter.e.a();
                aVarA.g(10);
                aVarA.e(10);
                aVarA.f(100);
                return aVarA.a();
            }
        });

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ ws1[] f11926a = {t43.h(new PropertyReference1Impl(t43.b(a.class), "DEFAULT_FORMATTER", "getDEFAULT_FORMATTER()Lcom/haoge/easyandroid/easy/EasyFormatter;"))};

            private a() {
            }

            public /* synthetic */ a(ce0 ce0Var) {
                this();
            }

            public final EasyFormatter a() {
                ut1 ut1Var = Builder.g;
                ws1 ws1Var = f11926a[0];
                return (EasyFormatter) ut1Var.getValue();
            }
        }

        public Builder(String str) {
            pn1.g(str, "upperName");
            this.f = str;
            this.f11923a = true;
            this.f11924b = StringsKt__IndentKt.g("\n            >[EasyLog]#F\n            >┌──────#T───────\n            >│#M\n            >└───────────────\n            ", ">");
            this.f11925c = "[EasyLog]#f ==> #M";
            this.d = b0.l(new Pair("#T", new s31<StackTraceElement, Thread, String>() { // from class: com.haoge.easyandroid.easy.EasyLog$Builder$rules$1
                @Override // defpackage.s31
                public final String invoke(StackTraceElement stackTraceElement, Thread thread) {
                    pn1.g(stackTraceElement, "<anonymous parameter 0>");
                    pn1.g(thread, "thread");
                    return '[' + thread.getName() + ']';
                }
            }), new Pair("#F", new s31<StackTraceElement, Thread, String>() { // from class: com.haoge.easyandroid.easy.EasyLog$Builder$rules$2
                @Override // defpackage.s31
                public final String invoke(StackTraceElement stackTraceElement, Thread thread) {
                    pn1.g(stackTraceElement, AgooConstants.MESSAGE_TRACE);
                    pn1.g(thread, "<anonymous parameter 1>");
                    StringBuilder sb = new StringBuilder();
                    sb.append("");
                    String className = stackTraceElement.getClassName();
                    pn1.b(className, "trace.className");
                    sb.append(StringsKt__StringsKt.v0(className, '.', null, 2, null));
                    sb.append('.');
                    sb.append(stackTraceElement.getMethodName());
                    sb.append('(');
                    sb.append(stackTraceElement.getFileName());
                    sb.append(':');
                    sb.append(stackTraceElement.getLineNumber());
                    sb.append(')');
                    return sb.toString();
                }
            }), new Pair("#f", new s31<StackTraceElement, Thread, String>() { // from class: com.haoge.easyandroid.easy.EasyLog$Builder$rules$3
                @Override // defpackage.s31
                public final String invoke(StackTraceElement stackTraceElement, Thread thread) {
                    pn1.g(stackTraceElement, AgooConstants.MESSAGE_TRACE);
                    pn1.g(thread, "<anonymous parameter 1>");
                    return '(' + stackTraceElement.getFileName() + ':' + stackTraceElement.getLineNumber() + ')';
                }
            }));
            this.e = h.a();
        }

        public final EasyLog b() {
            b bVar;
            StringBuilder sb = new StringBuilder("(#M");
            Iterator<String> it = this.d.keySet().iterator();
            while (it.hasNext()) {
                sb.append('|' + it.next());
            }
            sb.append(")+");
            String string = sb.toString();
            if (TextUtils.isEmpty(this.f11925c)) {
                bVar = null;
            } else {
                String str = this.f11925c;
                pn1.b(string, "regex");
                bVar = new b(str, string);
            }
            String str2 = this.f;
            boolean z = this.f11923a;
            Map<String, s31<StackTraceElement, Thread, String>> map = this.d;
            String str3 = this.f11924b;
            pn1.b(string, "regex");
            return new EasyLog(str2, z, map, new b(str3, string), bVar, this.e, null);
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ ws1[] f11929a = {t43.h(new PropertyReference1Impl(t43.b(a.class), "DEFAULT", "getDEFAULT()Lcom/haoge/easyandroid/easy/EasyLog;")), t43.h(new PropertyReference1Impl(t43.b(a.class), "EXECUTOR", "getEXECUTOR()Ljava/util/concurrent/ExecutorService;"))};

        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ExecutorService c() {
            ut1 ut1Var = EasyLog.j;
            ws1 ws1Var = f11929a[1];
            return (ExecutorService) ut1Var.getValue();
        }

        public final EasyLog b() {
            ut1 ut1Var = EasyLog.i;
            ws1 ws1Var = f11929a[0];
            return (EasyLog) ut1Var.getValue();
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList<c> f11930a;

        public b(String str, String str2) {
            pn1.g(str, "format");
            pn1.g(str2, "regex");
            this.f11930a = new ArrayList<>();
            List listU = StringsKt__StringsKt.U(str);
            List list = listU;
            int size = list.size();
            int i = -1;
            for (int i2 = 0; i2 < size; i2++) {
                if (StringsKt__StringsKt.C((CharSequence) listU.get(i2), "#M", false, 2, null)) {
                    if (i != -1) {
                        throw new RuntimeException("Find [#M] in 'formatStyle' more than on times. but it requires only once!");
                    }
                    i = i2;
                }
            }
            if (i == -1) {
                throw new RuntimeException("Could not find formatStyle-style : [#T] in formatStyle-String");
            }
            int size2 = list.size();
            int i3 = 0;
            while (i3 < size2) {
                String str3 = (String) listU.get(i3);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Matcher matcher = Pattern.compile(str2).matcher(str3);
                while (matcher.find()) {
                    String strGroup = matcher.group();
                    pn1.b(strGroup, "name");
                    linkedHashSet.add(new Pair(Integer.valueOf(StringsKt__StringsKt.L(str3, strGroup, 0, false, 6, null)), strGroup));
                }
                this.f11930a.add(new c(str3, linkedHashSet, i3 == i));
                i3++;
            }
        }

        public final ArrayList<c> a() {
            return this.f11930a;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11931a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<Pair<Integer, String>> f11932b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f11933c;

        public c(String str, Set<Pair<Integer, String>> set, boolean z) {
            pn1.g(str, LiveConfigKey.ORIGIN);
            pn1.g(set, "names");
            this.f11931a = str;
            this.f11932b = set;
            this.f11933c = z;
        }

        public final Set<Pair<Integer, String>> a() {
            return this.f11932b;
        }

        public final String b() {
            return this.f11931a;
        }

        public final boolean c() {
            return this.f11933c;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object[] f11935b;

        /* JADX INFO: renamed from: com.haoge.easyandroid.easy.EasyLog$d$1, reason: invalid class name */
        final class AnonymousClass1 extends Lambda implements t31<Thread, StackTraceElement, String, k34> {
            final /* synthetic */ Object $any;
            final /* synthetic */ EasyLog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(EasyLog easyLog, Object obj) {
                super(3);
                this.this$0 = easyLog;
                this.$any = obj;
            }

            @Override // defpackage.t31
            public /* bridge */ /* synthetic */ k34 invoke(Thread thread, StackTraceElement stackTraceElement, String str) {
                invoke2(thread, stackTraceElement, str);
                return k34.f23233a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Thread thread, StackTraceElement stackTraceElement, String str) {
                pn1.g(thread, "thread");
                pn1.g(stackTraceElement, AgooConstants.MESSAGE_TRACE);
                pn1.g(str, "TAG");
                EasyLog easyLog = this.this$0;
                easyLog.k(easyLog.i(this.$any), stackTraceElement, "d", str, thread);
            }
        }

        public d(String str, Object... objArr) {
            pn1.g(str, "message");
            pn1.g(objArr, "args");
            this.f11934a = str;
            this.f11935b = objArr;
        }

        public final Object[] a() {
            return this.f11935b;
        }

        public final String b() {
            return this.f11934a;
        }
    }

    static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t31 f11936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Thread f11937b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ StackTraceElement f11938c;
        final /* synthetic */ String d;

        e(t31 t31Var, Thread thread, StackTraceElement stackTraceElement, String str) {
            this.f11936a = t31Var;
            this.f11937b = thread;
            this.f11938c = stackTraceElement;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            t31 t31Var = this.f11936a;
            Thread thread = this.f11937b;
            pn1.b(thread, "current");
            StackTraceElement stackTraceElement = this.f11938c;
            String str = this.d;
            pn1.b(str, RemoteMessageConst.Notification.TAG);
            t31Var.invoke(thread, stackTraceElement, str);
        }
    }

    /* JADX INFO: renamed from: com.haoge.easyandroid.easy.EasyLog$i$1, reason: invalid class name */
    final class AnonymousClass1 extends Lambda implements t31<Thread, StackTraceElement, String, k34> {
        final /* synthetic */ Object $any;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Object obj) {
            super(3);
            this.$any = obj;
        }

        @Override // defpackage.t31
        public /* bridge */ /* synthetic */ k34 invoke(Thread thread, StackTraceElement stackTraceElement, String str) {
            invoke2(thread, stackTraceElement, str);
            return k34.f23233a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Thread thread, StackTraceElement stackTraceElement, String str) {
            pn1.g(thread, "thread");
            pn1.g(stackTraceElement, AgooConstants.MESSAGE_TRACE);
            pn1.g(str, "TAG");
            EasyLog easyLog = EasyLog.this;
            easyLog.k(easyLog.i(this.$any), stackTraceElement, bt.aA, str, thread);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private EasyLog(String str, boolean z, Map<String, ? extends s31<? super StackTraceElement, ? super Thread, String>> map, b bVar, b bVar2, EasyFormatter easyFormatter) {
        this.f11922c = str;
        this.d = z;
        this.e = map;
        this.f = bVar;
        this.g = bVar2;
        this.h = easyFormatter;
        this.f11920a = "";
    }

    private final void e(t31<? super Thread, ? super StackTraceElement, ? super String, k34> t31Var) {
        StackTraceElement stackTraceElementH = h();
        Thread threadCurrentThread = Thread.currentThread();
        String fileName = this.f11920a.length() == 0 ? stackTraceElementH.getFileName() : this.f11920a;
        this.f11920a = "";
        if (!this.f11921b) {
            k.c().execute(new e(t31Var, threadCurrentThread, stackTraceElementH, fileName));
            return;
        }
        pn1.b(threadCurrentThread, "current");
        pn1.b(fileName, RemoteMessageConst.Notification.TAG);
        t31Var.invoke(threadCurrentThread, stackTraceElementH, fileName);
        this.f11921b = false;
    }

    private final StackTraceElement h() {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        int length = stackTrace.length;
        int i2 = 0;
        boolean z = false;
        while (true) {
            stackTraceElement = null;
            if (i2 >= length) {
                break;
            }
            StackTraceElement stackTraceElement2 = stackTrace[i2];
            if (!z) {
                pn1.b(stackTraceElement2, MapController.ITEM_LAYER_TAG);
                String className = stackTraceElement2.getClassName();
                pn1.b(className, "item.className");
                if (p.z(className, this.f11922c, false, 2, null)) {
                    z = true;
                }
                i2++;
            }
            if (z) {
                pn1.b(stackTraceElement2, MapController.ITEM_LAYER_TAG);
                String className2 = stackTraceElement2.getClassName();
                pn1.b(className2, "item.className");
                if (!p.z(className2, this.f11922c, false, 2, null)) {
                    stackTraceElement = stackTraceElement2;
                    break;
                }
            } else {
                continue;
            }
            i2++;
        }
        if (stackTraceElement != null) {
            return stackTraceElement;
        }
        throw new RuntimeException("Could not matched class info. Please check your upper name.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String i(Object obj) {
        if (obj == null) {
            return "";
        }
        if (!(obj instanceof d)) {
            return this.h.g(obj);
        }
        EasyFormatter easyFormatter = this.h;
        d dVar = (d) obj;
        String strB = dVar.b();
        Object[] objArrA = dVar.a();
        return easyFormatter.p(strB, Arrays.copyOf(objArrA, objArrA.length));
    }

    private final String j(String str, c cVar, StackTraceElement stackTraceElement, Map<String, String> map, Thread thread) {
        String str2;
        String strB = cVar.b();
        int length = 0;
        for (Pair<Integer, String> pair : cVar.a()) {
            int iIntValue = pair.component1().intValue();
            String strComponent2 = pair.component2();
            if (pn1.a(strComponent2, "#M")) {
                str2 = str;
            } else if (map.get(strComponent2) != null) {
                str2 = map.get(strComponent2);
            } else {
                s31<StackTraceElement, Thread, String> s31Var = this.e.get(strComponent2);
                String strInvoke = s31Var != null ? s31Var.invoke(stackTraceElement, thread) : null;
                if (strInvoke == null) {
                    pn1.r();
                }
                map.put(strComponent2, strInvoke);
                str2 = map.get(strComponent2);
            }
            int i2 = iIntValue + length;
            StringBuilder sb = new StringBuilder();
            if (strB == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = strB.substring(0, i2);
            pn1.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append(str2);
            String strSubstring2 = strB.substring(i2 + 2);
            pn1.b(strSubstring2, "(this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring2);
            strB = sb.toString();
            length += (str2 != null ? str2.length() : 0) - 2;
        }
        return strB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(String str, StackTraceElement stackTraceElement, String str2, String str3, Thread thread) {
        int i2;
        int i3;
        String str4;
        List listU = StringsKt__StringsKt.U(str);
        ArrayList arrayList = new ArrayList();
        b bVar = this.f;
        if (listU.size() == 1 && (bVar = this.g) == null) {
            bVar = this.f;
        }
        Iterator<c> it = bVar.a().iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            c next = it.next();
            if (next.c()) {
                int size = listU.size();
                while (i2 < size) {
                    arrayList.add(next);
                    i2++;
                }
            } else {
                arrayList.add(next);
            }
        }
        StringBuilder sb = new StringBuilder("");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (uk1 uk1Var : CollectionsKt___CollectionsKt.n0(arrayList)) {
            int iA = uk1Var.a();
            c cVar = (c) uk1Var.b();
            if (cVar.c()) {
                str4 = (String) listU.get(iA - i2);
                i3 = i2;
            } else {
                i3 = i2 + 1;
                str4 = "";
            }
            sb.append(j(str4, cVar, stackTraceElement, linkedHashMap, thread));
            sb.append("\n");
            i2 = i3;
        }
        int iHashCode = str2.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 101) {
                if (iHashCode != 105) {
                    if (iHashCode != 118057) {
                        if (iHashCode != 118) {
                            if (iHashCode == 119 && str2.equals("w")) {
                                Log.w(str3, sb.toString());
                                return;
                            }
                        } else if (str2.equals("v")) {
                            Log.v(str3, sb.toString());
                            return;
                        }
                    } else if (str2.equals("wtf")) {
                        Log.wtf(str3, sb.toString());
                        return;
                    }
                } else if (str2.equals(bt.aA)) {
                    Log.i(str3, sb.toString());
                    return;
                }
            } else if (str2.equals("e")) {
                Log.e(str3, sb.toString());
                return;
            }
        } else if (str2.equals("d")) {
            Log.d(str3, sb.toString());
            return;
        }
        Log.d(str3, sb.toString());
    }

    public final void f(final Object obj) {
        if (this.d) {
            e(new t31<Thread, StackTraceElement, String, k34>() { // from class: com.haoge.easyandroid.easy.EasyLog.e.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                @Override // defpackage.t31
                public /* bridge */ /* synthetic */ k34 invoke(Thread thread, StackTraceElement stackTraceElement, String str) {
                    invoke2(thread, stackTraceElement, str);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Thread thread, StackTraceElement stackTraceElement, String str) {
                    pn1.g(thread, "thread");
                    pn1.g(stackTraceElement, AgooConstants.MESSAGE_TRACE);
                    pn1.g(str, "TAG");
                    EasyLog easyLog = this.this$0;
                    easyLog.k(easyLog.i(obj), stackTraceElement, "e", str, thread);
                }
            });
        }
    }

    public final void g(String str, Object... objArr) {
        pn1.g(str, "message");
        pn1.g(objArr, "args");
        f(new d(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public /* synthetic */ EasyLog(String str, boolean z, Map map, b bVar, b bVar2, EasyFormatter easyFormatter, ce0 ce0Var) {
        this(str, z, map, bVar, bVar2, easyFormatter);
    }
}
