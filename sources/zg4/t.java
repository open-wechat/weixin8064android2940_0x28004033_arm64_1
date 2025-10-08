package zg4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class t implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444750d;

    public t(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444750d = gestureGuardLogicUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        GestureGuardLogicUI gestureGuardLogicUI = this.f444750d;
        if (i17 == 0) {
            yg4.i.g();
            yg4.i.e();
            yg4.i.f();
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.frs), 0).show();
        } else {
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.frb), 0).show();
        }
        gestureGuardLogicUI.f171286r = null;
        gestureGuardLogicUI.getClass();
        gestureGuardLogicUI.finish();
        return 0;
    }
}
