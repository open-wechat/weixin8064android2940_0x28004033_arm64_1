package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435953d;

    public t2(ContactMoreInfoUI contactMoreInfoUI) {
        this.f435953d = contactMoreInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f435953d.finish();
        return true;
    }
}
