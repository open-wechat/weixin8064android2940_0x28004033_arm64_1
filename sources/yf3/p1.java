package yf3;

import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import java.lang.ref.WeakReference;
import vo4.a;

/* loaded from: classes7.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f435816d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.storage.y6 f435817e;

    public p1(ContactInfoUI contactInfoUI, com.tencent.mm.storage.y6 y6Var) {
        this.f435816d = new WeakReference(contactInfoUI);
        this.f435817e = y6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContactInfoUI contactInfoUI = (ContactInfoUI) this.f435816d.get();
        com.tencent.mm.storage.y6 y6Var = this.f435817e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onNotifyFriendUserChange user: %s", y6Var);
        if (contactInfoUI == null || contactInfoUI.isFinishing() || contactInfoUI.isDestroyed()) {
            return;
        }
        Object[] objArr = new Object[3];
        objArr[0] = contactInfoUI.f144916o.h1();
        objArr[1] = y6Var != null ? y6Var.field_encryptUsername : "";
        objArr[2] = y6Var.field_username;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onNotifyFriendUserChange contact.user:%s, notify.user:%s, friendUser:%s", objArr);
        com.tencent.mm.storage.d3 d3Var = contactInfoUI.f144916o;
        if (d3Var == null || y6Var == null || com.tencent.mm.sdk.platformtools.x8.K0(d3Var.h1()) || !contactInfoUI.f144916o.h1().equals(y6Var.field_encryptUsername) || nt0.b2.S(contactInfoUI.f144916o.h1())) {
            return;
        }
        String str = y6Var.field_username;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !str.equals(contactInfoUI.f144916o.h1())) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1430, 4);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            contactInfoUI.f144916o = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        }
        contactInfoUI.getIntent().putExtra("Contact_User", contactInfoUI.f144916o.h1());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "new contact user:%s", contactInfoUI.f144916o.h1());
        a aVar = contactInfoUI.f144910f;
        if (aVar != null) {
            aVar.onDetach();
            ((com.tencent.mm.ui.base.preference.h0) contactInfoUI.f144909e).t();
        }
        contactInfoUI.initView();
    }
}
