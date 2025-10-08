package yg;

import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class g extends a {

    /* renamed from: f */
    public dh.f2 f436384f;

    /* renamed from: g */
    public w f436385g;

    /* renamed from: h */
    public d2 f436386h;

    /* renamed from: b */
    public final List f436380b = new ArrayList();

    /* renamed from: c */
    public final Map f436381c = new ConcurrentHashMap();

    /* renamed from: d */
    public final Map f436382d = new ConcurrentHashMap();

    /* renamed from: e */
    public final SparseArray f436383e = new SparseArray();

    /* renamed from: i */
    public int f436387i = 200;

    /* renamed from: j */
    public final Runnable f436388j = new b(this);

    @Override // yg.a, yg.e3
    public void c() {
        super.c();
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        ((ConcurrentHashMap) this.f436381c).clear();
        synchronized (this.f436382d) {
            ((ConcurrentHashMap) this.f436382d).clear();
        }
        synchronized (this.f436380b) {
            ((ArrayList) this.f436380b).clear();
        }
        synchronized (this.f436383e) {
            this.f436383e.clear();
        }
    }

    @Override // yg.a, yg.e3
    public void h(xg.f0 f0Var) {
        super.h(f0Var);
        this.f436385g = (w) f0Var.i(w.class);
        this.f436386h = (d2) f0Var.i(d2.class);
        this.f436384f = new dh.f2("thread_pool@idle", 0L);
        this.f436387i = Math.max(f0Var.f423264d.f423218h, this.f436387i);
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.AbsTaskMonitorFeature";
    }

    public void k() {
        Handler handler = this.f436284a.f423266f;
        Runnable runnable = this.f436388j;
        handler.removeCallbacks(runnable);
        this.f436284a.f423266f.postDelayed(runnable, 1000L);
    }

    public void l() {
        synchronized (this.f436380b) {
            ((ArrayList) this.f436380b).clear();
        }
    }

    public f m(String str, int i16) {
        f fVar = new f();
        fVar.f436364d = i16;
        fVar.f436365e = str;
        fVar.f436368h = dh.m.d(this.f436284a.d(), this.f436284a.f423272o);
        fVar.f436369i = dh.m.r(this.f436284a.d());
        try {
            Callable callable = this.f436284a.f423264d.f423213c;
            fVar.f436370j = callable == null ? "" : (String) callable.call();
        } catch (Exception unused) {
            fVar.f436370j = "";
        }
        if (this.f436284a.f423264d.f423230t && i16 == Process.myTid()) {
            fVar.f436367g = x2.b(Long.valueOf(SystemClock.currentThreadTimeMillis() / 10));
            return fVar;
        }
        int iMyPid = Process.myPid();
        dh.t1 t1VarE = dh.u1.e(iMyPid, i16);
        if (t1VarE != null) {
            fVar.f436367g = x2.b(Long.valueOf(t1VarE.a()));
            return fVar;
        }
        vi.j.f("Matrix.battery.AbsTaskMonitorFeature", "parse task procStat fail, name = " + str + ", tid = " + i16, new Object[0]);
        q(str, iMyPid, i16);
        return null;
    }

    public List n(long j16) {
        ArrayList arrayList;
        synchronized (this.f436380b) {
            if (j16 <= 0) {
                arrayList = new ArrayList(this.f436380b);
            } else {
                ArrayList arrayList2 = new ArrayList();
                long jUptimeMillis = SystemClock.uptimeMillis() - j16;
                Iterator it = ((ArrayList) this.f436380b).iterator();
                while (it.hasNext()) {
                    o2 o2Var = (o2) it.next();
                    if (((f) o2Var.f436474a).f436353a >= jUptimeMillis) {
                        arrayList2.add(o2Var);
                    }
                }
                arrayList = arrayList2;
            }
        }
        Collections.sort(arrayList, new c(this));
        return arrayList;
    }

    public dh.i2 o(int i16, long j16, long j17) {
        synchronized (this.f436383e) {
            if (j16 >= 0) {
                try {
                    if (this.f436383e.get(i16) != null) {
                        return dh.j2.a((List) this.f436383e.get(i16), j16, 10L, new d(this, j17));
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            dh.i2 i2Var = new dh.i2();
            i2Var.f211377c = false;
            return i2Var;
        }
    }

    public ArrayList p(int i16) {
        synchronized (this.f436383e) {
            List list = (List) this.f436383e.get(i16);
            if (list == null) {
                return null;
            }
            return new ArrayList(list);
        }
    }

    public void q(String str, int i16, int i17) {
    }

    public void r(int i16, String str, long j16) {
        synchronized (this.f436383e) {
            List list = (List) this.f436383e.get(i16);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(0, this.f436384f);
                this.f436383e.put(i16, arrayList);
                list2 = arrayList;
            }
            list2.add(0, new dh.f2(str, j16));
        }
        k();
    }

    public void s(List list) {
    }

    public boolean t(o2 o2Var) {
        return o2Var.f436477d > 1000 && ((Long) ((f) o2Var.f436476c).f436367g.f436542a).longValue() / Math.max(1L, o2Var.f436477d / 60000) > 100;
    }

    public void u(f fVar, f fVar2) {
        long j16;
        if (fVar2.f436364d != fVar.f436364d) {
            vi.j.f("Matrix.battery.AbsTaskMonitorFeature", "task tid mismatch: " + fVar + " vs " + fVar2, new Object[0]);
            return;
        }
        if (!fVar2.f436365e.equals(fVar.f436365e)) {
            vi.j.f("Matrix.battery.AbsTaskMonitorFeature", "task name mismatch: " + fVar + " vs " + fVar2, new Object[0]);
            return;
        }
        e eVar = new e(fVar2, fVar, fVar2);
        if (t(eVar)) {
            d3 d3Var = eVar.f436476c;
            String str = ((f) d3Var).f436365e;
            Number number = ((f) d3Var).f436367g.f436542a;
            long j17 = eVar.f436477d;
            vi.j.c("Matrix.battery.AbsTaskMonitorFeature", "onTaskReport: %s, jiffies = %s, millis = %s", str, number, Long.valueOf(j17));
            w wVar = this.f436385g;
            if (wVar != null) {
                v vVarK = wVar.k(j17);
                if (!vVarK.f436355c) {
                    fVar2.f436355c = false;
                    ((f) d3Var).f436355c = false;
                }
                String str2 = ((f) d3Var).f436370j;
                dh.h2 h2VarB = this.f436385g.l(j17).b();
                if (h2VarB != null) {
                    j16 = h2VarB.f211370b;
                    str2 = h2VarB.f211369a;
                } else {
                    j16 = 100;
                }
                ((f) d3Var).f436372l = ((Long) vVarK.f436510f.f436542a).longValue();
                ((f) d3Var).f436370j = str2;
                ((f) d3Var).f436374n = j16;
            }
            d2 d2Var = this.f436386h;
            if (d2Var != null) {
                a2 a2VarM = d2Var.m(j17);
                if (!a2VarM.f436355c) {
                    fVar2.f436355c = false;
                    ((f) d3Var).f436355c = false;
                }
                ((f) d3Var).f436373m = ((Long) a2VarM.f436290e.f436542a).longValue();
            }
            v(eVar);
            List list = this.f436380b;
            if (((ArrayList) list).size() >= this.f436387i) {
                vi.j.f("Matrix.battery.AbsTaskMonitorFeature", "task list overheat, size = " + ((ArrayList) list).size(), new Object[0]);
                k();
            }
        }
    }

    public void v(o2 o2Var) {
        synchronized (this.f436380b) {
            Iterator it = ((ArrayList) this.f436380b).iterator();
            while (it.hasNext()) {
                o2 o2Var2 = (o2) it.next();
                if (((f) o2Var2.f436476c).f436365e.equals(((f) o2Var.f436476c).f436365e)) {
                    d3 d3Var = o2Var2.f436476c;
                    if (((f) d3Var).f436364d == ((f) o2Var.f436476c).f436364d && !((f) d3Var).f436371k) {
                        it.remove();
                    }
                }
            }
            ((ArrayList) this.f436380b).add(o2Var);
        }
    }
}
