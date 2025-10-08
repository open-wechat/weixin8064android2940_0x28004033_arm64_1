package y62;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.FinderLiveProductSizeAssistPanelView;
import wq4.cu2;
import wq4.yw3;

/* loaded from: classes3.dex */
public final class zo extends d72.b {

    /* renamed from: m */
    public final String f432360m;

    /* renamed from: n */
    public yw3 f432361n;

    /* renamed from: o */
    public cu2 f432362o;

    /* renamed from: p */
    public String f432363p;

    /* renamed from: q */
    public boolean f432364q;

    /* renamed from: r */
    public d72.c0 f432365r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432360m = "LiveProductSizeAssistPanelController";
        this.f432363p = "";
    }

    public final void N3() {
        yw3 yw3Var = this.f432361n;
        StringBuilder sb6 = new StringBuilder("refreshLiteAppView appId:");
        sb6.append(yw3Var != null ? yw3Var.getString(0) : null);
        sb6.append(", path=");
        sb6.append(yw3Var != null ? yw3Var.getString(1) : null);
        sb6.append(", query=");
        sb6.append(yw3Var != null ? yw3Var.getString(2) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f432360m, sb6.toString(), null);
        if (yw3Var != null) {
            String string = yw3Var.getString(0);
            if (!(string == null || string.length() == 0)) {
                ld2.u.p(this, null, null, new yo(this, yw3Var, null), 3, null);
                return;
            }
        }
        O3("LiteAppIsNull");
    }

    public final void O3(String source) {
        FinderLiveProductSizeAssistPanelView finderLiveProductSizeAssistPanelView = (FinderLiveProductSizeAssistPanelView) F3(R.id.ra_);
        if (finderLiveProductSizeAssistPanelView != null) {
            d72.c0 c0Var = this.f432365r;
            if (c0Var != null) {
                c0Var.c(8);
            }
            if (finderLiveProductSizeAssistPanelView.getTag() != null) {
                kotlin.jvm.internal.o.g(source, "source");
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveProductSizeAssistPanelView", "release: source=" + source + ", liteAppView=" + finderLiveProductSizeAssistPanelView.f109713f, null);
                finderLiveProductSizeAssistPanelView.setTag(null);
                View view = finderLiveProductSizeAssistPanelView.f109713f;
                if (view != null) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(view);
                    }
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                    if (view instanceof WxaLiteAppBaseView) {
                        ((WxaLiteAppBaseView) view).g();
                    }
                }
                finderLiveProductSizeAssistPanelView.f109713f = null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        O3("onLiveEnd");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        N3();
        FinderLiveProductSizeAssistPanelView finderLiveProductSizeAssistPanelView = (FinderLiveProductSizeAssistPanelView) F3(R.id.ra_);
        if (finderLiveProductSizeAssistPanelView != null) {
            d72.c0 c0Var = new d72.c0(finderLiveProductSizeAssistPanelView, new d72.c());
            this.f208505i = new uo(c0Var);
            this.f432365r = c0Var;
        }
        ld2.u.p(this, null, null, new wo(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f432365r = null;
        O3("onViewUnmount");
    }
}
