package yx4;

import android.view.View;
import bv4.n0;
import dz0.ua;
import java.util.ArrayList;
import vj.a8;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f440286d;

    public f(o oVar) {
        this.f440286d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o oVar = this.f440286d;
        if (oVar.f440303d) {
            b bVar = b.f440276a;
            bVar.a(oVar.f440301b);
            b.f440278c = "";
            b.f440279d = oVar.f440307h;
            ((ua) ((a8) n0.c(a8.class))).ya(oVar.f440300a, bVar);
        } else {
            oVar.d();
        }
        ((ua) ((a8) n0.c(a8.class))).fa(2);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
