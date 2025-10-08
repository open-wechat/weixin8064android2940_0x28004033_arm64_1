package zx4;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f448125a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f448126b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f448127c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f448128d;

    /* renamed from: e, reason: collision with root package name */
    public final int f448129e;

    public t() {
        i iVar;
        HashSet hashSet = new HashSet();
        this.f448125a = hashSet;
        HashMap map = new HashMap();
        this.f448126b = map;
        this.f448127c = new HashMap();
        this.f448128d = new HashMap();
        hashSet.add(1);
        map.put(1, new m(this));
        hashSet.add(5);
        map.put(5, new n(this));
        if (d.f448038a) {
            hashSet.add(2);
            map.put(2, new l(this));
        }
        if (d.f448040c) {
            hashSet.add(4);
            map.put(4, new p(this));
        }
        if (d.f448041d) {
            hashSet.add(3);
            map.put(3, new o(this));
        }
        hashSet.add(6);
        map.put(6, new k(this));
        Integer num = (Integer) ph5.n0.W(hashSet);
        int i16 = 0;
        if (num != null) {
            num.intValue();
            i iVar2 = (i) map.get(num);
            if (iVar2 != null) {
                int iPriority = iVar2.priority();
                int iIntValue = num.intValue();
                i16 = iIntValue;
                int i17 = 0;
                for (Object obj : hashSet) {
                    int i18 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    int iIntValue2 = ((Number) obj).intValue();
                    if (i17 != 0 && (iVar = (i) map.get(Integer.valueOf(iIntValue2))) != null && iVar.priority() < iPriority) {
                        iPriority = iVar.priority();
                        i16 = iIntValue2;
                    }
                    i17 = i18;
                }
            }
        }
        this.f448129e = i16;
        m2.j("MicroMsg.ImageScanButtonStatusManager", "init minPriorityActionType: %d", Integer.valueOf(i16));
    }

    public final boolean a(int i16) {
        boolean z16 = false;
        if (i16 == 5) {
            return d(5, 2) == 1;
        }
        i iVar = (i) this.f448126b.get(Integer.valueOf(i16));
        if (iVar == null) {
            return false;
        }
        j jVar = (j) iVar;
        int type = jVar.getType();
        t tVar = jVar.f448076a;
        boolean z17 = tVar.d(type, 2) == 1;
        tVar.e(jVar.getType());
        jVar.getType();
        if (z17) {
            Iterator it = tVar.f448125a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = z17;
                    break;
                }
                int iIntValue = ((Number) it.next()).intValue();
                i iVar2 = (i) tVar.f448126b.get(Integer.valueOf(iIntValue));
                if (iVar2 != null && jVar.priority() < iVar2.priority()) {
                    z17 = z17 && !(tVar.d(iIntValue, 2) == 1);
                    if (!z17) {
                        break;
                    }
                }
            }
        }
        m2.j("MicroMsg.ImageScanButtonStatusManager", "canShow type: %d, show: %b", Integer.valueOf(i16), Boolean.valueOf(z16));
        return z16;
    }

    public final void b(int i16) {
        de5.c cVar = (de5.c) this.f448128d.get(Integer.valueOf(i16));
        if (cVar != null) {
            cVar.cancel(false);
        }
    }

    public final void c(int i16, di5.p pVar) {
        HashMap map = this.f448126b;
        i iVar = (i) map.get(Integer.valueOf(i16));
        if (iVar == null) {
            return;
        }
        Iterator it = this.f448125a.iterator();
        while (it.hasNext()) {
            i iVar2 = (i) map.get(Integer.valueOf(((Number) it.next()).intValue()));
            if (iVar2 != null) {
                pVar.invoke(iVar, iVar2);
            }
        }
    }

    public final int d(int i16, int i17) {
        Integer num = (Integer) this.f448127c.get(Integer.valueOf(i16));
        if (num == null) {
            return i17;
        }
        num.intValue();
        return num.intValue();
    }

    public final Integer e(int i16) {
        return (Integer) this.f448127c.get(Integer.valueOf(i16));
    }

    public final boolean f(int i16) {
        i iVar = (i) this.f448126b.get(Integer.valueOf(i16));
        if (iVar == null) {
            return false;
        }
        j jVar = (j) iVar;
        return jVar.f448077b && jVar.b();
    }

    public final void g(int i16, Runnable action) {
        Integer numE;
        kotlin.jvm.internal.o.g(action, "action");
        i iVar = (i) this.f448126b.get(Integer.valueOf(i16));
        if (iVar == null) {
            return;
        }
        j jVar = (j) iVar;
        if (!jVar.f448077b || ((numE = e(i16)) != null && numE.intValue() == 4)) {
            m2.s("MicroMsg.ImageScanButtonStatusManager", "postAction action not enable or overTimeLimit: %d", Integer.valueOf(i16));
            return;
        }
        if (jVar.b()) {
            c(i16, new q(this));
            action.run();
            return;
        }
        iVar.a();
        b(i16);
        HashMap map = this.f448128d;
        Integer numValueOf = Integer.valueOf(i16);
        rd5.u0 u0Var = rd5.t0.f344539d;
        r rVar = new r(this, i16, action);
        long jA = iVar.a();
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        de5.c cVarZ = t0Var.z(rVar, jA, false);
        kotlin.jvm.internal.o.f(cVarZ, "uiDelay(...)");
        map.put(numValueOf, cVarZ);
    }

    public final void h(int i16) {
        this.f448127c.remove(Integer.valueOf(i16));
    }

    public final void i(int i16, int i17) {
        if (((i) this.f448126b.get(Integer.valueOf(i16))) == null) {
            return;
        }
        Integer numE = e(i16);
        HashMap map = this.f448127c;
        if (numE == null || numE.intValue() != 4) {
            map.put(Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        m2.s("MicroMsg.ImageScanButtonStatusManager", "updateStatus type: %d over time limit, status: %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 == 1 || i17 == 3) {
            map.put(Integer.valueOf(i16), 7);
        }
    }
}
