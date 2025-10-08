package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import is4.a;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435634d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435634d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        String strF0 = contact.F0();
        ContactMoreInfoUI contactMoreInfoUI = this.f435634d;
        if (strF0 == null) {
            com.tencent.mm.storage.v9 v9Var = contactMoreInfoUI.f144931h;
            strF0 = v9Var != null ? v9Var.field_conRemark : null;
            if (strF0 == null) {
                strF0 = "";
            }
        }
        item.f15681g = strF0;
        if (wk5.n0.K(strF0)) {
            item.f15681g = contact.k2();
            item.f15685n = Integer.valueOf(a.d(contactMoreInfoUI, R.color.a84));
        } else {
            item.f15685n = Integer.valueOf(a.d(contactMoreInfoUI, R.color.adg));
        }
        kotlinx.coroutines.l.d(us4.m.b(contactMoreInfoUI), kotlinx.coroutines.p1.f293214a, null, new f3(contactMoreInfoUI, contact, item, null), 2, null);
        return oh5.f0.f319900a;
    }
}
