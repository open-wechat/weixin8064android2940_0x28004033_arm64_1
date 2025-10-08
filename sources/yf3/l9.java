package yf3;

import android.content.Intent;
import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m9 f435723d;

    public l9(m9 m9Var) {
        this.f435723d = m9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$QrcodeHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xc3.r.INSTANCE.j6(1, 1, 5);
        Intent intent = new Intent();
        m9 m9Var = this.f435723d;
        intent.putExtra("Contact_User", m9Var.f435751f.K.h1());
        intent.putExtra("Contact_Scene", m9Var.f435751f.M);
        intent.putExtra("AntispamTicket", m9Var.f435751f.K.f248426y1);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.w(intent, m9Var.f435751f.f186180d);
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$QrcodeHandler$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
