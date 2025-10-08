package yv2;

import android.view.MenuItem;
import com.tencent.mm.plugin.game.ui.tab.GameRouteUI;

/* loaded from: classes6.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameRouteUI f440010d;

    public a(GameRouteUI gameRouteUI) {
        this.f440010d = gameRouteUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GameRouteUI.f133314m;
        this.f440010d.Q6();
        return true;
    }
}
