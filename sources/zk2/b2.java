package zk2;

import android.view.View;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShopPromoteContainer;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveShopPromoteContainer f445407d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f445408e;

    /* renamed from: f */
    public final /* synthetic */ sf2.j5 f445409f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.plugin.i f445410g;

    public b2(FinderLiveShopPromoteContainer finderLiveShopPromoteContainer, tb2.e eVar, sf2.j5 j5Var, com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f445407d = finderLiveShopPromoteContainer;
        this.f445408e = eVar;
        this.f445409f = j5Var;
        this.f445410g = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderLiveShopPromoteContainer.c(this.f445407d, this.f445408e, (qd2.m0) this.f445409f, this.f445410g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShopPromoteContainer$setRecordPlayView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
