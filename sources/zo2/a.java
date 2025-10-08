package zo2;

import aj0.c;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.i;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import md2.k4;
import xc2.e;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f446508d;

    public a(b bVar) {
        this.f446508d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/vote/FinderLiveAnchorVoteEntranceWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f446508d;
        i iVar = bVar.f446511f;
        if (iVar.v0()) {
            i.o1(iVar, bVar.f446512g, null, 2, null);
        } else if (((v0) iVar.S0().a(v0.class)).O5 != null) {
            c.e(bVar.f446510e, aj0.b.f3785n2, null, 2, null);
        } else {
            x0 x0Var = (x0) iVar.S0().a(x0.class);
            k4 k4Var = k4.f304092a;
            Context context = bVar.f446509d.getContext();
            o.f(context, "getContext(...)");
            k4Var.o1(context, x0Var.f444317q.getLong(0), x0Var.f444313m, x0Var.f444321u, ((v0) iVar.S0().a(v0.class)).f444185n);
        }
        e.b(e.f422337a, bVar.f446515m, false, false, 6, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/vote/FinderLiveAnchorVoteEntranceWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
