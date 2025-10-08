package zg4;

import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class x implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444754d;

    public x(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444754d = gestureGuardLogicUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        GestureGuardLogicUI gestureGuardLogicUI = this.f444754d;
        if (i17 == 0) {
            yg4.i.f436637a = SystemClock.elapsedRealtime();
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.fru), 0).show();
            int i18 = GestureGuardLogicUI.f171275z;
            gestureGuardLogicUI.O6();
        } else {
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.frb), 0).show();
        }
        gestureGuardLogicUI.f171286r = null;
        gestureGuardLogicUI.f171282n = null;
        return 0;
    }
}
