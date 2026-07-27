package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class gr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<c> f21630a = new ArrayList<>();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21631a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f21631a = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21631a[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21631a[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21631a[JsonToken.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21631a[JsonToken.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21631a[JsonToken.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21631a[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21631a[JsonToken.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21631a[JsonToken.NULL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21631a[JsonToken.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface b {
        Object a() throws IOException;
    }

    private interface c {
        Object getValue();
    }

    private static final class f implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f21634a;

        f(String str) {
            this.f21634a = str;
        }

        @Override // gr1.c
        public Object getValue() {
            return this.f21634a;
        }
    }

    private static final class g implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f21635a;

        g(Object obj) {
            this.f21635a = obj;
        }

        @Override // gr1.c
        public Object getValue() {
            return this.f21635a;
        }
    }

    private c f() {
        if (this.f21630a.isEmpty()) {
            return null;
        }
        return this.f21630a.get(r0.size() - 1);
    }

    private boolean g() {
        if (i()) {
            return true;
        }
        c cVarF = f();
        p();
        if (!(f() instanceof f)) {
            if (!(f() instanceof d)) {
                return false;
            }
            d dVar = (d) f();
            if (cVarF == null || dVar == null) {
                return false;
            }
            dVar.f21632a.add(cVarF.getValue());
            return false;
        }
        f fVar = (f) f();
        p();
        e eVar = (e) f();
        if (fVar == null || cVarF == null || eVar == null) {
            return false;
        }
        eVar.f21633a.put(fVar.f21634a, cVarF.getValue());
        return false;
    }

    private boolean h(b bVar) throws IOException {
        Object objA = bVar.a();
        if (f() == null && objA != null) {
            q(new g(objA));
            return true;
        }
        if (f() instanceof f) {
            f fVar = (f) f();
            p();
            ((e) f()).f21633a.put(fVar.f21634a, objA);
            return false;
        }
        if (!(f() instanceof d)) {
            return false;
        }
        ((d) f()).f21632a.add(objA);
        return false;
    }

    private boolean i() {
        return this.f21630a.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object l(hr1 hr1Var) throws IOException {
        return Boolean.valueOf(hr1Var.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object m() throws IOException {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Object k(hr1 hr1Var) throws IOException {
        try {
            try {
                return Integer.valueOf(hr1Var.nextInt());
            } catch (Exception unused) {
                return Double.valueOf(hr1Var.nextDouble());
            }
        } catch (Exception unused2) {
            return Long.valueOf(hr1Var.nextLong());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void o(final hr1 hr1Var) throws IOException {
        boolean zG;
        a aVar = null;
        switch (a.f21631a[hr1Var.peek().ordinal()]) {
            case 1:
                hr1Var.h();
                q(new d(aVar));
                zG = false;
                break;
            case 2:
                hr1Var.q();
                zG = g();
                break;
            case 3:
                hr1Var.beginObject();
                q(new e(aVar));
                zG = false;
                break;
            case 4:
                hr1Var.endObject();
                zG = g();
                break;
            case 5:
                q(new f(hr1Var.nextName()));
                zG = false;
                break;
            case 6:
                zG = h(new b() { // from class: cr1
                    @Override // gr1.b
                    public final Object a() {
                        return hr1Var.nextString();
                    }
                });
                break;
            case 7:
                zG = h(new b() { // from class: dr1
                    @Override // gr1.b
                    public final Object a() {
                        return this.f20252a.k(hr1Var);
                    }
                });
                break;
            case 8:
                zG = h(new b() { // from class: er1
                    @Override // gr1.b
                    public final Object a() {
                        return gr1.l(hr1Var);
                    }
                });
                break;
            case 9:
                hr1Var.D();
                zG = h(new b() { // from class: fr1
                    @Override // gr1.b
                    public final Object a() {
                        return gr1.m();
                    }
                });
                break;
            case 10:
                zG = true;
                break;
            default:
                zG = false;
                break;
        }
        if (zG) {
            return;
        }
        o(hr1Var);
    }

    private void p() {
        if (this.f21630a.isEmpty()) {
            return;
        }
        this.f21630a.remove(r0.size() - 1);
    }

    private void q(c cVar) {
        this.f21630a.add(cVar);
    }

    public Object e(hr1 hr1Var) throws IOException {
        o(hr1Var);
        c cVarF = f();
        if (cVarF != null) {
            return cVarF.getValue();
        }
        return null;
    }

    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<Object> f21632a;

        private d() {
            this.f21632a = new ArrayList<>();
        }

        @Override // gr1.c
        public Object getValue() {
            return this.f21632a;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private static final class e implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final HashMap<String, Object> f21633a;

        private e() {
            this.f21633a = new HashMap<>();
        }

        @Override // gr1.c
        public Object getValue() {
            return this.f21633a;
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }
}
