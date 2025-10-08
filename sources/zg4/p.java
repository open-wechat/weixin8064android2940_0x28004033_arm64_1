package zg4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444748d;

    public p(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444748d = gestureGuardLogicUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        int i17 = GestureGuardLogicUI.f171275z;
        GestureGuardLogicUI gestureGuardLogicUI = this.f444748d;
        gestureGuardLogicUI.N6();
        gestureGuardLogicUI.R6(0, 4, "user cancel when setting gesture");
    }
}
