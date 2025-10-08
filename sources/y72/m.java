package y72;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import xh0.w;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: c */
    public static boolean f432747c;

    /* renamed from: e */
    public static boolean f432749e;

    /* renamed from: f */
    public static boolean f432750f;

    /* renamed from: g */
    public static boolean f432751g;

    /* renamed from: a */
    public static final m f432745a = new m();

    /* renamed from: b */
    public static final HashMap f432746b = new HashMap();

    /* renamed from: d */
    public static boolean f432748d = true;

    /* renamed from: h */
    public static final HashMap f432752h = new HashMap();

    /* renamed from: i */
    public static final HashMap f432753i = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:37:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final y72.h a(long r8) {
        /*
            r7 = this;
            java.util.HashMap r0 = y72.m.f432753i
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            java.lang.Object r1 = r0.get(r1)
            y72.j r1 = (y72.j) r1
            y72.e r2 = y72.e.f432722a
            boolean r2 = r2.c()
            r3 = 0
            if (r2 == 0) goto L34
            if (r1 == 0) goto L1a
            xh0.w r2 = r1.f432761h
            goto L1b
        L1a:
            r2 = r3
        L1b:
            if (r2 == 0) goto L34
            xh0.w r2 = r1.f432761h
            kotlin.jvm.internal.o.d(r2)
            xh0.t r2 = (xh0.t) r2
            boolean r2 = r2.u()
            if (r2 == 0) goto L34
            boolean r2 = r1.f432739l
            if (r2 != 0) goto L34
            boolean r2 = y72.m.f432747c
            if (r2 == 0) goto L34
            r2 = 1
            goto L35
        L34:
            r2 = 0
        L35:
            y72.h r4 = new y72.h
            r4.<init>(r8, r2, r1)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = " checkAutoPlay feedId: "
            r5.<init>(r6)
            r5.append(r8)
            java.lang.String r6 = "  canReusePlayer:"
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = "  isFloatWindow: "
            r5.append(r2)
            if (r1 == 0) goto L5a
            boolean r1 = r1.f432739l
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L5b
        L5a:
            r1 = r3
        L5b:
            r5.append(r1)
            java.lang.String r1 = "  feedId= "
            r5.append(r1)
            r5.append(r8)
            java.lang.String r8 = " map = "
            r5.append(r8)
            r5.append(r0)
            java.lang.String r8 = r5.toString()
            java.lang.String r9 = "FinderFluentSwitchManager"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r8, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y72.m.a(long):y72.h");
    }

    public final void b(r rVar) {
        w wVar;
        boolean z16 = rVar instanceof i ? ((i) rVar).d().f432739l : false;
        m2.j("FinderFluentSwitchManager", "checkDirectorPlayerStop releaseDirector: " + rVar + " isFloatWindow: " + z16 + " isLiveRoomOnDestroy: " + f432748d + " isDetach: " + rVar.i(), null);
        if (z16) {
            return;
        }
        if (rVar instanceof f) {
            w wVar2 = ((f) rVar).f432724e.f20841z;
            if (wVar2 != null) {
                w.s(wVar2, true, false, false, 6, null);
            }
        } else {
            n nVarD = rVar.d();
            if (nVarD != null && (wVar = nVarD.f432761h) != null) {
                w.s(wVar, true, false, false, 6, null);
            }
        }
        rVar.g();
    }

    public final void c() {
        HashMap map = f432753i;
        for (Map.Entry entry : map.entrySet()) {
            m2.j("FinderFluentSwitchManager", "clearFluentExitLiveRoomPlayerList feedId:" + ((j) entry.getValue()).f432755b + " player:" + ((j) entry.getValue()).f432761h, null);
            w wVar = ((j) entry.getValue()).f432761h;
            if (wVar != null) {
                w.s(wVar, true, false, false, 6, null);
            }
        }
        map.clear();
    }

    public final void d() {
        StringBuilder sb6 = new StringBuilder("clearFluentList exitParamsSize: ");
        sb6.append(f432753i.size());
        sb6.append(" directorSize: ");
        HashMap map = f432752h;
        sb6.append(map.size());
        m2.j("FinderFluentSwitchManager", sb6.toString(), null);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            f432745a.b((r) ((Map.Entry) it.next()).getValue());
        }
        map.clear();
        c();
    }

    public final void e(long j16) {
        StringBuilder sb6 = new StringBuilder("clearFluentList feedId: ");
        sb6.append(j16);
        sb6.append(" exitParamsSize: ");
        HashMap map = f432753i;
        sb6.append(map);
        sb6.append(" directorSize: ");
        HashMap map2 = f432752h;
        sb6.append(map2);
        m2.j("FinderFluentSwitchManager", sb6.toString(), null);
        r rVar = (r) map2.remove(Long.valueOf(j16));
        if (rVar != null) {
            f432745a.b(rVar);
        }
        map.remove(Long.valueOf(j16));
    }

    public final r f(long j16) {
        return (r) f432752h.get(Long.valueOf(j16));
    }

    public final void g() {
        e eVar;
        w wVar;
        w wVar2;
        StringBuilder sb6 = new StringBuilder("release size:");
        HashMap map = f432752h;
        sb6.append(map.size());
        sb6.append(' ');
        sb6.append(map);
        m2.j("FinderFluentSwitchManager", sb6.toString(), null);
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            eVar = e.f432722a;
            if (!zHasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            ((Number) entry.getKey()).longValue();
            r rVar = (r) entry.getValue();
            boolean z16 = rVar instanceof i ? ((i) rVar).d().f432739l : false;
            m2.j("FinderFluentSwitchManager", "square exit start releaseDirector: " + rVar + " isFloatWindow: " + z16 + " isLiveRoomOnDestroy: " + f432748d + " isDetach: " + rVar.i(), null);
            if (!z16 && eVar.c() && (f432748d || !rVar.i())) {
                if (rVar instanceof f) {
                    w wVar3 = ((f) rVar).f432724e.f20841z;
                    if (wVar3 != null) {
                        w.s(wVar3, true, false, false, 6, null);
                    }
                } else {
                    n nVarD = rVar.d();
                    if (nVarD != null && (wVar2 = nVarD.f432761h) != null) {
                        w.s(wVar2, true, false, false, 6, null);
                    }
                }
                rVar.g();
            }
        }
        map.clear();
        HashMap map2 = f432753i;
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Number) entry2.getKey()).longValue();
            j jVar = (j) entry2.getValue();
            m2.j("FinderFluentSwitchManager", "square exit start releaseParams: " + jVar + " isFloatWindow: " + jVar + ".isFloatWindow isLiveRoomOnDestory: " + f432748d, null);
            if (!jVar.f432739l && eVar.c() && f432748d && (wVar = jVar.f432761h) != null) {
                w.s(wVar, true, false, false, 6, null);
            }
        }
        map2.clear();
    }

    public final r h(long j16, boolean z16) {
        r rVar = (r) f432752h.get(Long.valueOf(j16));
        m2.j("FinderFluentSwitchManager", "recordFluentSwitchInRoomPlayer feedId:" + j16 + " director:" + rVar, null);
        if (rVar instanceof i) {
            i iVar = (i) rVar;
            iVar.d();
            f432753i.put(Long.valueOf(j16), iVar.d());
        }
        m2.j("FinderFluentSwitchManager", "getSwitchInLiveRoomDirector feedId:" + j16 + " checkDetach:" + z16 + " director:" + rVar, null);
        boolean z17 = false;
        if (rVar != null && rVar.i()) {
            z17 = true;
        }
        if (z17 && z16) {
            return null;
        }
        return rVar;
    }

    public final r i(Context context, n params) {
        r iVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(params, "params");
        long j16 = params.f432755b;
        boolean z16 = params instanceof g;
        if (z16) {
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.o.f(applicationContext, "getApplicationContext(...)");
            iVar = new f(applicationContext);
        } else {
            Context applicationContext2 = context.getApplicationContext();
            kotlin.jvm.internal.o.f(applicationContext2, "getApplicationContext(...)");
            iVar = new i(applicationContext2);
        }
        r rVar = iVar;
        rVar.h(params);
        m2.j("FinderFluentSwitchManager", "startSwitchOutFromSquare feedId: " + j16 + " director: " + rVar + ' ', null);
        g();
        f432752h.put(Long.valueOf(j16), rVar);
        up2.f fVar = up2.f.f374696e;
        up2.a aVar = up2.a.f374653d;
        up2.a aVar2 = params.f432754a;
        up2.g.f374700a = new up2.e(j16, fVar, aVar2 == aVar ? up2.d.f374669g : z16 ? up2.d.f374671i : aVar2 == up2.a.f374662p ? up2.d.f374672m : up2.d.f374673n, aVar2.ordinal(), (16 & 16) != 0 ? -1L : 0L);
        return rVar;
    }
}
