package yv2;

import android.view.MenuItem;
import com.tencent.mm.plugin.game.ui.tab.GameTabWebUI;

/* loaded from: classes6.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameTabWebUI f440024d;

    public j(GameTabWebUI gameTabWebUI) {
        this.f440024d = gameTabWebUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f440024d.C7();
        return true;
    }
}
