package xyz.adscope.common.v2.location;

/* JADX INFO: loaded from: classes6.dex */
public interface ILocationHolder {
    ILocation getLastKnownLocation();

    void setLocalLocation(ILocation iLocation);

    void updatePermissionGranted();
}
