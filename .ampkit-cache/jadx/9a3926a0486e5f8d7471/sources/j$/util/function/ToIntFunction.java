package j$.util.function;

/* JADX INFO: loaded from: classes2.dex */
public interface ToIntFunction {

    public final /* synthetic */ class VivifiedWrapper implements ToIntFunction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.function.ToIntFunction f11339a;

        private /* synthetic */ VivifiedWrapper(java.util.function.ToIntFunction toIntFunction) {
            this.f11339a = toIntFunction;
        }

        public static /* synthetic */ ToIntFunction convert(java.util.function.ToIntFunction toIntFunction) {
            if (toIntFunction == null) {
                return null;
            }
            return new VivifiedWrapper(toIntFunction);
        }

        @Override // j$.util.function.ToIntFunction
        public final /* synthetic */ int a(Object obj) {
            return this.f11339a.applyAsInt(obj);
        }

        public final /* synthetic */ boolean equals(Object obj) {
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f11339a;
            }
            return this.f11339a.equals(obj);
        }

        public final /* synthetic */ int hashCode() {
            return this.f11339a.hashCode();
        }
    }

    int a(Object obj);
}
