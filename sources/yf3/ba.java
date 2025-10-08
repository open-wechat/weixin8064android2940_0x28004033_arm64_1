package yf3;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI;

/* loaded from: classes.dex */
public class ba implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionSettingUI f435426d;

    public ba(PermissionSettingUI permissionSettingUI) {
        this.f435426d = permissionSettingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        PermissionSettingUI permissionSettingUI = this.f435426d;
        permissionSettingUI.hideVKB();
        permissionSettingUI.setResult(-1, new Intent());
        permissionSettingUI.finish();
        return true;
    }
}
