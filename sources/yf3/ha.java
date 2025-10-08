package yf3;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.PermissionSettingUI2;

/* loaded from: classes.dex */
public class ha implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionSettingUI2 f435622d;

    public ha(PermissionSettingUI2 permissionSettingUI2) {
        this.f435622d = permissionSettingUI2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        PermissionSettingUI2 permissionSettingUI2 = this.f435622d;
        permissionSettingUI2.hideVKB();
        permissionSettingUI2.setResult(-1, new Intent());
        permissionSettingUI2.finish();
        return true;
    }
}
