package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.ProfileSettingUI;

/* loaded from: classes7.dex */
public class oa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProfileSettingUI f435805d;

    public oa(ProfileSettingUI profileSettingUI) {
        this.f435805d = profileSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f435805d.finish();
        return true;
    }
}
