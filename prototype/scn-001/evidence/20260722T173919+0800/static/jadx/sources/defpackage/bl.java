package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bl extends el {
    @Override // defpackage.on2
    public void error(String str, String str2, Object obj) {
        k().error(str, str2, obj);
    }

    protected abstract on2 k();

    @Override // defpackage.on2
    public void success(Object obj) {
        k().success(obj);
    }
}
