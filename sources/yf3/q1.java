package yf3;

import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import java.lang.ref.WeakReference;
import vo4.a;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f435837d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.storage.v9 f435838e;

    public q1(ContactInfoUI contactInfoUI, com.tencent.mm.storage.v9 v9Var) {
        this.f435837d = new WeakReference(contactInfoUI);
        this.f435838e = v9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ContactInfoUI contactInfoUI = (ContactInfoUI) this.f435837d.get();
        com.tencent.mm.storage.v9 v9Var = this.f435838e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onNotifyChange stranger %s", v9Var);
        if (contactInfoUI == null || contactInfoUI.isFinishing() || contactInfoUI.isDestroyed()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onNotifyChange verify:%b, contact.user:%s, notify.user:%s", Boolean.valueOf(contactInfoUI.f144913i), contactInfoUI.f144916o.h1(), v9Var);
        com.tencent.mm.storage.d3 d3Var = contactInfoUI.f144916o;
        if (d3Var == null || v9Var == null || com.tencent.mm.sdk.platformtools.x8.K0(d3Var.h1()) || !contactInfoUI.f144916o.h1().equals(v9Var.field_encryptUsername) || nt0.b2.S(contactInfoUI.f144916o.h1())) {
            return;
        }
        contactInfoUI.f144916o.y1(v9Var.field_conRemark);
        contactInfoUI.getIntent().putExtra("Contact_User", contactInfoUI.f144916o.h1());
        a aVar = contactInfoUI.f144910f;
        if (aVar != null) {
            aVar.onDetach();
            ((com.tencent.mm.ui.base.preference.h0) contactInfoUI.f144909e).t();
        }
        contactInfoUI.initView();
    }
}
