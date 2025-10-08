package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class z3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f436112d;

    /* renamed from: e */
    public final /* synthetic */ int f436113e;

    public z3(ContactMoreInfoUI contactMoreInfoUI, int i16) {
        this.f436112d = contactMoreInfoUI;
        this.f436113e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContactMoreInfoUI contactMoreInfoUI = this.f436112d;
        ContactMoreInfoUI.L6(contactMoreInfoUI, contactMoreInfoUI.f144930g, this.f436113e);
    }
}
