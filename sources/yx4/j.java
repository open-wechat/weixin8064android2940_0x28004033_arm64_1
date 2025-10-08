package yx4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.o3;
import dz0.ua;
import java.util.ArrayList;
import vj.a8;

/* loaded from: classes4.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o3 f440292d;

    public j(o3 o3Var) {
        this.f440292d = o3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f440292d.z();
        ((ua) ((a8) n0.c(a8.class))).ga(2);
        ((ua) ((a8) n0.c(a8.class))).fa(103);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
