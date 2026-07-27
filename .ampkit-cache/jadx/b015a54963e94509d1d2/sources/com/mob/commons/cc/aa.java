package com.mob.commons.cc;

import androidx.core.location.LocationRequestCompat;

/* JADX INFO: loaded from: classes4.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f13380a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Number f13381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Number f13382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Number f13383c;
        private Number d;
        private boolean e;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.Number] */
        /* JADX WARN: Type inference failed for: r13v29 */
        /* JADX WARN: Type inference failed for: r13v30 */
        /* JADX WARN: Type inference failed for: r13v31 */
        /* JADX WARN: Type inference failed for: r13v32 */
        /* JADX WARN: Type inference failed for: r13v33 */
        /* JADX WARN: Type inference failed for: r13v34 */
        /* JADX WARN: Type inference failed for: r13v35 */
        /* JADX WARN: Type inference failed for: r13v36 */
        public a(Number number, Number number2, Number number3) {
            Number[] numberArr = {number, number2, number3};
            int[] iArr = {0, 0, 0};
            for (int i = 0; i < 3; i++) {
                Number number4 = numberArr[i];
                if (number4 != null) {
                    if (number4 instanceof Byte) {
                        iArr[i] = 1;
                    } else if (number4 instanceof Short) {
                        iArr[i] = 2;
                    } else if (number4 instanceof Integer) {
                        iArr[i] = 3;
                    } else if (number4 instanceof Long) {
                        iArr[i] = 4;
                    } else if (number4 instanceof Float) {
                        iArr[i] = 5;
                    } else if (number4 instanceof Double) {
                        iArr[i] = 6;
                    }
                }
            }
            int i2 = 0;
            for (int i3 = 0; i3 < 3; i3++) {
                int i4 = iArr[i3];
                if (i2 < i4) {
                    i2 = i4;
                }
            }
            ?? ValueOf = number;
            if (number != null) {
                switch (i2) {
                    case 1:
                        ValueOf = Byte.valueOf(Double.valueOf(String.valueOf(number)).byteValue());
                        break;
                    case 2:
                        ValueOf = Short.valueOf(Double.valueOf(String.valueOf(number)).shortValue());
                        break;
                    case 3:
                        ValueOf = Integer.valueOf(Double.valueOf(String.valueOf(number)).intValue());
                        break;
                    case 4:
                        ValueOf = Long.valueOf(Double.valueOf(String.valueOf(number)).longValue());
                        break;
                    case 5:
                        ValueOf = Float.valueOf(Double.valueOf(String.valueOf(number)).floatValue());
                        break;
                    case 6:
                        ValueOf = Double.valueOf(String.valueOf(number));
                        break;
                }
            } else {
                ValueOf = new Number[]{Integer.MIN_VALUE, (byte) -128, Short.MIN_VALUE, Integer.MIN_VALUE, Long.MIN_VALUE, Float.valueOf(Float.MIN_VALUE), Double.valueOf(Double.MIN_VALUE)}[i2];
            }
            if (number2 != null) {
                switch (i2) {
                    case 1:
                        number2 = Byte.valueOf(Double.valueOf(String.valueOf(number2)).byteValue());
                        break;
                    case 2:
                        number2 = Short.valueOf(Double.valueOf(String.valueOf(number2)).shortValue());
                        break;
                    case 3:
                        number2 = Integer.valueOf(Double.valueOf(String.valueOf(number2)).intValue());
                        break;
                    case 4:
                        number2 = Long.valueOf(Double.valueOf(String.valueOf(number2)).longValue());
                        break;
                    case 5:
                        number2 = Float.valueOf(Double.valueOf(String.valueOf(number2)).floatValue());
                        break;
                    case 6:
                        number2 = Double.valueOf(String.valueOf(number2));
                        break;
                }
            } else {
                number2 = new Number[]{Integer.MAX_VALUE, (byte) 127, Short.MAX_VALUE, Integer.MAX_VALUE, Long.valueOf(LocationRequestCompat.PASSIVE_INTERVAL), Float.valueOf(Float.MAX_VALUE), Double.valueOf(Double.MAX_VALUE)}[i2];
            }
            this.f13381a = ValueOf;
            this.f13382b = number2;
            this.f13383c = number3;
            boolean z = ((Comparable) ValueOf).compareTo(number2) > 0;
            this.e = z;
            if (this.f13383c == null) {
                this.f13383c = Integer.valueOf(z ? -1 : 1);
            }
        }

        public boolean a() {
            Object obj = this.d;
            if (obj == null) {
                obj = this.f13381a;
            }
            return this.e ? ((Comparable) obj).compareTo(this.f13382b) >= 0 : ((Comparable) obj).compareTo(this.f13382b) <= 0;
        }

        public Number b() {
            if (this.d == null) {
                this.d = this.f13381a;
            }
            Number number = this.d;
            Number number2 = this.f13383c;
            if (number2 instanceof Double) {
                this.d = Double.valueOf(number.doubleValue() + this.f13383c.doubleValue());
            } else if (number2 instanceof Float) {
                this.d = Float.valueOf(number.floatValue() + this.f13383c.floatValue());
            } else if (number2 instanceof Long) {
                this.d = Long.valueOf(number.longValue() + this.f13383c.longValue());
            } else if (number2 instanceof Integer) {
                this.d = Integer.valueOf(number.intValue() + this.f13383c.intValue());
            } else if (number2 instanceof Short) {
                this.d = Integer.valueOf(number.shortValue() + this.f13383c.shortValue());
            } else {
                this.d = Integer.valueOf(number.byteValue() + this.f13383c.byteValue());
            }
            return number;
        }
    }

    public aa(Number number, Number number2, Number number3) {
        this.f13380a = new a(number, number2, number3);
    }

    public a a() {
        return this.f13380a;
    }

    public boolean b(Number number) {
        return a(number);
    }

    public boolean a(Number number) {
        return ((Comparable) this.f13380a.f13381a).compareTo(number) <= 0 && ((Comparable) this.f13380a.f13382b).compareTo(number) >= 0;
    }

    public Number[] b() {
        return new Number[]{this.f13380a.f13381a, this.f13380a.f13382b};
    }
}
