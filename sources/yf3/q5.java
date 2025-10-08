package yf3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.plugin.profile.ui.NormalUserFooterPreference;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import java.util.ArrayList;
import java.util.Collections;
import vo4.a;

/* loaded from: classes7.dex */
public class q5 implements a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f435843d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f435844e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f435845f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f435846g;

    /* renamed from: h, reason: collision with root package name */
    public int f435847h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f435848i;

    /* renamed from: m, reason: collision with root package name */
    public int f435849m;

    /* renamed from: n, reason: collision with root package name */
    public String f435850n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f435851o;

    /* renamed from: p, reason: collision with root package name */
    public final ContactListExpandPreference f435852p;

    public q5(Context context) {
        this.f435843d = context;
        this.f435852p = new ContactListExpandPreference(context, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x020c  */
    @Override // vo4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean R(com.tencent.mm.ui.base.preference.r r11, com.tencent.mm.storage.d3 r12, boolean r13, int r14) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yf3.q5.R(com.tencent.mm.ui.base.preference.r, com.tencent.mm.storage.d3, boolean, int):boolean");
    }

    @Override // vo4.a
    public boolean b(String str) {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).n(str, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
            Intent intent = new Intent();
            intent.setClass(this.f435843d, ContactInfoUI.class);
            intent.putExtra("Contact_User", d3VarN.h1());
            Context context = this.f435843d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/ContactWidgetGroupCard", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/profile/ui/ContactWidgetGroupCard", "handleEvent", "(Ljava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return true;
    }

    @Override // vo4.a
    public void onActivityResult(int i16, int i17, Intent intent) {
    }

    @Override // vo4.a
    public boolean onDetach() {
        NormalUserFooterPreference normalUserFooterPreference = (NormalUserFooterPreference) ((com.tencent.mm.ui.base.preference.h0) this.f435844e).h("contact_info_footer_normal");
        if (normalUserFooterPreference == null) {
            return true;
        }
        a9 a9Var = normalUserFooterPreference.Z;
        if (a9Var != null) {
            a9Var.i();
        }
        ht4.t0 t0Var = normalUserFooterPreference.E1;
        synchronized (t0Var) {
            t0Var.f264840b.clear();
        }
        return true;
    }
}
