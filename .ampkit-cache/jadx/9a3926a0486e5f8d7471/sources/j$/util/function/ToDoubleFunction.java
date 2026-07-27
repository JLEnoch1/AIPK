package j$.util.function;

/* JADX INFO: loaded from: classes2.dex */
public interface ToDoubleFunction {

    public final /* synthetic */ class VivifiedWrapper implements ToDoubleFunction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.function.ToDoubleFunction f11338a;

        private /* synthetic */ VivifiedWrapper(java.util.function.ToDoubleFunction toDoubleFunction) {
            this.f11338a = toDoubleFunction;
        }

        public static /* synthetic */ ToDoubleFunction convert(java.util.function.ToDoubleFunction toDoubleFunction) {
            if (toDoubleFunction == null) {
                return null;
            }
            return new VivifiedWrapper(toDoubleFunction);
        }

        @Override // j$.util.function.ToDoubleFunction
        public final /* synthetic */ double e(Object obj) {
            return this.f11338a.applyAsDouble(obj);
        }

        public final /* synthetic */ boolean equals(Object obj) {
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f11338a;
            }
            return this.f11338a.equals(obj);
        }

        public final /* synthetic */ int hashCode() {
            return this.f11338a.hashCode();
        }
    }

    double e(Object obj);
}
