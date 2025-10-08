package zg4;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.on4;

/* loaded from: classes10.dex */
public class j implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f444739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444740e;

    public j(GestureGuardLogicUI gestureGuardLogicUI, h3 h3Var) {
        this.f444740e = gestureGuardLogicUI;
        this.f444739d = h3Var;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.GestureGuardLogicUI", String.format("Scene doSwitchOff, errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str), null);
        int i18 = GestureGuardLogicUI.f171275z;
        GestureGuardLogicUI gestureGuardLogicUI = this.f444740e;
        gestureGuardLogicUI.L6();
        if (i16 == 0 && i17 == 0) {
            yg4.i.j(((on4) oVar.f66621b.f66604a).f406688d);
            yg4.f.b(false);
            gestureGuardLogicUI.f171284p = false;
            GestureGuardLogicUI.K6(gestureGuardLogicUI);
        }
        h3 h3Var = this.f444739d;
        if (h3Var != null) {
            return h3Var.callback(i16, i17, str, oVar, n1Var);
        }
        return 0;
    }
}
