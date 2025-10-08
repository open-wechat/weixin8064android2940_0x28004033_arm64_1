package yf3;

import android.content.res.Resources;
import android.text.SpannableString;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435839d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        CharSequence charSequence;
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        ContactMoreInfoUI contactMoreInfoUI = this.f435839d;
        String stringExtra = contactMoreInfoUI.getIntent().getStringExtra("inviteer");
        if (stringExtra == null || wk5.n0.K(stringExtra)) {
            item.f15681g = null;
        } else {
            String strE = com.tencent.mm.plugin.profile.j1.e(contactMoreInfoUI.f144934n, stringExtra);
            AppCompatActivity context = contactMoreInfoUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (strE == null) {
                charSequence = "";
            } else {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                String string = context.getResources().getString(R.string.be4, strE);
                ((w90.e) xVar).getClass();
                SpannableString spannableString = new SpannableString(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
                spannableString.setSpan(new com.tencent.mm.plugin.profile.y0(null), 0, strE.length(), 33);
                charSequence = spannableString;
            }
            item.f15681g = charSequence;
            item.f15691t = new p2(contactMoreInfoUI);
        }
        return oh5.f0.f319900a;
    }
}
