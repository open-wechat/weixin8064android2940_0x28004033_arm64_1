package zb0;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class t1 extends zh1.h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
        m2.j("WvFloatBallInfoEventListener", "onFloatBallInfoExposed, ballInfo:%s", ballInfo);
        com.tencent.mm.plugin.webview.ui.tools.floatball.w.w2(ballInfo);
    }

    @Override // zh1.h0, zh1.a0
    public void M0(BallInfo ballInfo) {
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174150e.set(ballInfo);
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        com.tencent.mm.plugin.webview.ui.tools.floatball.w.x2(ballInfo);
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
        AtomicReference atomicReference = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174150e;
        BallInfo ballInfo2 = (BallInfo) atomicReference.get();
        if (kotlin.jvm.internal.o.b(ballInfo2 != null ? ballInfo2.f87637g : null, ballInfo != null ? ballInfo.f87637g : null)) {
            atomicReference.set(null);
        }
    }

    @Override // zh1.h0, zh1.a0
    public void z2(BallInfo ballInfo) {
        if (ballInfo != null) {
            com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
            if (com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174148c.isEmpty()) {
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().P(ballInfo);
            }
        }
    }
}
