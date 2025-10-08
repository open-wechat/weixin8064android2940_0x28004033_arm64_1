package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f445891d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445892e;

    /* renamed from: f */
    public final /* synthetic */ sf2.j5 f445893f;

    public z1(com.tencent.mm.plugin.finder.live.plugin.i iVar, FinderLiveShopPromoteContainer finderLiveShopPromoteContainer, sf2.j5 j5Var) {
        this.f445891d = iVar;
        this.f445892e = finderLiveShopPromoteContainer;
        this.f445893f = j5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f445891d;
        if (iVar != null) {
            int i16 = FinderLiveShopPromoteContainer.f118880o;
            FinderLiveShopPromoteContainer finderLiveShopPromoteContainer = this.f445892e;
            finderLiveShopPromoteContainer.getClass();
            ld2.u.n(iVar, null, null, new p1(finderLiveShopPromoteContainer, iVar, this.f445893f, null), 3, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
