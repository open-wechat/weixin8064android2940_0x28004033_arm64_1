package yf3;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435503d;

    public e1(ContactInfoUI contactInfoUI) {
        this.f435503d = contactInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/ContactInfoUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onClick: actionBarClick action_bar_root2", null);
        ContactInfoUI contactInfoUI = this.f435503d;
        if (TextUtils.equals(contactInfoUI.getIntent().getStringExtra("Contact_User"), tf1.a.a())) {
            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
            if (contactInfoUI != null) {
                q54.a.f333369a.a(contactInfoUI, -1, true);
            }
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/ContactInfoUI$17", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
