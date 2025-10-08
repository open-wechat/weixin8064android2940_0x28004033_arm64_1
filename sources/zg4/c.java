package zg4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444725d;

    public c(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444725d = gestureGuardLogicUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        GestureGuardLogicUI gestureGuardLogicUI = this.f444725d;
        gestureGuardLogicUI.f171280i[gestureGuardLogicUI.f171279h].f444730c.b();
        gestureGuardLogicUI.getClass();
    }
}
