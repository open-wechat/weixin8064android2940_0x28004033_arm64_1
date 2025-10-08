package zb0;

import android.text.TextUtils;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public class w1 extends zh1.h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
        m2.j("WvFloatBallInfoEventListener", "onFloatBallInfoExposed, ballInfo:%s", ballInfo);
        com.tencent.mm.plugin.webview.ui.tools.floatball.w.w2(ballInfo);
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
        ((com.tencent.mm.plugin.webview.ui.tools.floatball.e0) com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174151f).M(ballInfo);
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        com.tencent.mm.plugin.webview.ui.tools.floatball.w.x2(ballInfo);
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174151f.getClass();
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
        com.tencent.mm.plugin.webview.ui.tools.floatball.h0 h0Var = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174146a;
        ((com.tencent.mm.plugin.webview.ui.tools.floatball.e0) com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174151f).w0(ballInfo);
        AtomicReference atomicReference = com.tencent.mm.plugin.webview.ui.tools.floatball.h0.f174150e;
        if (atomicReference.get() == null || ballInfo == null || !TextUtils.equals(((BallInfo) atomicReference.get()).f87637g, ballInfo.f87637g)) {
            return;
        }
        m2.j("WvFloatBallInfoEventListener", "content Float ball removed, %s", ballInfo.f87637g);
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().P((BallInfo) atomicReference.get());
    }
}
