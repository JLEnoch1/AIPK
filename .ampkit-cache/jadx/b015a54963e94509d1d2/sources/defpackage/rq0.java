package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class rq0 implements o14, Cloneable {
    public static final rq0 g = new rq0();
    private boolean d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f25987a = -1.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25988b = MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25989c = true;
    private List<sq0> e = Collections.emptyList();
    private List<sq0> f = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> extends n14<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private n14<T> f25990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25992c;
        final /* synthetic */ sb1 d;
        final /* synthetic */ com.google.gson.reflect.a e;

        a(boolean z, boolean z2, sb1 sb1Var, com.google.gson.reflect.a aVar) {
            this.f25991b = z;
            this.f25992c = z2;
            this.d = sb1Var;
            this.e = aVar;
        }

        private n14<T> a() {
            n14<T> n14Var = this.f25990a;
            if (n14Var != null) {
                return n14Var;
            }
            n14<T> n14VarM = this.d.m(rq0.this, this.e);
            this.f25990a = n14VarM;
            return n14VarM;
        }

        @Override // defpackage.n14
        public T read(JsonReader jsonReader) throws IOException {
            if (!this.f25991b) {
                return a().read(jsonReader);
            }
            jsonReader.skipValue();
            return null;
        }

        @Override // defpackage.n14
        public void write(JsonWriter jsonWriter, T t) throws IOException {
            if (this.f25992c) {
                jsonWriter.nullValue();
            } else {
                a().write(jsonWriter, t);
            }
        }
    }

    private boolean d(Class<?> cls) {
        if (this.f25987a == -1.0d || l((cm3) cls.getAnnotation(cm3.class), (b44) cls.getAnnotation(b44.class))) {
            return (!this.f25989c && h(cls)) || g(cls);
        }
        return true;
    }

    private boolean e(Class<?> cls, boolean z) {
        Iterator<sq0> it = (z ? this.e : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().a(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean g(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean h(Class<?> cls) {
        return cls.isMemberClass() && !i(cls);
    }

    private boolean i(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean j(cm3 cm3Var) {
        return cm3Var == null || cm3Var.value() <= this.f25987a;
    }

    private boolean k(b44 b44Var) {
        return b44Var == null || b44Var.value() > this.f25987a;
    }

    private boolean l(cm3 cm3Var, b44 b44Var) {
        return j(cm3Var) && k(b44Var);
    }

    @Override // defpackage.o14
    public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        boolean zD = d(rawType);
        boolean z = zD || e(rawType, true);
        boolean z2 = zD || e(rawType, false);
        if (z || z2) {
            return new a(z2, z, sb1Var, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public rq0 clone() {
        try {
            return (rq0) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public boolean c(Class<?> cls, boolean z) {
        return d(cls) || e(cls, z);
    }

    public boolean f(Field field, boolean z) {
        hs0 hs0Var;
        if ((this.f25988b & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f25987a != -1.0d && !l((cm3) field.getAnnotation(cm3.class), (b44) field.getAnnotation(b44.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.d && ((hs0Var = (hs0) field.getAnnotation(hs0.class)) == null || (!z ? hs0Var.deserialize() : hs0Var.serialize()))) {
            return true;
        }
        if ((!this.f25989c && h(field.getType())) || g(field.getType())) {
            return true;
        }
        List<sq0> list = z ? this.e : this.f;
        if (list.isEmpty()) {
            return false;
        }
        dv0 dv0Var = new dv0(field);
        Iterator<sq0> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().b(dv0Var)) {
                return true;
            }
        }
        return false;
    }
}
