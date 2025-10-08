package yf3;

import android.content.Intent;
import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class c9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d9 f435453d;

    public c9(d9 d9Var) {
        this.f435453d = d9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d9 d9Var = this.f435453d;
        if (d9Var.f435488g.Y && oo4.a.c()) {
            Intent intent = new Intent();
            intent.putExtra("Chat_User", d9Var.f435488g.K.Q0());
            intent.putExtra("lbs_mode", true);
            intent.putExtra("lbs_ticket", d9Var.f435488g.D1);
            intent.putExtra("add_scene", d9Var.f435488g.M);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.h(intent, d9Var.f435488g.C1);
        } else {
            Intent intent2 = new Intent();
            intent2.putExtra("Contact_User", d9Var.f435488g.K.h1());
            intent2.putExtra("Contact_Scene", d9Var.f435488g.M);
            intent2.putExtra("AntispamTicket", d9Var.f435488g.K.f248426y1);
            ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.w(intent2, d9Var.f435488g.f186180d);
        }
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$NearByFriendHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
