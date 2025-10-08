package yf3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import java.util.ArrayList;
import java.util.Collections;
import zw.a;

/* loaded from: classes7.dex */
public class p5 implements xp4.c2 {

    /* renamed from: a */
    public final /* synthetic */ q5 f435823a;

    public p5(q5 q5Var) {
        this.f435823a = q5Var;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) {
        q5 q5Var = this.f435823a;
        zw.f fVar = q5Var.f435852p.L;
        if (fVar != null ? ((xp4.t1) fVar).f426119f.g(i16) : false) {
            String strC = a.c(q5Var.f435852p, i16);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                return;
            }
            Intent intent = new Intent();
            intent.setClass(q5Var.f435843d, ContactInfoUI.class);
            intent.putExtra("Contact_User", strC);
            intent.putExtra("Contact_RoomNickname", q5Var.f435851o.I0(strC));
            Context context = q5Var.f435843d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetGroupCard$1", "onItemNormalClick", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/profile/ui/ContactWidgetGroupCard$1", "onItemNormalClick", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
