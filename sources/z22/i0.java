package z22;

import com.tencent.mm.view.HeadFooterLayout;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes3.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f441191d;

    public i0(n0 n0Var) {
        this.f441191d = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n0 n0Var = this.f441191d;
        HeadFooterLayout headFooterLayoutA = n0Var.a(n0Var);
        WxRefreshLayout wxRefreshLayoutB = n0Var.b(n0Var);
        if (headFooterLayoutA == null && wxRefreshLayoutB == null) {
            return;
        }
        if ((headFooterLayoutA != null ? headFooterLayoutA.getOverCallback() : null) == null) {
            if ((wxRefreshLayoutB != null ? wxRefreshLayoutB.getOverScrollCallback() : null) != null) {
                return;
            }
            h0 h0Var = new h0(n0Var);
            if (wxRefreshLayoutB != null) {
                wxRefreshLayoutB.setOverScrollCallback(new g0(h0Var));
            }
            if (headFooterLayoutA == null) {
                return;
            }
            headFooterLayoutA.setOverCallback(h0Var);
        }
    }
}
