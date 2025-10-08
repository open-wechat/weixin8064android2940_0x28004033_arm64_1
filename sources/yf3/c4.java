package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.ContactSocialInfoUI;

/* loaded from: classes7.dex */
public class c4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactSocialInfoUI f435447d;

    public c4(ContactSocialInfoUI contactSocialInfoUI) {
        this.f435447d = contactSocialInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f435447d.finish();
        return true;
    }
}
