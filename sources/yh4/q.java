package yh4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import fs2.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public class q extends a {

    /* renamed from: c */
    public List f436994c;

    public q(String str, int i16) {
        super(str, i16);
        this.f436994c = Collections.emptyList();
    }

    @Override // yh4.a
    public void a(List list) {
        this.f436994c = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(wVar.f233145e, true);
            p pVar = new p();
            pVar.f436988a = d3VarN.h1();
            pVar.f436989b = wVar.f233148h;
            pVar.f436990c = d3VarN.S0();
            pVar.f436991d = d3VarN.F0();
            pVar.f436992e = d3VarN.y0();
            pVar.f436993f = d3VarN.f248410r1;
            this.f436994c.add(pVar);
        }
    }
}
