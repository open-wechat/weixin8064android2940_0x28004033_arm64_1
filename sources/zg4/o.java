package zg4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444747d;

    public o(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444747d = gestureGuardLogicUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        GestureGuardLogicUI gestureGuardLogicUI = this.f444747d;
        gestureGuardLogicUI.onClick(gestureGuardLogicUI.f171280i[gestureGuardLogicUI.f171279h].f444731d);
    }
}
