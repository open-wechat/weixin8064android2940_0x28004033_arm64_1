package yj1;

import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import nt0.g9;
import tw4.t4;

/* loaded from: classes9.dex */
public final class v implements y, View.OnCreateContextMenuListener, t4, PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public xj1.e f437253d;

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo menuInfo) {
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(menuInfo, "menuInfo");
        xj1.e eVar = this.f437253d;
        if (kotlin.jvm.internal.o.b(eVar != null ? eVar.field_sessionId : null, "bizfansnofiticationholder@bizfansmsg")) {
            return;
        }
        menu.add(0, 2, 0, R.string.f46338t0);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f437253d = null;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        xj1.e eVar = this.f437253d;
        if (eVar == null || menuItem.getItemId() != 2) {
            return;
        }
        if (rj1.z0.fa().deleteNotify(eVar.systemRowid, false)) {
            xj1.n nVarGa = rj1.z0.ga();
            String field_sessionId = eVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            nVarGa.getClass();
            xj1.l lVarX0 = nVarGa.x0(field_sessionId);
            nVarGa.f424083f.remove(field_sessionId);
            nVarGa.f424082e.remove(lVarX0.field_talker + '_' + lVarX0.field_senderUserName);
            nVarGa.delete((ht4.f0) lVarX0, false, "sessionId");
            rj1.z0.fa().doNotify(eVar.field_sessionId, 6, eVar);
            xj1.c cVarDa = rj1.z0.da();
            xj1.a aVar = new xj1.a();
            aVar.field_openid = eVar.field_sessionId;
            cVarDa.delete(aVar, new String[0]);
            String field_talker = eVar.field_talker;
            kotlin.jvm.internal.o.f(field_talker, "field_talker");
            String strW = wk5.n0.W(field_talker, "@bizfansmsg");
            com.tencent.wechat.iam.biz.o oVar = com.tencent.wechat.iam.biz.o.f203015b;
            String strC = com.tencent.wechat.iam.biz.u.f203017b.c();
            kotlin.jvm.internal.o.f(strC, "getPersonalCenterBizSync(...)");
            oVar.f(strC, 3, com.tencent.mm.storage.i1.f183472b, strW, zj1.h.f445215a);
        }
        g9.h(eVar.field_sessionId, new u());
    }
}
