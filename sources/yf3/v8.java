package yf3;

import android.content.Intent;
import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f436022d;

    public v8(a9 a9Var) {
        this.f436022d = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$BaseHandler$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        a9 a9Var = this.f436022d;
        intent.putExtra("sns_permission_userName", a9Var.f435374e.K.h1());
        intent.putExtra("sns_permission_anim", true);
        intent.putExtra("sns_permission_block_scene", 4);
        oq4.l.j(a9Var.f435374e.C1, "sns", ".ui.SnsPermissionUI", intent, null);
        a.h(this, "com/tencent/mm/plugin/profile/ui/NormalUserFooterPreference$BaseHandler$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
