package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435367d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435367d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f435367d;
        contactMoreInfoUI.getClass();
        if (!contact.u2() || contactMoreInfoUI.N6()) {
            item.f15681g = "";
        } else {
            zu4.d dVar = zu4.e.f447591a;
            String strH1 = contact.h1();
            long jC = dVar.c(strH1 != null ? strH1 : "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactMoreInfoUI", "[initFriendSourceTime] time:%s", Long.valueOf(jC));
            if (jC > 0) {
                item.f15681g = qp4.m1.d(contactMoreInfoUI.getString(R.string.fe4), jC);
            }
        }
        return oh5.f0.f319900a;
    }
}
