package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactInfoUI f435475d;

    public d1(ContactInfoUI contactInfoUI) {
        this.f435475d = contactInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/ContactInfoUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactInfoUI", "onClick: actionBarClick action_bar_root", null);
        int i16 = ContactInfoUI.U;
        this.f435475d.S6();
        a.h(this, "com/tencent/mm/plugin/profile/ui/ContactInfoUI$16", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
