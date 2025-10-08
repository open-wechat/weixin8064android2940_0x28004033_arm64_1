package y62;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.h90;
import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGameDataView;
import com.tencent.rtmp.ui.TXCloudVideoView;
import wq4.g21;
import wq4.j42;
import wq4.k42;
import wq4.v61;

/* loaded from: classes3.dex */
public final class ze extends d72.b {

    /* renamed from: m */
    public final String f432336m;

    /* renamed from: n */
    public d72.c0 f432337n;

    /* renamed from: o */
    public FinderLiveGameDataView f432338o;

    /* renamed from: p */
    public boolean f432339p;

    /* renamed from: q */
    public int f432340q;

    /* renamed from: r */
    public final oh5.g f432341r;

    /* renamed from: s */
    public int f432342s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f432336m = "Finder.LiveGameDataBannerController";
        this.f432341r = oh5.h.a(new ve(this));
    }

    public final int N3() {
        FinderLiveGameDataView finderLiveGameDataView;
        ViewGroup.LayoutParams layoutParams;
        FinderLiveGameDataView finderLiveGameDataView2 = this.f432338o;
        if (!(finderLiveGameDataView2 != null ? finderLiveGameDataView2.isShown() : false) || (finderLiveGameDataView = this.f432338o) == null || (layoutParams = finderLiveGameDataView.getLayoutParams()) == null) {
            return 0;
        }
        return layoutParams.height;
    }

    public final void O3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f432336m, str + " hideGameDataCard", null);
        d72.c0 c0Var = this.f432337n;
        if (c0Var != null) {
            c0Var.c(8);
        }
    }

    public final void P3(String source, long j16) {
        kotlin.jvm.internal.o.g(source, "source");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(source);
        sb6.append(" postReleaseTask,gameDataView:");
        FinderLiveGameDataView finderLiveGameDataView = this.f432338o;
        sb6.append(finderLiveGameDataView != null ? finderLiveGameDataView.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(this.f432336m, sb6.toString(), null);
        FinderLiveGameDataView finderLiveGameDataView2 = this.f432338o;
        if (finderLiveGameDataView2 != null) {
            finderLiveGameDataView2.postDelayed((Runnable) ((oh5.n) this.f432341r).getValue(), j16);
        }
    }

    public final void Q3(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        S3(source);
        O3(source);
        R3(source);
    }

    public final void R3(String source) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f432336m, source + " releaseGameDataCard", null);
        FinderLiveGameDataView finderLiveGameDataView = this.f432338o;
        if (finderLiveGameDataView != null) {
            kotlin.jvm.internal.o.g(source, "source");
            com.tencent.mm.sdk.platformtools.m2.j(finderLiveGameDataView.f109537f, "release: source=" + source + ", liteAppView=" + finderLiveGameDataView.f109544p, null);
            View view = finderLiveGameDataView.f109544p;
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
            finderLiveGameDataView.f109544p = null;
        }
        this.f432338o = null;
        this.f432337n = null;
    }

    public final void S3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f432336m, str + " removeReleaseTask", null);
        FinderLiveGameDataView finderLiveGameDataView = this.f432338o;
        if (finderLiveGameDataView != null) {
            finderLiveGameDataView.removeCallbacks((Runnable) ((oh5.n) this.f432341r).getValue());
        }
    }

    public final void T3() {
        boolean z16 = this.f432339p;
        String str = this.f432336m;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startPollingBannerData is done", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "startPollingBannerData", null);
        this.f432339p = true;
        j42 j42Var = new j42();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.e(20, j42Var, new we(this, k42.class), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0327  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object U3(kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ze.U3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // d72.b, d72.l0
    public boolean k() {
        return ((zd2.g0) business(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f432336m, "onLiveActivate", null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        com.tencent.mm.sdk.platformtools.m2.j(this.f432336m, "stopPollingBannerData have startPolling:" + this.f432339p, null);
        qb2.nc.f334695h.f(20);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        h90 h90Var;
        super.onLiveMsg(g21Var);
        if (I3()) {
            return;
        }
        FinderLiveGameDataView finderLiveGameDataView = this.f432338o;
        if (!(finderLiveGameDataView != null ? finderLiveGameDataView.isShown() : false) || (h90Var = (h90) E3(h90.class)) == null) {
            return;
        }
        TXCloudVideoView tXCloudVideoViewZ1 = h90Var.z1();
        int[] iArr = new int[2];
        tXCloudVideoViewZ1.getLocationOnScreen(iArr);
        int i16 = this.f432340q;
        if (i16 <= 0 || iArr[1] == i16 || tXCloudVideoViewZ1.getHeight() <= 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f432336m, "onLiveMsg previewLocY change from " + this.f432340q + " to " + iArr[1], null);
        this.f432340q = iArr[1];
        xb0 xb0Var = (xb0) E3(xb0.class);
        if (xb0Var != null) {
            xb0Var.u1(iArr[0], iArr[1], tXCloudVideoViewZ1.getHeight());
        }
        com.tencent.mm.plugin.finder.live.plugin.tx txVar = (com.tencent.mm.plugin.finder.live.plugin.tx) E3(com.tencent.mm.plugin.finder.live.plugin.tx.class);
        if (txVar != null) {
            txVar.s1(iArr[0], iArr[1], tXCloudVideoViewZ1.getHeight());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        T3();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (((zd2.v0) business(zd2.v0.class)).W4()) {
            T3();
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Q3("onViewUnmount");
        this.f432340q = 0;
    }
}
