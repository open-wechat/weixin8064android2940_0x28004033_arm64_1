package yv2;

import android.view.MenuItem;
import com.tencent.mm.plugin.game.ui.tab.GameTabBridgeUI;

/* loaded from: classes6.dex */
public class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameTabBridgeUI f440020d;

    public f(GameTabBridgeUI gameTabBridgeUI) {
        this.f440020d = gameTabBridgeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GameTabBridgeUI.f133316m;
        this.f440020d.Q6();
        return true;
    }
}
