package yx4;

import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.ua;
import java.util.ArrayList;
import vj.a8;

/* loaded from: classes4.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f440298d;

    /* renamed from: e */
    public final /* synthetic */ o3 f440299e;

    public n(o oVar, o3 o3Var) {
        this.f440298d = oVar;
        this.f440299e = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f440298d;
        View viewInflate = ad.b(oVar.f440300a).inflate(R.layout.bmb, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        o3 o3Var = new o3(oVar.f440300a, 0, 0, false, true);
        o3Var.j(viewInflate);
        o3Var.A();
        ((WeImageView) viewInflate.findViewById(R.id.cz7)).setOnClickListener(new i(o3Var, oVar));
        this.f440299e.z();
        ((ua) ((a8) n0.c(a8.class))).fa(105);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
