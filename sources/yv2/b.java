package yv2;

import com.tencent.mm.plugin.game.model.z2;
import com.tencent.mm.plugin.game.ui.tab.GameRouteUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import vv2.c2;

/* loaded from: classes6.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c2 f440011d;

    /* renamed from: e */
    public final /* synthetic */ GameRouteUI f440012e;

    public b(GameRouteUI gameRouteUI, c2 c2Var) {
        this.f440012e = gameRouteUI;
        this.f440011d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c2 c2Var = this.f440011d;
        z2.L(c2Var);
        GameRouteUI gameRouteUI = this.f440012e;
        if (c2Var == null || x8.L0(c2Var.f386311d)) {
            m2.e("MicroMsg.GameRouteUI", "get GameIndex4TabNavData err", null);
            int i16 = GameRouteUI.f133314m;
            gameRouteUI.Q6();
        } else {
            LinkedList linkedList = c2Var.f386311d;
            int i17 = GameRouteUI.f133314m;
            gameRouteUI.R6(linkedList, false);
        }
    }
}
