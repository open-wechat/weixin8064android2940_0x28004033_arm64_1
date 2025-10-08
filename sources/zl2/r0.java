package zl2;

import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;

/* loaded from: classes2.dex */
public final class r0 extends po2.l {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s0 f446135g;

    public r0(s0 s0Var) {
        this.f446135g = s0Var;
    }

    @Override // po2.l, po2.a0
    public void c(Window window) {
        kotlin.jvm.internal.o.g(window, "window");
        super.c(window);
        this.f329220e = (FinderTabLayout) this.f446135g.getRootView().findViewById(R.id.nup);
    }

    @Override // po2.a0
    public int d() {
        return R.id.nuq;
    }

    @Override // po2.l, po2.a0
    public int getLayoutId() {
        return R.layout.f45144e71;
    }
}
