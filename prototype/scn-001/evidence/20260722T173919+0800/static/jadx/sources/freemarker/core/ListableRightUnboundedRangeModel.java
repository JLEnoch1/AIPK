package freemarker.core;

import androidx.core.location.LocationRequestCompat;
import defpackage.du3;
import defpackage.jt3;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
final class ListableRightUnboundedRangeModel extends RightUnboundedRangeModel implements jt3 {

    class a implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f20987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20988b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20989c;
        long d;
        BigInteger e;

        a() {
            this.f20989c = ListableRightUnboundedRangeModel.this.getBegining();
        }

        @Override // defpackage.du3
        public boolean hasNext() throws TemplateModelException {
            return true;
        }

        @Override // defpackage.du3
        public freemarker.template.l next() throws TemplateModelException {
            if (this.f20987a) {
                int i = this.f20988b;
                if (i == 1) {
                    int i2 = this.f20989c;
                    if (i2 < Integer.MAX_VALUE) {
                        this.f20989c = i2 + 1;
                    } else {
                        this.f20988b = 2;
                        this.d = ((long) i2) + 1;
                    }
                } else if (i != 2) {
                    this.e = this.e.add(BigInteger.ONE);
                } else {
                    long j = this.d;
                    if (j < LocationRequestCompat.PASSIVE_INTERVAL) {
                        this.d = j + 1;
                    } else {
                        this.f20988b = 3;
                        BigInteger bigIntegerValueOf = BigInteger.valueOf(j);
                        this.e = bigIntegerValueOf;
                        this.e = bigIntegerValueOf.add(BigInteger.ONE);
                    }
                }
            }
            this.f20987a = true;
            int i3 = this.f20988b;
            return i3 == 1 ? new SimpleNumber(this.f20989c) : i3 == 2 ? new SimpleNumber(this.d) : new SimpleNumber(this.e);
        }
    }

    ListableRightUnboundedRangeModel(int i) {
        super(i);
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        return new a();
    }

    @Override // freemarker.core.RightUnboundedRangeModel, freemarker.core.RangeModel, defpackage.ou3
    public int size() throws TemplateModelException {
        return Integer.MAX_VALUE;
    }
}
