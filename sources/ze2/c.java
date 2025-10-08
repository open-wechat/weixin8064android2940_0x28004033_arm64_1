package ze2;

import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import oh5.f0;
import ye2.p0;

/* loaded from: classes2.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderVideoLayout f444410d;

    /* renamed from: e */
    public final /* synthetic */ m f444411e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f444412f;

    /* renamed from: g */
    public final /* synthetic */ s0 f444413g;

    /* renamed from: h */
    public final /* synthetic */ int f444414h;

    public c(FinderVideoLayout finderVideoLayout, m mVar, BaseFinderFeed baseFinderFeed, s0 s0Var, int i16) {
        this.f444410d = finderVideoLayout;
        this.f444411e = mVar;
        this.f444412f = baseFinderFeed;
        this.f444413g = s0Var;
        this.f444414h = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$convertMedia$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = this.f444410d.isSelectedToPlay;
        m mVar = this.f444411e;
        mVar.getClass();
        StringBuilder sb6 = new StringBuilder("setOnClickListener onMediaClick  ");
        BaseFinderFeed baseFinderFeed = this.f444412f;
        sb6.append(baseFinderFeed);
        sb6.append(", isViewSelected=");
        sb6.append(z16);
        m2.j("Finder.MegaVideoCardConvert", sb6.toString(), null);
        String str = baseFinderFeed instanceof af2.a ? ((af2.a) baseFinderFeed).f2892i : "";
        com.tencent.mm.plugin.finder.megavideo.topstory.flow.e eVar = mVar.f444441e;
        if (eVar != null) {
            ((p0) eVar).m(this.f444413g, this.f444414h, str, mVar.f444447n);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            mVar.getClass();
            m2.e("Finder.MegaVideoCardConvert", "video container click but action callback is null!", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/megavideo/topstory/flow/convert/MegaVideoCardConvert$convertMedia$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
