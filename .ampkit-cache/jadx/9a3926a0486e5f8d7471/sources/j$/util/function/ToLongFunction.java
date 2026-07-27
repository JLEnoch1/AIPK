package j$.util.function;

/* JADX INFO: loaded from: classes2.dex */
public interface ToLongFunction {

    public final /* synthetic */ class VivifiedWrapper implements ToLongFunction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.function.ToLongFunction f11340a;

        private /* synthetic */ VivifiedWrapper(java.util.function.ToLongFunction toLongFunction) {
            this.f11340a = toLongFunction;
        }

        public static /* synthetic */ ToLongFunction convert(java.util.function.ToLongFunction toLongFunction) {
            if (toLongFunction == null) {
                return null;
            }
            return new VivifiedWrapper(toLongFunction);
        }

        @Override // j$.util.function.ToLongFunction
        public final /* synthetic */ long c(Object obj) {
            return this.f11340a.applyAsLong(obj);
        }

        public final /* synthetic */ boolean equals(Object obj) {
            if (obj instanceof VivifiedWrapper) {
                obj = ((VivifiedWrapper) obj).f11340a;
            }
            return this.f11340a.equals(obj);
        }

        public final /* synthetic */ int hashCode() {
            return this.f11340a.hashCode();
        }
    }

    long c(Object obj);
}
