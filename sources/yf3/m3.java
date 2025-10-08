package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import java.util.ArrayList;
import lz2.a;

/* loaded from: classes.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435743d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435743d = contactMoreInfoUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ph5.p0 p0Var;
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f435743d;
        contactMoreInfoUI.getClass();
        item.f15681g = "";
        boolean zU2 = contact.u2();
        ph5.p0 p0Var2 = ph5.p0.f327427d;
        if (zU2) {
            String strK0 = contact.K0();
            ?? I = ((kz2.b) a.a()).i(strK0);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strK0)) {
                if (!(I == 0 || I.isEmpty())) {
                    kotlin.jvm.internal.o.d(I);
                    p0Var = I;
                    p0Var2 = p0Var;
                }
            }
        } else {
            com.tencent.mm.storage.v9 v9VarG0 = contactMoreInfoUI.f144931h;
            if (v9VarG0 == null) {
                v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(contact.h1());
            }
            if (v9VarG0 != null) {
                String str = v9VarG0.field_contactLabels;
                ?? F = ((kz2.b) a.a()).f(str);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    kotlin.jvm.internal.o.d(F);
                    boolean z16 = !((ArrayList) F).isEmpty();
                    p0Var = F;
                    if (z16) {
                        p0Var2 = p0Var;
                    }
                }
            }
        }
        if (!p0Var2.isEmpty()) {
            item.f15681g = com.tencent.mm.sdk.platformtools.x8.c1(p0Var2, contactMoreInfoUI.getResources().getString(R.string.ba0));
        }
        sz2.m mVar = (sz2.m) contactMoreInfoUI.component(sz2.m.class);
        String strH1 = contactMoreInfoUI.f144929f;
        if (strH1 == null) {
            strH1 = contact.h1();
        }
        kotlin.jvm.internal.o.d(strH1);
        boolean zU22 = true ^ contact.u2();
        q3 q3Var = new q3(contactMoreInfoUI, item);
        mVar.getClass();
        mVar.f359907d = strH1;
        mVar.f359911h = zU22;
        mVar.f359910g = q3Var;
        mVar.G3();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelRecommendUIC", "init " + strH1 + ", stranger: " + zU22, null);
        ContactMoreInfoUI.K6(contactMoreInfoUI, item, contact, 39);
        return oh5.f0.f319900a;
    }
}
