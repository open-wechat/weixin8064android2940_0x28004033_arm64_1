package zg4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;
import java.util.List;

/* loaded from: classes10.dex */
public class b implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f444721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444722e;

    public b(GestureGuardLogicUI gestureGuardLogicUI, List list) {
        this.f444722e = gestureGuardLogicUI;
        this.f444721d = list;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        GestureGuardLogicUI gestureGuardLogicUI = this.f444722e;
        if (i17 == 0) {
            gestureGuardLogicUI.f171284p = false;
            gestureGuardLogicUI.f171285q = 0;
            yg4.i.g();
            yg4.i.e();
            yg4.i.f();
            gestureGuardLogicUI.f171283o = this.f444721d;
            gestureGuardLogicUI.f171278g = 1;
            gestureGuardLogicUI.P6();
        } else if (i17 == -3) {
            gestureGuardLogicUI.f171285q++;
            gestureGuardLogicUI.f171278g = 2;
            gestureGuardLogicUI.P6();
        } else {
            co.a.makeText(gestureGuardLogicUI, gestureGuardLogicUI.getString(R.string.frc), 0).show();
        }
        return 0;
    }
}
