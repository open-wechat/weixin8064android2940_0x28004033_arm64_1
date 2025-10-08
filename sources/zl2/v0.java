package zl2;

import android.view.ViewGroup;
import android.view.Window;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;

/* loaded from: classes2.dex */
public final class v0 extends po2.l {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w0 f446143g;

    public v0(w0 w0Var) {
        this.f446143g = w0Var;
    }

    @Override // po2.l, po2.a0
    public void c(Window window) {
        kotlin.jvm.internal.o.g(window, "window");
        w0 w0Var = this.f446143g;
        this.f329218c = (ViewPager) w0Var.getRootView().findViewById(R.id.tul);
        FinderTabLayout finderTabLayout = (FinderTabLayout) w0Var.getRootView().findViewById(R.id.tuj);
        this.f329220e = finderTabLayout;
        ViewGroup.LayoutParams layoutParams = finderTabLayout != null ? finderTabLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = w0Var.getResources().getDimensionPixelSize(R.dimen.amd);
        }
        FinderTabLayout finderTabLayout2 = this.f329220e;
        if (finderTabLayout2 != null) {
            finderTabLayout2.setLayoutParams(layoutParams);
        }
        FinderTabLayout finderTabLayout3 = this.f329220e;
        if (finderTabLayout3 != null) {
            int dimension = (int) w0Var.getResources().getDimension(R.dimen.f36462bl);
            int dimension2 = (int) w0Var.getResources().getDimension(R.dimen.f36462bl);
            finderTabLayout3.f125060h = dimension;
            finderTabLayout3.f125061i = 0;
            finderTabLayout3.f125062m = dimension2;
            finderTabLayout3.f125063n = 0;
            finderTabLayout3.d();
        }
    }

    @Override // po2.a0
    public int d() {
        return R.id.tuk;
    }

    @Override // po2.l, po2.a0
    public int getLayoutId() {
        return R.layout.f45145e72;
    }
}
