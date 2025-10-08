package y92;

import android.view.MenuItem;
import org.json.JSONException;
import tw4.t4;
import yc2.f4;

/* loaded from: classes3.dex */
public final class b2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ f2 f432978d;

    public b2(f2 f2Var) {
        this.f432978d = f2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        String str;
        xd2.p pVar;
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        f2 f2Var = this.f432978d;
        if (itemId != 1) {
            if (itemId != 4) {
                return;
            }
            f2Var.a();
            return;
        }
        qa2.s sVar = qa2.s.f334078a;
        f4 f4Var = f4.f433868i;
        l92.a aVar = f2Var.f433015d;
        if (aVar == null || (pVar = aVar.f296806a) == null || (str = pVar.f422721c) == null) {
            str = "";
        }
        qa2.s.g(sVar, f4Var, str, 0, 0, 12, null);
        ((f1) ((oh5.n) f2Var.f433018g).getValue()).y(f2Var.f433015d, f2Var.f433016e);
    }
}
