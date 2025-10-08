package yo;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.k2;
import com.tencent.mm.storage.l2;
import com.tencent.mm.storage.q7;
import com.tencent.mm.storage.v7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.p1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: c, reason: collision with root package name */
    public int f438011c;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f438013e;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.j0 f438015g;

    /* renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.g0 f438016h;

    /* renamed from: i, reason: collision with root package name */
    public h2 f438017i;

    /* renamed from: j, reason: collision with root package name */
    public h2 f438018j;

    /* renamed from: a, reason: collision with root package name */
    public volatile b f438009a = b.f437938d;

    /* renamed from: b, reason: collision with root package name */
    public volatile z65.p0 f438010b = z65.p0.f442208d;

    /* renamed from: d, reason: collision with root package name */
    public int f438012d = -2;

    /* renamed from: f, reason: collision with root package name */
    public final kt4.a f438014f = new e(this);

    public n() {
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0(c.f437945d);
        this.f438015g = j0Var;
        this.f438016h = j0Var;
    }

    public final void a(AppCompatActivity activity) {
        c1 c1VarA;
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f438011c = 0;
        this.f438012d = -2;
        StringBuilder sb6 = new StringBuilder("addClsDbObserver >> dataType: ");
        sb6.append(this.f438009a);
        sb6.append(", currentIdentifyType: ");
        r0 r0Var = r0.f438043a;
        sb6.append(r0.f438056n);
        m2.j("MicroMsg.ImageDataManager", sb6.toString(), null);
        if (this.f438009a == b.f437939e || r0.f438056n == c.f437948g) {
            return;
        }
        m2.j("MicroMsg.ImageDataManager", "go to addClsDbObserver", null);
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        ((l2) ((q7) c1VarA).C3(l2.class)).D3(activity, this.f438014f);
    }

    public final void b(kt4.c cVar) {
        HashMap map;
        c1 c1VarA;
        kt4.b bVar = cVar.f294025a;
        kt4.b bVar2 = kt4.b.f294019b;
        if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294020c)) {
            k2 k2Var = (k2) cVar.f294028d;
            if (k2Var != null) {
                m2.j("MicroMsg.ImageDataManager", "observe insert cls >> labelId: " + k2Var.field_label_id + ", cropLabelId: " + k2Var.field_crop_label_id, null);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.o.b(bVar, kt4.b.f294021d)) {
            if (kotlin.jvm.internal.o.b(bVar, kt4.b.f294022e)) {
                return;
            } else {
                if (!kotlin.jvm.internal.o.b(bVar, kt4.b.f294023f) || (map = cVar.f294029e) == null) {
                    return;
                }
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    b((kt4.c) ((Map.Entry) it.next()).getValue());
                }
                return;
            }
        }
        if (((k2) cVar.f294028d) != null) {
            String str = o.f438024b;
            synchronized (ug0.k.f372755i) {
                j1.b().c();
                if (!ug0.k.class.isAssignableFrom(q7.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(q7.class);
            }
            List listM3 = ((l2) ((q7) c1VarA).C3(l2.class)).M3(str, "0", 0, 1);
            StringBuilder sb6 = new StringBuilder("isExitNoRecImage >> ");
            sb6.append(str);
            sb6.append(' ');
            ArrayList arrayList = (ArrayList) listM3;
            sb6.append(!arrayList.isEmpty());
            m2.j("MicroMsg.ImageQueryStorage", sb6.toString(), null);
            ah0.v.V(new k(this, !arrayList.isEmpty()));
        }
    }

    public final Object c(ArrayList arrayList, ArrayList arrayList2, Continuation continuation) {
        boolean z16 = this.f438013e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            m2.j("MicroMsg.ImageDataManager", "startIdentify >> isDoingWork", null);
            return f0Var;
        }
        this.f438013e = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        fs4.l.f233241b = jCurrentTimeMillis;
        m2.j("MicroMsg.ImageQueryConsumeTimeReporter", "setStartTimeStamp >> " + jCurrentTimeMillis, null);
        fs4.i.f233207b = jCurrentTimeMillis;
        fs4.l.f233256q = (long) 2;
        fs4.l.f233245f = arrayList.size();
        fs4.l.f233246g = arrayList2.size();
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            m2.j("MicroMsg.ImageDataManager", "startIdentifyWithNoRecData >> no new image need to rec", null);
            this.f438009a = b.f437939e;
            this.f438015g.postValue(c.f437948g);
            fs4.l.f233240a.a(6, 0, 0L);
            return f0Var;
        }
        this.f438009a = b.f437940f;
        this.f438015g.postValue(c.f437946e);
        m2.j("MicroMsg.ImageDataManager", "startIdentifyWithNoRecData >> data: " + arrayList.size() + " oldNoRecData: " + arrayList2.size() + ", " + Thread.currentThread(), null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            v7.f183842a.c((QueryImageData) it.next(), o.f438024b);
        }
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new l(arrayList, arrayList2, null), continuation);
        return objG == uh5.a.f373049d ? objG : f0Var;
    }

    public final void d() {
        c1 c1VarA;
        m2.j("MicroMsg.ImageDataManager", "stopCurrentRoomIdentify", null);
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        if (l2Var.C3().hasObserver()) {
            m2.j("MicroMsg.ImageDataManager", "removeClsDbObserver", null);
            kt4.a observer = this.f438014f;
            kotlin.jvm.internal.o.g(observer, "observer");
            l2Var.C3().removeObserver(observer);
        }
        this.f438017i = null;
        this.f438018j = null;
    }
}
