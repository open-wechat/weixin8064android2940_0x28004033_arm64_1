package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435656d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435656d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f435656d;
        contactMoreInfoUI.getClass();
        com.tencent.mm.plugin.profile.j1.f144791a.a(contact, new LifecycleScope("MicroMsg.ContactMoreInfoUI", contactMoreInfoUI, 0, 4, null), d2.f435476d, new h2(item, contactMoreInfoUI, contact));
        return oh5.f0.f319900a;
    }
}
