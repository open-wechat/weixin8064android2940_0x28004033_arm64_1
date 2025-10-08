package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import oh5.a;

/* loaded from: classes.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f436065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f436065d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f436065d;
        contactMoreInfoUI.getClass();
        String str = null;
        try {
            if (kotlin.jvm.internal.o.b(nt0.w1.s(), contact.h1())) {
                nt0.na naVarB = nt0.na.b();
                if (naVarB != null) {
                    str = naVarB.f314352e;
                }
            } else {
                String stringExtra = contactMoreInfoUI.getIntent().getStringExtra("Contact_Signature");
                if (stringExtra != null) {
                    str = stringExtra.length() == 0 ? contact.V : stringExtra;
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactMoreInfoUI", th6.getMessage() + '\n' + th6.getCause() + '\n' + a.b(th6), null);
        }
        if (str == null) {
            str = "";
        }
        String string = wk5.n0.q0(str).toString();
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        item.f15681g = com.tencent.mm.pluginsdk.ui.span.a0.i(contactMoreInfoUI, string);
        return oh5.f0.f319900a;
    }
}
