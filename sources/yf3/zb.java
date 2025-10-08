package yf3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.SayHiPictureUI;
import ie0.a;
import java.util.ArrayList;
import qr.x0;

/* loaded from: classes7.dex */
public final class zb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SayHiPictureUI f436151d;

    public zb(SayHiPictureUI sayHiPictureUI) {
        this.f436151d = sayHiPictureUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/SayHiPictureUI$initViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SayHiPictureUI.f145043i;
        SayHiPictureUI sayHiPictureUI = this.f436151d;
        String strO6 = sayHiPictureUI.O6();
        kotlin.jvm.internal.o.f(strO6, "access$getTalkerUserName(...)");
        if (wk5.n0.K(strO6)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SayHiPictureUI", "talkerUserName isBlank", null);
            sayHiPictureUI.finish();
            a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUI$initViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        String string = sayHiPictureUI.L6().getText().toString();
        if (!wk5.n0.K(string)) {
            dv0.t1 t1VarB = dv0.u1.b(sayHiPictureUI.O6(), null, 2, null);
            t1VarB.e(string);
            t1VarB.h(sayHiPictureUI.O6());
            dv0.t1.d(t1VarB, null, 1, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUI", "send text", null);
        }
        String str = ((ud) sayHiPictureUI.component(ud.class)).f436004q;
        if (str != null) {
            if (wk5.n0.K(str) || !com.tencent.mm.vfs.w6.k(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SayHiPictureUI", "localPath isBlank or not exists", null);
            } else {
                d30.o0 o0Var = new d30.o0();
                o0Var.f207679a = 6;
                String strS = nt0.w1.s();
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (strS == null) {
                    strS = "";
                }
                String strO62 = sayHiPictureUI.O6();
                kotlin.jvm.internal.o.f(strO62, "access$getTalkerUserName(...)");
                ((o30.r) ((x0) bv4.n0.c(x0.class))).Ta(new k30.g(str, 0, strS, strO62, o0Var));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUI", "send image", null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SayHiPictureUI", "send say hi finish", null);
        sayHiPictureUI.finish();
        a.h(this, "com/tencent/mm/plugin/profile/ui/SayHiPictureUI$initViews$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
