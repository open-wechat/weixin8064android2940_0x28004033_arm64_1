package zl2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderSelfHistoryContentFragment;
import java.util.List;

/* loaded from: classes2.dex */
public final class t0 extends po2.d {

    /* renamed from: b */
    public final /* synthetic */ w0 f446138b;

    public t0(w0 w0Var) {
        this.f446138b = w0Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List fragments() {
        return ph5.c0.d(new FinderSelfHistoryContentFragment(1), new FinderSelfHistoryContentFragment(0), new FinderSelfHistoryContentFragment(2));
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public po2.a0 tabContainer() {
        return new v0(this.f446138b);
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List tabs() {
        w0 w0Var = this.f446138b;
        return ph5.c0.d(new u0(w0Var, w0Var.getString(R.string.lw0)), new u0(w0Var, w0Var.getString(R.string.np3)), new u0(w0Var, w0Var.getString(R.string.np2)));
    }
}
