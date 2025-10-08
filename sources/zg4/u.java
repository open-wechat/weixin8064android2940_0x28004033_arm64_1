package zg4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class u implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444751d;

    public u(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444751d = gestureGuardLogicUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        GestureGuardLogicUI gestureGuardLogicUI = this.f444751d;
        if (i17 == 0) {
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.fru), 0).show();
            g0.INSTANCE.c(11474, new Object[0]);
        } else {
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.frb), 0).show();
        }
        gestureGuardLogicUI.f171286r = null;
        gestureGuardLogicUI.f171282n = null;
        gestureGuardLogicUI.finish();
        return 0;
    }
}
