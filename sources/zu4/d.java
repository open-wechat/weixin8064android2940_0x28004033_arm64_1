package zu4;

import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.storage.d3;
import gl.b2;
import ht4.e0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import lt4.d0;
import lt4.g0;
import lt4.i0;
import lt4.j0;
import ph5.b0;
import ph5.c0;
import ph5.n0;
import rg0.j1;

/* loaded from: classes.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a() {
        boolean zA = com.tencent.mm.contact.d.f61766g.a();
        lt4.a aVar = b2.M1;
        e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        lt4.i iVarG = aVar.g(8, 0);
        iVarG.d(zA ? b2.R1.i(2L) : b2.I1.p("'@chatroom'"));
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(b2.I1);
        d0 d0VarG = b2.G1.g(linkedList);
        d0VarG.f300465d = iVarG;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        return d0VarG.a().h(j1.u().f345459f);
    }

    public final List b(List usernameList) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        HashSet hashSet = new HashSet();
        for (List list : zs4.b.c(usernameList, 100)) {
            i0 i0Var = b2.G1;
            lt4.a aVar = b2.I1;
            d0 d0VarG = i0Var.g(b0.c(aVar));
            d0VarG.f300465d = aVar.l(list).d(b2.N1.g(8, 0));
            hashSet.addAll(n0.V0(d0VarG.a().l(j1.u().f345459f)));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = usernameList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashSet.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final long c(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        i0 i0Var = b2.G1;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        linkedList.add(b2.S1);
        lt4.i iVarB = b2.I1.j(username).b(b2.O1.j(username));
        d0 d0VarG = b2.G1.g(linkedList);
        d0VarG.f300465d = iVarB;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        return d0VarG.a().n(j1.u().f345459f);
    }

    public final List d(List usernameList) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (List list : zs4.b.c(usernameList, 100)) {
            i0 i0Var = b2.G1;
            lt4.a aVar = b2.I1;
            d0 d0VarG = i0Var.g(c0.i(aVar, b2.L1, b2.K1, b2.J1));
            d0VarG.f300465d = aVar.l(list);
            for (d3 d3Var : d0VarG.a().k(j1.u().f345459f, d3.class)) {
                String strH1 = d3Var.h1();
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                map.put(strH1, d3Var);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d3 d3Var2 = (d3) map.get((String) it.next());
                if (d3Var2 != null) {
                    arrayList.add(d3Var2);
                }
            }
        }
        return arrayList;
    }

    public final List e(List usernameList) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (List list : zs4.b.c(usernameList, 100)) {
            d0 d0VarI = b2.G1.i();
            d0VarI.f300465d = b2.I1.l(list);
            for (d3 d3Var : d0VarI.a().k(j1.u().f345459f, d3.class)) {
                String strH1 = d3Var.h1();
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                map.put(strH1, d3Var);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d3 d3Var2 = (d3) map.get((String) it.next());
                if (d3Var2 != null) {
                    arrayList.add(d3Var2);
                }
            }
        }
        return arrayList;
    }

    public final List f(List usernameList) {
        kotlin.jvm.internal.o.g(usernameList, "usernameList");
        d0 d0VarI = b2.G1.i();
        d0VarI.f300465d = b2.I1.l(usernameList);
        g0 g0VarA = d0VarI.a();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (d3 d3Var : g0VarA.k(j1.u().f345459f, d3.class)) {
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            map.put(strH1, d3Var);
        }
        Iterator it = usernameList.iterator();
        while (it.hasNext()) {
            d3 d3Var2 = (d3) map.get((String) it.next());
            if (d3Var2 != null) {
                arrayList.add(d3Var2);
            }
        }
        return arrayList;
    }

    public final lt4.i g() {
        lt4.a aVar = b2.M1;
        e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        lt4.i iVarD = aVar.g(1, 1).d(new j0("type", 32, 0)).d(new j0("type", 8, 0));
        u2 u2Var = d3.F2;
        return iVarD.d(new j0("verifyFlag", 8, 0));
    }

    public final List h() {
        return c0.i(new lt4.d("showHead", true), new c());
    }
}
