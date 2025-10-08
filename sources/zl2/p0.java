package zl2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderMixCellFragment;
import com.tencent.mm.plugin.finder.feed.ui.FinderSelfHistoryFragment;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes2.dex */
public final class p0 extends po2.d {

    /* renamed from: b */
    public final boolean f446129b = j1.u().d().o(y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, false);

    /* renamed from: c */
    public final /* synthetic */ s0 f446130c;

    public p0(s0 s0Var) {
        this.f446130c = s0Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List fragments() {
        ArrayList arrayListD = ph5.c0.d(new FinderMixCellFragment());
        if (this.f446129b) {
            arrayListD.add(new FinderSelfHistoryFragment());
        }
        return arrayListD;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public po2.a0 tabContainer() {
        return new r0(this.f446130c);
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List tabs() {
        s0 s0Var = this.f446130c;
        ArrayList arrayListD = ph5.c0.d(new q0(s0Var.getString(R.string.lw1)));
        if (this.f446129b) {
            arrayListD.add(new q0(s0Var.getString(R.string.m9a)));
        }
        return arrayListD;
    }
}
