package yx4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import dz0.ua;
import java.util.ArrayList;
import rg0.j1;
import vj.a8;

/* loaded from: classes4.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o f440297d;

    public m(o oVar) {
        this.f440297d = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = j1.u().d().l(274436, "").toString();
        o oVar = this.f440297d;
        String string2 = oVar.f440300a.getString(R.string.gbc, k2.d(), string, "setting", 0, 0);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        c01.b.c(oVar.f440300a, string2, 0, true);
        ((ua) ((a8) n0.c(a8.class))).fa(104);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/query/MediaHistoryQueryHeaderUI$showSettingPermissionDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
