package ya2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.d0;
import com.tencent.mm.ui.sj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import y62.q2;
import zd2.d4;
import zd2.v0;

/* loaded from: classes3.dex */
public final class h extends d0 {
    public final tb2.e H;
    public final n92.c I;

    /* renamed from: J, reason: collision with root package name */
    public final n92.e f433403J;
    public View K;
    public View L;
    public final oh5.g M;
    public final oh5.g N;
    public TextView P;
    public TextView Q;
    public View R;
    public final f S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, tb2.e liveData, n92.c pluginAbility, n92.e userInterface) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        this.H = liveData;
        this.I = pluginAbility;
        this.f433403J = userInterface;
        this.M = oh5.h.a(new c(this));
        this.N = oh5.h.a(new g(context, this));
        this.S = new f(this);
    }

    public static final j Q(h hVar) {
        return (j) ((oh5.n) hVar.M).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.R = rootView;
        View viewFindViewById = rootView.findViewById(R.id.imn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.K = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.enl);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.L = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.rmg);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.P = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.s5g);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.Q = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.gz9);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        sj.a((TextView) viewFindViewById5);
        K(R.color.f35330a);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void H() throws Resources.NotFoundException {
        super.H();
        n92.c cVar = this.I;
        q2 q2Var = (q2) cVar.getController(q2.class);
        if (q2Var != null) {
            q2Var.N3(0, ((v0) cVar.m().a(v0.class)).f444195p, ((d4) cVar.m().a(d4.class)).T.f405538g, new d(this));
        }
    }

    public final void R(boolean z16) {
        if (z16) {
            View view = this.K;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.L;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("contentView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.K;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.L;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/mic/widget/applypanel/FinderLiveAnchorPayLinkPanel", "showLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View j() {
        View viewInflate = LayoutInflater.from(this.f111497e).inflate(R.layout.e58, (ViewGroup) null);
        Objects.toString(viewInflate);
        kotlin.jvm.internal.o.d(viewInflate);
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dqs;
    }
}
