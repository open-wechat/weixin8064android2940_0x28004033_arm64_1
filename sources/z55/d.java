package z55;

import f65.h;
import f65.i;
import h65.j;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public abstract class d extends a {
    public final void x(j jVar) {
        Iterator it = new LinkedList(this.f442006d).iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar != null) {
                f65.j jVar2 = f65.d.f226142a;
                f65.d dVarA = i.a();
                h hVar = this.f442007e;
                synchronized (hVar) {
                    hVar.f226149a = dVarA;
                }
                hVar.a(new c(this, bVar, jVar), null, true);
            }
        }
    }

    public abstract void y(Object obj, j jVar);
}
