package zl2;

import android.view.ViewGroup;
import android.view.Window;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;

/* loaded from: classes2.dex */
public final class o extends po2.l {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f446119g;

    public o(p pVar) {
        this.f446119g = pVar;
    }

    @Override // po2.l, po2.a0
    public void c(Window window) {
        kotlin.jvm.internal.o.g(window, "window");
        p pVar = this.f446119g;
        this.f329218c = (ViewPager) pVar.getRootView().findViewById(R.id.f42313th3);
        this.f329220e = (FinderTabLayout) pVar.getRootView().findViewById(R.id.f42311th1);
        if (!pVar.isBelongFragment()) {
            return;
        }
        FinderTabLayout finderTabLayout = this.f329220e;
        ViewGroup.LayoutParams layoutParams = finderTabLayout != null ? finderTabLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = pVar.getResources().getDimensionPixelSize(R.dimen.amd);
        }
        FinderTabLayout finderTabLayout2 = this.f329220e;
        if (finderTabLayout2 != null) {
            finderTabLayout2.setLayoutParams(layoutParams);
        }
        FinderTabLayout finderTabLayout3 = this.f329220e;
        if (finderTabLayout3 != null) {
            int dimension = (int) pVar.getResources().getDimension(R.dimen.f36462bl);
            int dimension2 = (int) pVar.getResources().getDimension(R.dimen.f36462bl);
            finderTabLayout3.f125060h = dimension;
            finderTabLayout3.f125061i = 0;
            finderTabLayout3.f125062m = dimension2;
            finderTabLayout3.f125063n = 0;
            finderTabLayout3.d();
        }
    }

    @Override // po2.a0
    public int d() {
        return R.id.f42312th2;
    }

    @Override // po2.l, po2.a0
    public int getLayoutId() {
        return R.layout.f45093b32;
    }
}
