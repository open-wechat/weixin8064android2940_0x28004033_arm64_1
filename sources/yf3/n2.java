package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435762d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435762d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        if (!kotlin.jvm.internal.o.b(contact.h1(), nt0.w1.s()) && contact.u2()) {
            int i16 = ContactMoreInfoUI.A;
            ContactMoreInfoUI contactMoreInfoUI = this.f435762d;
            contactMoreInfoUI.getClass();
            if (kotlin.jvm.internal.o.b(contact.h1(), nt0.w1.s())) {
                item.f15688q = bg3.f.f15698f;
            } else {
                int i17 = contact.I;
                contactMoreInfoUI.setTitle(i17 != 1 ? i17 != 2 ? R.string.bd2 : R.string.bcx : R.string.bcy);
                fs2.t tVar = new fs2.t();
                tVar.f233111c = contact.h1();
                tVar.f233121m = new z1(item, contactMoreInfoUI, contact);
                tVar.f233122n = contactMoreInfoUI.f144946z;
                tVar.f233110b = 5;
                ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ob(2, tVar);
            }
        }
        return oh5.f0.f319900a;
    }
}
