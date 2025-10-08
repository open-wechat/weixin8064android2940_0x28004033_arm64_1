package zg4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class w implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444753d;

    public w(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444753d = gestureGuardLogicUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        GestureGuardLogicUI gestureGuardLogicUI = this.f444753d;
        gestureGuardLogicUI.f171286r = null;
        gestureGuardLogicUI.f171282n = null;
        if (i17 == 0) {
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.frt), 0).show();
            gestureGuardLogicUI.R6(-1, 0, "open gesture ok");
        } else {
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.frb), 0).show();
            gestureGuardLogicUI.R6(-1, -1, "open gesture failed");
        }
        return 0;
    }
}
