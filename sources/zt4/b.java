package zt4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sensitive.business.BusinessStackRecorder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.d0;
import ph5.n0;
import yt4.g0;

/* loaded from: classes8.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(b bVar) {
        bVar.getClass();
        LinkedList linkedList = BusinessStackRecorder.f182703m;
        ArrayList arrayList = new ArrayList(d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            g0 g0Var = ((c) it.next()).f447413g;
            arrayList.add(g0Var != null ? g0Var.f439616d : null);
        }
        BusinessStackRecorder.f182704n.putString("SENSITIVE_BUSINESS_STR", x8.c1(n0.T0(arrayList), ","));
    }

    public final BusinessStackRecorder b() {
        return (BusinessStackRecorder) ((n) BusinessStackRecorder.f182705o).getValue();
    }

    public final String c() {
        g0 g0Var;
        if (a3.q()) {
            c cVar = (c) n0.i0(BusinessStackRecorder.f182703m);
            if (cVar == null || (g0Var = cVar.f447413g) == null) {
                return null;
            }
            return g0Var.f439616d;
        }
        String string = BusinessStackRecorder.f182704n.getString("SENSITIVE_BUSINESS_STR", null);
        if (string == null) {
            return null;
        }
        List listO1 = x8.O1(string, ",");
        o.f(listO1, "stringToList(...)");
        return (String) n0.i0(listO1);
    }
}
