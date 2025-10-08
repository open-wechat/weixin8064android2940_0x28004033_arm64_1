package zk2;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.gu2;
import wq4.wx0;

/* loaded from: classes.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f445508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wx0 f445509e;

    public f4(b5 b5Var, wx0 wx0Var) {
        this.f445508d = b5Var;
        this.f445509e = wx0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        gu2 gu2Var;
        String string2;
        gu2 gu2Var2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initFlashSaleSettings$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b5 b5Var = this.f445508d;
        tb2.e eVar = b5Var.f445417i;
        MMActivity context = b5Var.f445416h;
        kotlin.jvm.internal.o.g(eVar, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        wx0 wx0Var = this.f445509e;
        String str = "";
        if (wx0Var == null || (gu2Var2 = (gu2) wx0Var.getCustom(1)) == null || (string = gu2Var2.getString(0)) == null) {
            string = "";
        }
        if (wx0Var != null && (gu2Var = (gu2) wx0Var.getCustom(1)) != null && (string2 = gu2Var.getString(1)) != null) {
            str = string2;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = string;
        w0Var.f275960f = str;
        w0Var.f275967k = 1205;
        w0Var.f275965i = new x72.p(eVar);
        com.tencent.mm.sdk.platformtools.m2.j("FlashSaleUtil", "open flash sale record with appId = " + string + ", path = " + str, null);
        qb2.d4.n(qb2.d4.f334257a, context, eVar, w0Var, false, null, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/view/FinderLiveShoppingListMoreSettingPanel$initFlashSaleSettings$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
