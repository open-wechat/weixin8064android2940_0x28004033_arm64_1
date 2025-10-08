package zk2;

import android.widget.TextView;
import com.tencent.mm.R;
import dz0.p7;
import wq4.vm3;

/* loaded from: classes3.dex */
public final class i5 {
    public i5(kotlin.jvm.internal.i iVar) {
    }

    public final void a(TextView priceTv, int i16, int i17, qd2.m0 item, boolean z16) {
        String strSa;
        kotlin.jvm.internal.o.g(priceTv, "priceTv");
        kotlin.jvm.internal.o.g(item, "item");
        vm3 vm3Var = (vm3) item.f335606v.getCustom(45);
        if (!(vm3Var != null && vm3Var.getInteger(0) == 1) || z16) {
            strSa = ((p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa(i17);
        } else {
            String strSa2 = ((p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa((i17 / 100) * 100);
            strSa = "?";
            if (strSa2.length() > 1) {
                strSa = wk5.n0.X(strSa2, 0, strSa2.length() - 1, wk5.i0.q("?", strSa2.length() - 1)).toString();
            }
        }
        priceTv.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eef, strSa));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveShoppingPriceView", "set product price for " + item.f335606v.getString(1) + ", price = " + ((Object) priceTv.getText()), null);
        if (i17 > i16 || i17 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListAdapter", "invalid price,min:" + i17 + ",max:" + i16, null);
        }
    }
}
