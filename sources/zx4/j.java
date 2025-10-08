package zx4;

import java.util.Iterator;

/* loaded from: classes3.dex */
public abstract class j implements i {

    /* renamed from: a */
    public final t f448076a;

    /* renamed from: b */
    public boolean f448077b;

    public j(t controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f448076a = controller;
        this.f448077b = true;
    }

    @Override // zx4.i
    public long a() {
        return 1000L;
    }

    public boolean b() {
        int type = getType();
        t tVar = this.f448076a;
        boolean z16 = tVar.e(type) != null;
        Iterator it = tVar.f448125a.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            i iVar = (i) tVar.f448126b.get(Integer.valueOf(iIntValue));
            if (iVar != null && priority() < iVar.priority()) {
                z16 = z16 && tVar.e(iIntValue) != null;
            }
        }
        getType();
        return z16;
    }
}
