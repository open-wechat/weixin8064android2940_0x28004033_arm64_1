package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445872d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f445873e;

    /* renamed from: f */
    public final /* synthetic */ sf2.j5 f445874f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f445875g;

    public y1(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer, tb2.e eVar, sf2.j5 j5Var, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f445872d = finderLiveShopPromoteContainer;
        this.f445873e = eVar;
        this.f445874f = j5Var;
        this.f445875g = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveShopPromoteContainer.c(this.f445872d, this.f445873e, (qd2.m0) this.f445874f, this.f445875g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
