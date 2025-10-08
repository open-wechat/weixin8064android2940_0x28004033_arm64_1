package zj4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.webview.ui.tools.browser.BrowserChooseUI;
import com.tencent.mm.plugin.webview.ui.tools.browser.view.BrowserSettingDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import ph5.n0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes6.dex */
public final class c implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f445319d;

    public c(p pVar) {
        this.f445319d = pVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        p pVar = this.f445319d;
        pVar.getClass();
        m2.j("MicroMsg.BrowserChooseController", "showSettingDialog", null);
        dk4.j jVar = new dk4.j(((BrowserChooseUI) pVar.f445337a).getContext());
        jVar.setOnKeyListener(new l(jVar, pVar));
        jVar.setOnCancelListener(new m(pVar));
        g gVar = pVar.f445344h;
        x xVar = (x) n0.Y(pVar.f445339c, pVar.f445341e);
        if (xVar == null) {
            xVar = new x(2);
        }
        gVar.f445324a = xVar;
        g gVar2 = pVar.f445344h;
        jVar.f212188g = gVar2;
        BrowserSettingDialogView browserSettingDialogView = jVar.f212187f;
        if (browserSettingDialogView != null) {
            browserSettingDialogView.setBrowserSettingDialogClickListener(gVar2);
        }
        jVar.f212190i = pVar.f445341e;
        List list = pVar.f445339c;
        kotlin.jvm.internal.o.g(list, "list");
        jVar.f212189h = list;
        pVar.f445342f = jVar;
        u0 u0Var = t0.f344539d;
        n nVar = new n(pVar);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(nVar, 100L, false);
    }
}
