package yf3;

import android.R;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import java.lang.ref.WeakReference;
import vo4.a;

/* loaded from: classes7.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f435785d;

    /* renamed from: e, reason: collision with root package name */
    public final String f435786e;

    public o1(ContactInfoUI contactInfoUI, String str) {
        this.f435785d = new WeakReference(contactInfoUI);
        this.f435786e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView;
        ContactInfoUI contactInfoUI = (ContactInfoUI) this.f435785d.get();
        String str = this.f435786e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onNotifyChange contact %s", str);
        if (contactInfoUI == null || contactInfoUI.isFinishing() || contactInfoUI.isDestroyed()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onNotifyChange verify:%b, contact.user:%s, notify.user:%s", Boolean.valueOf(contactInfoUI.f144913i), contactInfoUI.f144916o.h1(), str);
        com.tencent.mm.storage.d3 d3Var = contactInfoUI.f144916o;
        if (d3Var == null || com.tencent.mm.sdk.platformtools.x8.K0(d3Var.h1())) {
            return;
        }
        if (contactInfoUI.f144916o.h1().equals(str) || contactInfoUI.f144916o.h1().equals(com.tencent.mm.storage.d3.K4(str))) {
            contactInfoUI.f144916o = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            a aVar = contactInfoUI.f144910f;
            if (aVar != null) {
                aVar.onDetach();
                if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
                    View viewN6 = contactInfoUI.N6(contactInfoUI.getWindow().getDecorView(), new x0$$a());
                    contactInfoUI.P = (viewN6 == null || (textView = (TextView) viewN6.findViewById(R.id.title)) == null) ? "" : textView.getText().toString();
                }
                ((com.tencent.mm.ui.base.preference.h0) contactInfoUI.f144909e).t();
            }
            contactInfoUI.initView();
            if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
                View decorView = contactInfoUI.getWindow().getDecorView();
                decorView.post(new m1(contactInfoUI, decorView, contactInfoUI.P));
            }
        }
    }
}
