package freemarker.template;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends freemarker.ext.beans.g {
    private boolean i;
    private boolean j;
    private boolean k;

    protected d(Version version) {
        super(b.G(version), true);
        this.i = d().intValue() >= n.e;
        this.j = true;
    }

    @Override // freemarker.ext.beans.g
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        d dVar = (d) obj;
        return this.i == dVar.p() && this.j == dVar.j && this.k == dVar.k;
    }

    @Override // freemarker.ext.beans.g
    public int hashCode() {
        return (((((super.hashCode() * 31) + (this.i ? 1231 : 1237)) * 31) + (this.j ? 1231 : 1237)) * 31) + (this.k ? 1231 : 1237);
    }

    public boolean n() {
        return this.j;
    }

    public boolean o() {
        return this.k;
    }

    public boolean p() {
        return this.i;
    }
}
