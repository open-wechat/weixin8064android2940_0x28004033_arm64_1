package zb0;

import com.tencent.mm.app.q2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class q1 extends q2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f443314d = true;

    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        com.tencent.mm.plugin.webview.modeltools.z.da().f173321n = false;
        com.tencent.mm.plugin.webview.modeltools.z.da().getClass();
        com.tencent.mm.plugin.webview.modeltools.u0 u0Var = com.tencent.mm.plugin.webview.modeltools.u0.f173298a;
        if (((Boolean) ((oh5.n) com.tencent.mm.plugin.webview.modeltools.u0.f173301d).getValue()).booleanValue() && ((Boolean) ((oh5.n) com.tencent.mm.plugin.webview.modeltools.u0.f173300c).getValue()).booleanValue()) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.WebViewPreloadRenderProcessHelper", "cleanPreload", null);
            ah0.v.V(new com.tencent.mm.plugin.webview.modeltools.p0(jCurrentTimeMillis));
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        com.tencent.mm.plugin.webview.modeltools.z.da().f173321n = true;
        if (this.f443314d) {
            this.f443314d = false;
        } else {
            com.tencent.mm.plugin.webview.modeltools.z.da().getClass();
            com.tencent.mm.plugin.webview.modeltools.u0.f173298a.a();
        }
    }
}
