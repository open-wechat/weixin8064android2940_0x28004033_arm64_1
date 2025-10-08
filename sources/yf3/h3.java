package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435603d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435603d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 it = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f435603d;
        contactMoreInfoUI.getClass();
        Object objL = rg0.j1.u().d().l(9, null);
        int iQ1 = com.tencent.mm.sdk.platformtools.x8.q1(objL instanceof Integer ? (Integer) objL : null);
        contactMoreInfoUI.f144941u = contactMoreInfoUI.getIntent().getLongExtra("Contact_Uin", 0L);
        String stringExtra = contactMoreInfoUI.getIntent().getStringExtra("Contact_QQNick");
        contactMoreInfoUI.f144942v = stringExtra;
        if (contactMoreInfoUI.f144941u != 0 && iQ1 != 0) {
            if (stringExtra != null) {
                if (stringExtra.length() == 0) {
                    long j16 = contactMoreInfoUI.f144941u;
                    rz0.w1 w1VarSa = nz0.k.sa();
                    rz0.v1 v1VarG = w1VarSa != null ? w1VarSa.g(j16) : null;
                    rz0.v1 v1Var = v1VarG != null ? v1VarG : null;
                    if (v1Var != null) {
                        contactMoreInfoUI.f144942v = v1Var.c();
                    }
                }
            }
            String str = contactMoreInfoUI.f144942v;
            if (str == null) {
                str = "";
            }
            String str2 = str + ' ' + new rj.v(contactMoreInfoUI.f144941u).longValue();
            item.f15688q = bg3.f.f15697e;
            item.f15681g = str2;
            item.f15691t = t3.f435954d;
        }
        item.f15688q = bg3.f.f15698f;
        return oh5.f0.f319900a;
    }
}
