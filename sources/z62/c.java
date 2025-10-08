package z62;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import d72.e;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class c extends d72.b implements e {

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f442058m;

    /* renamed from: n, reason: collision with root package name */
    public AnchorMilestoneShareView f442059n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LiveRoomControllerStore store) {
        super(store);
        o.g(store, "store");
    }

    public final void N3() {
        AnchorMilestoneShareView anchorMilestoneShareView = this.f442059n;
        if (anchorMilestoneShareView != null) {
            ViewParent parent = anchorMilestoneShareView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(anchorMilestoneShareView);
            }
            this.f442059n = null;
        }
        RelativeLayout relativeLayout = this.f442058m;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    @Override // d72.e
    public boolean onBackPress() {
        RelativeLayout relativeLayout = this.f442058m;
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
        o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        RelativeLayout relativeLayout = (RelativeLayout) G3(R.id.syt, R.id.sys);
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
            relativeLayout.setOnClickListener(new a(this));
        } else {
            relativeLayout = null;
        }
        this.f442058m = relativeLayout;
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        N3();
        this.f442058m = null;
    }
}
