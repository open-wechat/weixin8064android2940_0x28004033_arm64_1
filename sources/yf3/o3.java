package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435788d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435788d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        com.tencent.mm.plugin.profile.j1 j1Var = com.tencent.mm.plugin.profile.j1.f144791a;
        ContactMoreInfoUI contactMoreInfoUI = this.f435788d;
        item.f15681g = j1Var.b(contact, contactMoreInfoUI.f144931h, contactMoreInfoUI);
        j1Var.b(contact, contactMoreInfoUI.f144931h, contactMoreInfoUI);
        return oh5.f0.f319900a;
    }
}
