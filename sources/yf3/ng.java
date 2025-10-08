package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.WxaBindBizInfoUI;

/* loaded from: classes8.dex */
public class ng implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaBindBizInfoUI f435782d;

    public ng(WxaBindBizInfoUI wxaBindBizInfoUI) {
        this.f435782d = wxaBindBizInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f435782d.finish();
        return false;
    }
}
