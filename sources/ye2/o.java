package ye2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class o implements o4 {

    /* renamed from: d */
    public final /* synthetic */ BaseFinderFeed f435176d;

    /* renamed from: e */
    public final /* synthetic */ p0 f435177e;

    public o(BaseFinderFeed baseFinderFeed, p0 p0Var) {
        this.f435176d = baseFinderFeed;
        this.f435177e = p0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (this.f435176d.C0()) {
            return;
        }
        p0 p0Var = this.f435177e;
        g4Var.j(99, p0Var.f435180a.getResources().getString(R.string.gyz), R.raw.finder_feed_dislike_new, p0Var.f435180a.getResources().getColor(R.color.UN_BW_0_Alpha_0_8), false);
    }
}
