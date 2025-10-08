package yf3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import vo4.a;

/* loaded from: classes7.dex */
public class l1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435711d;

    public l1(ContactInfoUI contactInfoUI) {
        this.f435711d = contactInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ContactInfoUI contactInfoUI = this.f435711d;
        fg3.g.b(contactInfoUI.f144916o.h1(), com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v.CTRL_INDEX, contactInfoUI.f144914m, contactInfoUI.A, contactInfoUI.getIntent());
        a aVar = contactInfoUI.f144910f;
        if ((aVar instanceof vo4.b) && ((vo4.b) aVar).onBackPress()) {
            return true;
        }
        contactInfoUI.finish();
        return true;
    }
}
