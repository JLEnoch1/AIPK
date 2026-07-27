package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import com.facebook.drawee.R;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import defpackage.er3;
import defpackage.kz2;
import defpackage.r44;
import defpackage.z21;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class SimpleDraweeView extends GenericDraweeView {
    private static er3<? extends AbstractDraweeControllerBuilder> h;
    private AbstractDraweeControllerBuilder g;

    public SimpleDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h(context, attributeSet);
    }

    private void h(Context context, @Nullable AttributeSet attributeSet) {
        int resourceId;
        try {
            if (z21.d()) {
                z21.a("SimpleDraweeView#init");
            }
            if (isInEditMode()) {
                getHierarchy().s(null);
                getTopLevelDrawable().setVisible(true, false);
                getTopLevelDrawable().invalidateSelf();
            } else {
                kz2.h(h, "SimpleDraweeView was not initialized!");
                this.g = h.get();
            }
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SimpleDraweeView);
                try {
                    int i = R.styleable.SimpleDraweeView_actualImageUri;
                    if (typedArrayObtainStyledAttributes.hasValue(i)) {
                        k(Uri.parse(typedArrayObtainStyledAttributes.getString(i)), null);
                    } else {
                        int i2 = R.styleable.SimpleDraweeView_actualImageResource;
                        if (typedArrayObtainStyledAttributes.hasValue(i2) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i2, -1)) != -1) {
                            if (isInEditMode()) {
                                setImageResource(resourceId);
                            } else {
                                setActualImageResource(resourceId);
                            }
                        }
                    }
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    public static void i(er3<? extends AbstractDraweeControllerBuilder> er3Var) {
        h = er3Var;
    }

    protected AbstractDraweeControllerBuilder getControllerBuilder() {
        return this.g;
    }

    public void j(@DrawableRes int i, @Nullable Object obj) {
        k(r44.c(i), obj);
    }

    public void k(Uri uri, @Nullable Object obj) {
        setController(this.g.w(obj).a(uri).b(getController()).build());
    }

    public void l(@Nullable String str, @Nullable Object obj) {
        k(str != null ? Uri.parse(str) : null, obj);
    }

    public void setActualImageResource(@DrawableRes int i) {
        j(i, null);
    }

    public void setImageRequest(ImageRequest imageRequest) {
        setController(this.g.y(imageRequest).b(getController()).build());
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        k(uri, null);
    }

    public void setImageURI(@Nullable String str) {
        l(str, null);
    }
}
