package zl2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalMixFavFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderAllFeedGridFragment;
import java.util.List;

/* loaded from: classes2.dex */
public final class m extends po2.d {

    /* renamed from: b */
    public final /* synthetic */ p f446101b;

    public m(p pVar) {
        this.f446101b = pVar;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List fragments() {
        return ph5.c0.d(new FinderAllFeedGridFragment(0, true, 1, null), new FinderAllFeedGridFragment(102, true), new FinderAllFeedGridFragment(100, true), new FinderGlobalMixFavFragment());
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public boolean isDynamic() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public po2.a0 tabContainer() {
        return new o(this.f446101b);
    }

    @Override // com.tencent.mm.plugin.finder.view.tabcomp.FinderTabProvider, com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider
    public List tabs() {
        p pVar = this.f446101b;
        n nVar = new n(pVar, pVar.getString(R.string.lw0), 0, 0, this.f446101b.getString(R.string.lw0));
        p pVar2 = this.f446101b;
        n nVar2 = new n(pVar2, "", R.raw.icons_filled_channels_like_thick, R.raw.icons_filled_channels_like_bold, pVar2.getString(R.string.mhu));
        p pVar3 = this.f446101b;
        n nVar3 = new n(pVar3, "", R.raw.icons_outlined_star_new, R.raw.icons_outlined_star_new_bold, pVar3.getString(R.string.ms5));
        p pVar4 = this.f446101b;
        return ph5.c0.d(nVar, nVar2, nVar3, new n(pVar4, "", R.raw.icons_filled_channels_fav_thick, R.raw.icons_filled_channels_fav_bold, pVar4.getString(R.string.c__)));
    }
}
