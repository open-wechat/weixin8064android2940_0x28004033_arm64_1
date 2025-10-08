package zb0;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.webview.ui.tools.fts.FTSSOSHomeWebViewUI;
import com.tencent.mm.plugin.webview.ui.tools.fts.l5;
import com.tencent.mm.ui.o7;

/* loaded from: classes.dex */
public class d2 implements oq4.k {
    @Override // oq4.i
    public boolean b(Context context, String str, Intent intent, int i16, o7 o7Var) {
        if (!nt0.b2.X()) {
            return false;
        }
        if ((!str.equals("com.tencent.mm.plugin.websearch.ui.WebSearchImageLoadingUI") && !str.equals("com.tencent.mm.plugin.websearch.ui.WebSearchSnsImageLoadingUI") && !str.equals(FTSSOSHomeWebViewUI.class.getName()) && !str.equals("com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSOSHomeWebViewUI") && !str.equals("com.tencent.mm.plugin.webview.ui.tools.fts.FTSSearchTabWebViewUI") && !str.equals("com.tencent.mm.plugin.webview.ui.tools.fts.MMFTSSearchTabWebViewUI")) || !l5.a()) {
            return false;
        }
        i90.u0 u0Var = (i90.u0) bv4.n0.c(i90.u0.class);
        c2 c2Var = new c2(this, context, intent);
        ((h90.z0) u0Var).getClass();
        yp3.k0.h(context, 2097152L, null, c2Var, 3);
        return true;
    }
}
