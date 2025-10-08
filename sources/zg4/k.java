package zg4;

import android.view.MenuItem;
import com.tencent.mm.plugin.walletlock.gesture.ui.GestureGuardLogicUI;

/* loaded from: classes10.dex */
public class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GestureGuardLogicUI f444741d;

    public k(GestureGuardLogicUI gestureGuardLogicUI) {
        this.f444741d = gestureGuardLogicUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GestureGuardLogicUI.f171275z;
        GestureGuardLogicUI gestureGuardLogicUI = this.f444741d;
        if (gestureGuardLogicUI.M6()) {
            return true;
        }
        gestureGuardLogicUI.R6(0, 4, "user cancel when setting gesture");
        return true;
    }
}
