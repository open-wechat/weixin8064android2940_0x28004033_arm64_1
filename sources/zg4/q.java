package zg4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class q implements DialogInterface.OnClickListener {
    public q(GestureGuardLogicUI gestureGuardLogicUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
