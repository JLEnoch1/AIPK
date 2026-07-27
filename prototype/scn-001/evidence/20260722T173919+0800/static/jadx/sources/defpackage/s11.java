package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.PictureAlbumDirectoryAdapter;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class s11 extends PopupWindow {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f26063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f26064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView f26065c;
    private PictureAlbumDirectoryAdapter d;
    private boolean e = false;
    private ImageView f;
    private Drawable g;
    private Drawable h;
    private int i;
    private PictureSelectionConfig j;
    private int k;
    private View l;

    public s11(Context context) {
        this.f26063a = context;
        PictureSelectionConfig pictureSelectionConfigC = PictureSelectionConfig.c();
        this.j = pictureSelectionConfigC;
        this.i = pictureSelectionConfigC.f13110a;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.picture_window_folder, (ViewGroup) null);
        this.f26064b = viewInflate;
        setContentView(viewInflate);
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(R.style.PictureThemeWindowStyle);
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        PictureSelectionConfig pictureSelectionConfig = this.j;
        if (pictureSelectionConfig.K) {
            this.g = ContextCompat.getDrawable(context, R.drawable.picture_icon_wechat_up);
            this.h = ContextCompat.getDrawable(context, R.drawable.picture_icon_wechat_down);
        } else {
            int i = pictureSelectionConfig.Q0;
            if (i != 0) {
                this.g = ContextCompat.getDrawable(context, i);
            } else {
                this.g = yg.d(context, R.attr.picture_arrow_up_icon, R.drawable.picture_icon_arrow_up);
            }
            int i2 = this.j.R0;
            if (i2 != 0) {
                this.h = ContextCompat.getDrawable(context, i2);
            } else {
                this.h = yg.d(context, R.attr.picture_arrow_down_icon, R.drawable.picture_icon_arrow_down);
            }
        }
        this.k = (int) (((double) cd3.b(context)) * 0.6d);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(View view) {
        dismiss();
    }

    public void c(List<LocalMediaFolder> list) {
        this.d.g(this.i);
        this.d.b(list);
        this.f26065c.getLayoutParams().height = (list == null || list.size() <= 8) ? -2 : this.k;
    }

    public LocalMediaFolder d(int i) {
        if (this.d.c().size() <= 0 || i >= this.d.c().size()) {
            return null;
        }
        return this.d.c().get(i);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.e) {
            return;
        }
        this.l.animate().alpha(0.0f).setDuration(50L).start();
        this.f.setImageDrawable(this.h);
        p8.b(this.f, false);
        this.e = true;
        super.dismiss();
        this.e = false;
    }

    public List<LocalMediaFolder> e() {
        return this.d.c();
    }

    public void f() {
        this.l = this.f26064b.findViewById(R.id.rootViewBg);
        this.d = new PictureAlbumDirectoryAdapter(this.j);
        RecyclerView recyclerView = (RecyclerView) this.f26064b.findViewById(R.id.folder_list);
        this.f26065c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f26063a));
        this.f26065c.setAdapter(this.d);
        this.f26064b.findViewById(R.id.rootView);
        this.l.setOnClickListener(new View.OnClickListener() { // from class: r11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f25782a.h(view);
            }
        });
    }

    public boolean g() {
        return this.d.c().size() == 0;
    }

    public void i(ImageView imageView) {
        this.f = imageView;
    }

    public void j(dm2 dm2Var) {
        this.d.h(dm2Var);
    }

    public void k(List<LocalMedia> list) {
        int i;
        try {
            List<LocalMediaFolder> listC = this.d.c();
            int size = listC.size();
            int size2 = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                LocalMediaFolder localMediaFolder = listC.get(i2);
                localMediaFolder.r(0);
                while (i < size2) {
                    i = (localMediaFolder.h().equals(list.get(i).n()) || localMediaFolder.a() == -1) ? 0 : i + 1;
                    localMediaFolder.r(1);
                    break;
                }
            }
            this.d.b(listC);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        try {
            if (Build.VERSION.SDK_INT == 24) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                showAtLocation(view, 0, 0, iArr[1] + view.getHeight());
            } else {
                super.showAsDropDown(view);
            }
            this.e = false;
            this.f.setImageDrawable(this.g);
            p8.b(this.f, true);
            this.l.animate().alpha(1.0f).setDuration(250L).setStartDelay(250L).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
