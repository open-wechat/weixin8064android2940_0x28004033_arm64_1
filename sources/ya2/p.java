package ya2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.mic.pk.factory.FinderLiveVisitorLinkConvertFactory;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import ph5.d0;
import zd2.d4;

/* loaded from: classes3.dex */
public final class p extends n {

    /* renamed from: u */
    public final View f433424u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View parentRoot, View root, tb2.e liveData, n92.e userInterface) {
        super(root, liveData, userInterface);
        kotlin.jvm.internal.o.g(parentRoot, "parentRoot");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(userInterface, "userInterface");
        this.f433424u = parentRoot;
        this.f433422t = new m92.j(new FinderLiveVisitorLinkConvertFactory(liveData, new o(this)), this.f433420r);
        this.f433414i.setAdapter(h().f());
    }

    @Override // ya2.n
    public pa2.j c() {
        return new pa2.n(this.f433424u, this.f433410e, this.f433411f);
    }

    @Override // ya2.n
    public void f() {
        ArrayList arrayList;
        int i16;
        this.f433420r.clear();
        ArrayList arrayList2 = this.f433420r;
        List list = ((d4) this.f433410e.a(d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
        synchronized (list) {
            arrayList = new ArrayList();
            i16 = 0;
            for (Object obj : list) {
                xd2.p pVar = (xd2.p) obj;
                String str = pVar.f422719a;
                if (str == null) {
                    str = "";
                }
                boolean zL = l(str);
                boolean z16 = true;
                boolean z17 = pVar.f422744z > 0 && kc.c() > pVar.f422744z && !zL;
                if (z17) {
                    i16++;
                }
                if (pVar.f422726h || z17 || zL) {
                    z16 = false;
                }
                if (z16) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(new ga2.k((xd2.p) it.next()));
        }
        arrayList2.addAll(arrayList3);
        m2.j(this.f433412g, "fillApplyLinkUserList timeOutSize: " + i16 + " applyRealSize: " + this.f433420r.size(), null);
    }

    @Override // ya2.n
    public String j() {
        return "FinderLiveVisitorApplyPanelWidget";
    }
}
