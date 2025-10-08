package yx4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.o3;
import dz0.ua;
import java.util.ArrayList;
import kotlinx.coroutines.y0;
import vj.a8;

/* loaded from: classes4.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f440295d;

    /* renamed from: e */
    public final /* synthetic */ o3 f440296e;

    public l(o oVar, o3 o3Var) {
        this.f440295d = oVar;
        this.f440296e = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((ua) ((a8) n0.c(a8.class))).Ca(true);
        o oVar = this.f440295d;
        oVar.f440303d = true;
        oVar.f440308i = true;
        this.f440296e.z();
        ((ua) ((a8) n0.c(a8.class))).ga(1);
        ((ua) ((a8) n0.c(a8.class))).fa(102);
        oVar.f440310k = kotlinx.coroutines.l.d(y0.b(), null, null, new k(oVar, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
