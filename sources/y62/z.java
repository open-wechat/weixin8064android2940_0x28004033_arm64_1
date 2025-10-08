package y62;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class z extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public int f432295m;

    /* renamed from: n, reason: collision with root package name */
    public RelativeLayout f432296n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3() {
        RelativeLayout relativeLayout = this.f432296n;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
            relativeLayout.animate().translationY(com.tencent.mm.ui.nk.b(relativeLayout.getContext()).y).setDuration(200L).start();
            relativeLayout.postDelayed(new v(relativeLayout), 200L);
        }
    }

    @Override // d72.e
    public boolean onBackPress() {
        RelativeLayout relativeLayout = this.f432296n;
        if (!(relativeLayout != null && relativeLayout.getVisibility() == 0)) {
            return false;
        }
        N3();
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        RelativeLayout relativeLayout = (RelativeLayout) G3(R.id.etk, R.id.emz);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
            md2.k4 k4Var = md2.k4.f304092a;
            Context context = relativeLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (k4Var.Z1(context)) {
                View viewFindViewById = relativeLayout.findViewById(R.id.qjk);
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
                layoutParams2.width = com.tencent.mm.ui.nk.b(viewFindViewById.getContext()).y;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
            relativeLayout.setOnClickListener(w.f432027d);
            View viewFindViewById2 = relativeLayout.findViewById(R.id.b5i);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(new x(this));
            }
            View viewFindViewById3 = relativeLayout.findViewById(R.id.kao);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setOnClickListener(new y(this));
            }
        } else {
            relativeLayout = null;
        }
        this.f432296n = relativeLayout;
        View viewF3 = F3(R.id.ihv);
        if (viewF3 == null || (layoutParams = viewF3.getLayoutParams()) == null || !(layoutParams instanceof LinearLayout.LayoutParams)) {
            return;
        }
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin += com.tencent.mm.ui.nk.c(B3());
        viewF3.setLayoutParams(layoutParams);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        N3();
        this.f432296n = null;
    }
}
