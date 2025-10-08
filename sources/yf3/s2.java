package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435920d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        bg3.f fVar = contact.u2() ? bg3.f.f15698f : bg3.f.f15697e;
        int i16 = ContactMoreInfoUI.A;
        this.f435920d.M6(item, contact, fVar, false);
        return oh5.f0.f319900a;
    }
}
