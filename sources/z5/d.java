package z5;

import c6.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t5.a0;

/* loaded from: classes11.dex */
public abstract class d implements y5.a {

    /* renamed from: a, reason: collision with root package name */
    public final List f441930a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public Object f441931b;

    /* renamed from: c, reason: collision with root package name */
    public final a6.f f441932c;

    /* renamed from: d, reason: collision with root package name */
    public c f441933d;

    public d(a6.f fVar) {
        this.f441932c = fVar;
    }

    public abstract boolean a(w wVar);

    public abstract boolean b(Object obj);

    public void c(Iterable iterable) {
        ((ArrayList) this.f441930a).clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (a(wVar)) {
                ((ArrayList) this.f441930a).add(wVar.f19742a);
            }
        }
        if (((ArrayList) this.f441930a).isEmpty()) {
            a6.f fVar = this.f441932c;
            synchronized (fVar.f1343c) {
                if (fVar.f1344d.remove(this) && fVar.f1344d.isEmpty()) {
                    fVar.d();
                }
            }
        } else {
            a6.f fVar2 = this.f441932c;
            synchronized (fVar2.f1343c) {
                try {
                    if (fVar2.f1344d.add(this)) {
                        if (fVar2.f1344d.size() == 1) {
                            fVar2.f1345e = fVar2.a();
                            a0.c().a(a6.f.f1340f, String.format("%s: initial state = %s", fVar2.getClass().getSimpleName(), fVar2.f1345e), new Throwable[0]);
                            fVar2.c();
                        }
                        Object obj = fVar2.f1345e;
                        this.f441931b = obj;
                        d(this.f441933d, obj);
                    }
                } finally {
                }
            }
        }
        d(this.f441933d, this.f441931b);
    }

    public final void d(c cVar, Object obj) {
        if (((ArrayList) this.f441930a).isEmpty() || cVar == null) {
            return;
        }
        if (obj == null || b(obj)) {
            List list = this.f441930a;
            y5.d dVar = (y5.d) cVar;
            synchronized (dVar.f429984c) {
                y5.c cVar2 = dVar.f429982a;
                if (cVar2 != null) {
                    cVar2.a(list);
                }
            }
            return;
        }
        List list2 = this.f441930a;
        y5.d dVar2 = (y5.d) cVar;
        synchronized (dVar2.f429984c) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (dVar2.a(str)) {
                    a0.c().a(y5.d.f429981d, String.format("Constraints met for %s", str), new Throwable[0]);
                    arrayList.add(str);
                }
            }
            y5.c cVar3 = dVar2.f429982a;
            if (cVar3 != null) {
                cVar3.f(arrayList);
            }
        }
    }
}
