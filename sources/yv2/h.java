package yv2;

import android.view.MenuItem;
import com.tencent.mm.plugin.game.ui.tab.GameTabHomeUI;

/* loaded from: classes6.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameTabHomeUI f440022d;

    public h(GameTabHomeUI gameTabHomeUI) {
        this.f440022d = gameTabHomeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = GameTabHomeUI.E;
        this.f440022d.R6();
        return true;
    }
}
