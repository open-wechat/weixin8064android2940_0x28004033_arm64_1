package yh4;

import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import es2.x;
import es2.z;
import fs2.t;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import q10.s;

/* loaded from: classes.dex */
public class f implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Map f436964a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f436965b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public boolean f436966c = false;

    /* renamed from: d, reason: collision with root package name */
    public final x f436967d = new d(this);

    /* renamed from: e, reason: collision with root package name */
    public final x f436968e = new e(this);

    public final boolean a(a aVar, x xVar) {
        if (x8.K0(aVar.f436957a)) {
            return false;
        }
        t tVar = new t();
        tVar.f233110b = 17;
        tVar.f233111c = aVar.f436957a;
        tVar.f233115g = new int[]{131072};
        tVar.f233116h = new int[]{1, 5};
        tVar.f233117i = aVar.f436958b;
        ((s) n0.c(s.class)).getClass();
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233118j = new HashSet();
        tVar.f233121m = xVar;
        tVar.f233123o = 1;
        ((d0) ((z) n0.c(z.class))).ob(2, tVar).f233043m = aVar;
        return true;
    }

    public a b(String str, long j16, int i16) throws InterruptedException {
        boolean z16;
        boolean zD = d();
        x xVar = this.f436967d;
        Map map = this.f436964a;
        if (!zD) {
            m2.j("FTSMatchContact", "Use old logic", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            q qVar = new q(str, i16);
            CountDownLatch countDownLatch = (CountDownLatch) ((ConcurrentHashMap) map).get(qVar);
            if (countDownLatch != null) {
                m2.j("FTSMatchContact", "have a running task ,wait for result, query %s,maxMatch %d", str, Integer.valueOf(i16));
            } else if (c(qVar, xVar)) {
                m2.j("FTSMatchContact", "not have a running task ,start new task, query %s,maxMatch %d", str, Integer.valueOf(i16));
                countDownLatch = new CountDownLatch(1);
                ((ConcurrentHashMap) map).put(qVar, countDownLatch);
            } else {
                m2.j("FTSMatchContact", "start new task fail, query %s,maxMatch %d", str, Integer.valueOf(i16));
            }
            if (countDownLatch != null) {
                try {
                    m2.j("FTSMatchContact", "queryUserName query for " + str + " using latch " + countDownLatch, null);
                    countDownLatch.await(j16, TimeUnit.MILLISECONDS);
                } catch (Exception e16) {
                    m2.n("FTSMatchContact", e16, "", new Object[0]);
                }
            }
            ((ConcurrentHashMap) map).remove(qVar);
            m2.j("FTSMatchContact", "queryUserName coast: %d, query %s, timeoutMs: %d, maxMatch %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), str, Long.valueOf(j16), Integer.valueOf(i16));
            return qVar;
        }
        m2.j("FTSMatchContact", "Use new logic", null);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        q qVar2 = new q(str, i16);
        CountDownLatch countDownLatch2 = (CountDownLatch) ((ConcurrentHashMap) map).get(qVar2);
        boolean z17 = countDownLatch2 != null;
        if (countDownLatch2 == null) {
            countDownLatch2 = new CountDownLatch(1);
            ((ConcurrentHashMap) map).put(qVar2, countDownLatch2);
            if (x8.K0(str)) {
                m2.j("FTSMatchContact", "new logic start new task fail, query %s,maxMatch %d", str, Integer.valueOf(i16));
                z16 = false;
            } else {
                m2.j("FTSMatchContact", "new logic not have a running task ,start new task, query %s,maxMatch %d", str, Integer.valueOf(i16));
                z16 = true;
            }
            c(qVar2, xVar);
            z17 = z16;
        } else {
            m2.j("FTSMatchContact", "new logic have a running task ,wait for result, query %s,maxMatch %d", str, Integer.valueOf(i16));
        }
        try {
            m2.j("FTSMatchContact", "new logic try to wait for latch", null);
            if (z17) {
                m2.j("FTSMatchContact", "new logic waiting for latch using latch " + countDownLatch2, null);
                m2.j("FTSMatchContact", "new logic latch wait finished, result is " + countDownLatch2.await(j16, TimeUnit.MILLISECONDS), null);
            } else {
                m2.j("FTSMatchContact", "new logic latch is null, do not wait", null);
            }
        } catch (Exception e17) {
            m2.n("FTSMatchContact", e17, "new logic wait for task finish error", new Object[0]);
        }
        ((ConcurrentHashMap) map).remove(qVar2);
        m2.j("FTSMatchContact", "new logic queryUserName coast: %d, query %s, timeoutMs: %d, maxMatch %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), str, Long.valueOf(j16), Integer.valueOf(i16));
        return qVar2;
    }

    public final boolean c(a aVar, x xVar) {
        if (x8.K0(aVar.f436957a)) {
            return false;
        }
        t tVar = new t();
        tVar.f233111c = aVar.f436957a;
        tVar.f233115g = new int[]{131072};
        tVar.f233116h = new int[]{1, 5};
        tVar.f233117i = aVar.f436958b;
        ((s) n0.c(s.class)).getClass();
        tVar.f233120l = hs2.b.f264699d;
        tVar.f233118j = new HashSet();
        tVar.f233121m = xVar;
        tVar.f233123o = 1;
        ((d0) ((z) n0.c(z.class))).ob(2, tVar).f233043m = aVar;
        return true;
    }

    public final boolean d() {
        boolean zL = qy1.d.g().l("clicfg_fts_contact_query_username_use_new_logic", false, true, true);
        if (this.f436966c != zL) {
            m2.j("FTSMatchContact", "useNewQueryUserName:" + this.f436966c + " to:" + zL, null);
            this.f436966c = zL;
        }
        return this.f436966c;
    }
}
