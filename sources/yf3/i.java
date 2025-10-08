package yf3;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.AddDescriptionUI;

/* loaded from: classes.dex */
public class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddDescriptionUI f435630d;

    public i(AddDescriptionUI addDescriptionUI) {
        this.f435630d = addDescriptionUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = AddDescriptionUI.C;
        AddDescriptionUI addDescriptionUI = this.f435630d;
        addDescriptionUI.getClass();
        Intent intent = new Intent();
        intent.putExtra("Contact_get_desc_report_data", addDescriptionUI.f144903z);
        addDescriptionUI.setResult(-1, intent);
        AddDescriptionUI.L6(addDescriptionUI, true);
        addDescriptionUI.hideVKB();
        return false;
    }
}
