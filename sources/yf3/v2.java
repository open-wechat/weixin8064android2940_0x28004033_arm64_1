package yf3;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f436014d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f436014d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        int i16 = ContactMoreInfoUI.A;
        ContactMoreInfoUI contactMoreInfoUI = this.f436014d;
        contactMoreInfoUI.getClass();
        if (!com.tencent.mm.storage.d3.d4(contact.h1()) || contact.B1 == 0) {
            item.f15688q = bg3.f.f15698f;
        } else {
            String strBa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ba(contact.V0(), "openim_intro_desc", mx0.a0.TYPE_WORDING, 0);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = contactMoreInfoUI.getContext();
            ((w90.e) xVar).getClass();
            item.f15681g = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strBa);
            String strBa2 = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Ba(contact.V0(), "openim_intro_url", mx0.a0.TYPE_URL, 0);
            if (!TextUtils.isEmpty(strBa2)) {
                item.f15691t = new c2(contactMoreInfoUI, strBa2, contact, strBa);
            }
        }
        return oh5.f0.f319900a;
    }
}
