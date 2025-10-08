package zg4;

import bv4.n0;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.mb5;

/* loaded from: classes10.dex */
public class d implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f444726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444727e;

    public d(GestureGuardLogicUI gestureGuardLogicUI, h3 h3Var) {
        this.f444727e = gestureGuardLogicUI;
        this.f444726d = h3Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.GestureGuardLogicUI", String.format("Scene doSwitchOn, errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str), null);
        int i18 = GestureGuardLogicUI.f171275z;
        GestureGuardLogicUI gestureGuardLogicUI = this.f444727e;
        gestureGuardLogicUI.L6();
        if (i16 == 0 && i17 == 0) {
            yg4.i.j(((mb5) oVar.f66621b.f66604a).f404827d);
            GestureGuardLogicUI.K6(gestureGuardLogicUI);
            ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().k(1);
        }
        com.tencent.mm.plugin.walletlock.model.n.INSTANCE.i();
        h3 h3Var = this.f444726d;
        if (h3Var != null) {
            return h3Var.callback(i16, i17, str, oVar, n1Var);
        }
        return 0;
    }
}
