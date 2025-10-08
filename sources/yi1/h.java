package yi1;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.y9;

/* loaded from: classes7.dex */
public abstract class h {
    public static g0 a(y9 y9Var, String str, String str2, String str3, com.tencent.mm.ui.widget.dialog.g gVar, com.tencent.mm.ui.widget.dialog.g gVar2) {
        AppCompatActivity appCompatActivityX = y9Var.x();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198333q = ao.b.decodeResource(y9Var.x().getResources(), R.raw.dialog_successful_icon, null);
        aVar.D = false;
        aVar.T = 3;
        aVar.A = false;
        aVar.B = false;
        aVar.f198319c = str;
        aVar.R = 17;
        g0 g0Var = new g0(appCompatActivityX, R.style.f50314wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        AppCompatActivity appCompatActivityX2 = y9Var.x();
        if (x8.K0(str3) || str3.length() == 0) {
            str3 = appCompatActivityX2.getResources().getString(R.string.f46914bb3);
        }
        if (x8.K0(str2) || str2.length() == 0) {
            str2 = appCompatActivityX2.getResources().getString(R.string.f46319sg);
        }
        g0Var.x(str3, true, new f(g0Var, gVar2));
        g0Var.u(str2, true, new g(g0Var, gVar));
        g0Var.v(y9Var.x().getResources().getColor(R.color.f35572fp));
        g0Var.show();
        return g0Var;
    }
}
