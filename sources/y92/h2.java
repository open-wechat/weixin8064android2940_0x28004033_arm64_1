package y92;

import android.content.res.Resources;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import tw4.t4;
import yc2.f4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class h2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ k2 f433052d;

    public h2(k2 k2Var) {
        this.f433052d = k2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException, Resources.NotFoundException {
        xd2.p pVar;
        String str;
        LinkedList<l92.a> linkedList;
        l92.a aVar;
        HashMap map;
        xd2.p pVar2;
        String str2;
        int itemId = menuItem.getItemId();
        qa2.s sVar = qa2.s.f334078a;
        k2 k2Var = this.f433052d;
        if (itemId == 1) {
            f4 f4Var = f4.f433868i;
            l92.a aVar2 = k2Var.f433088d;
            qa2.s.g(sVar, f4Var, (aVar2 == null || (pVar = aVar2.f296806a) == null || (str = pVar.f422721c) == null) ? "" : str, 0, 0, 12, null);
            ((f1) ((oh5.n) k2Var.f433091g).getValue()).y(k2Var.f433088d, k2Var.f433089e);
            return;
        }
        if (itemId != 2) {
            return;
        }
        f4 f4Var2 = f4.f433872p;
        l92.a aVar3 = k2Var.f433088d;
        qa2.s.g(sVar, f4Var2, (aVar3 == null || (pVar2 = aVar3.f296806a) == null || (str2 = pVar2.f422721c) == null) ? "" : str2, 0, 0, 12, null);
        l92.c cVar = (l92.c) ((d4) k2Var.f433086b.a(d4.class)).B.getValue();
        if (cVar == null || (linkedList = cVar.f296817a) == null || (aVar = k2Var.f433088d) == null) {
            return;
        }
        k0 k0Var = (k0) ((oh5.n) k2Var.f433092h).getValue();
        k0Var.getClass();
        k0Var.u();
        HashMap map2 = k0Var.f433079n;
        map2.clear();
        k0Var.f433081p = aVar.a();
        for (l92.a aVar4 : linkedList) {
            map2.put(Integer.valueOf(aVar4.f296807b.f296835e), aVar4);
        }
        HashMap map3 = k0Var.f433080o;
        map3.clear();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(((l92.a) it.next()).a());
        }
        Iterator it5 = linkedList2.iterator();
        while (true) {
            boolean zHasNext = it5.hasNext();
            map = k0Var.f433078m;
            if (!zHasNext) {
                break;
            }
            l92.a aVar5 = (l92.a) it5.next();
            map3.put(Integer.valueOf(aVar5.f296807b.f296835e), aVar5);
            ta2.c cVar2 = (ta2.c) map.get(Integer.valueOf(aVar5.f296807b.f296835e));
            if (cVar2 != null) {
                cVar2.a(aVar5);
            }
        }
        ta2.c cVar3 = (ta2.c) map.get(Integer.valueOf(aVar.f296807b.f296835e));
        if (cVar3 != null) {
            cVar3.b(true);
            ((i0) k0Var.f433083r).invoke(Integer.valueOf(aVar.f296807b.f296835e), cVar3);
        }
    }
}
