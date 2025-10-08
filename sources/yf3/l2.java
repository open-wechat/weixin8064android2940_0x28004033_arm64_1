package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435712d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f435712d;
        contactMoreInfoUI.setTitle(R.string.n_c);
        item.f15681g = com.tencent.mm.plugin.profile.j1.f144791a.f(contact, contactMoreInfoUI, false);
        item.f15691t = new a2(contact, contactMoreInfoUI);
        return oh5.f0.f319900a;
    }
}
