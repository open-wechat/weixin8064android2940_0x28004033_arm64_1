package zg2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import wq4.ac2;
import wq4.li1;

/* loaded from: classes9.dex */
public final class j extends jq1.f {

    /* renamed from: l */
    public static final h f444679l = new h(null);

    /* renamed from: e */
    public final String f444680e;

    /* renamed from: f */
    public int f444681f;

    /* renamed from: g */
    public int f444682g;

    /* renamed from: h */
    public boolean f444683h;

    /* renamed from: i */
    public int f444684i;

    /* renamed from: j */
    public boolean f444685j;

    /* renamed from: k */
    public boolean f444686k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String key) {
        super(key);
        kotlin.jvm.internal.o.g(key, "key");
        this.f444680e = "NearLiveStreamCache@" + hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0013  */
    @Override // jq1.f, jq1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.j.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jq1.f, jq1.d
    public void c(Object obj, long j16) {
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("saveCache, key=");
        String key = (String) this.f282103a;
        sb6.append(key);
        sb6.append(", errType: ");
        sb6.append(result.f66520a);
        sb6.append(" errCode: ");
        sb6.append(result.f66521b);
        String string = sb6.toString();
        String str = this.f444680e;
        m2.j(str, string, null);
        if (result.f66520a == 0 && result.f66521b == 0) {
            this.f282108b = result;
            this.f282109c = j16;
            ac2 ac2Var = (ac2) result.f66523d;
            if (ac2Var != null) {
                rg2.b bVar = rg2.b.f345652a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                kotlin.jvm.internal.o.g(key, "key");
                HashMap map = rg2.b.f345654c;
                Object aVar = map.get(key);
                if (aVar == null) {
                    aVar = new rg2.a();
                    map.put(key, aVar);
                }
                ((rg2.a) aVar).f345634a = jCurrentTimeMillis;
                int iH = h(ac2Var);
                rg2.b.f345655d = iH * 1000;
                StringBuilder sb7 = new StringBuilder("saveCache: key=");
                sb7.append(key);
                sb7.append(", prefetchInterval = ");
                sb7.append(rg2.b.f345655d);
                sb7.append("  preload_feed_effective_time: ");
                li1 li1Var = (li1) ac2Var.getCustom(14);
                sb7.append(li1Var != null ? Integer.valueOf(li1Var.getInteger(2)) : null);
                sb7.append("  prefech_min_interval: ");
                sb7.append(ac2Var.getInteger(3));
                sb7.append(" validTime: ");
                sb7.append(iH);
                m2.j(str, sb7.toString(), null);
            }
        }
    }

    @Override // jq1.f
    public boolean d() {
        ac2 ac2Var;
        ac2 ac2Var2;
        Object obj = this.f282108b;
        if (obj == null) {
            return false;
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int iH = (fVar == null || (ac2Var2 = (ac2) fVar.f66523d) == null) ? 0 : h(ac2Var2);
        rg2.b bVar = rg2.b.f345652a;
        Object obj2 = this.f282103a;
        long jA = bVar.a((String) obj2);
        boolean z16 = this.f444686k || ((long) (iH * 1000)) + jA > System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("checkCacheAvailable: key=");
        sb6.append((String) obj2);
        sb6.append(", result=");
        sb6.append(z16);
        sb6.append(", doNotCheckTime=");
        sb6.append(this.f444686k);
        sb6.append(" prefech_min_interval=");
        com.tencent.mm.modelbase.f fVar2 = (com.tencent.mm.modelbase.f) this.f282108b;
        sb6.append((fVar2 == null || (ac2Var = (ac2) fVar2.f66523d) == null) ? null : Integer.valueOf(ac2Var.getInteger(3)));
        sb6.append(", lastRespSetTime=");
        sb6.append(jA);
        sb6.append(" validTime=");
        sb6.append(iH);
        sb6.append(", isRedDotRequest=");
        sb6.append(this.f444685j);
        sb6.append(", offestTime=");
        sb6.append(System.currentTimeMillis() - jA);
        m2.j(this.f444680e, sb6.toString(), null);
        return z16;
    }

    public void g() {
        this.f282108b = null;
        this.f282109c = 0L;
        m2.j(this.f444680e, "clearCache", null);
        this.f444681f = 0;
        this.f444682g = 0;
        this.f444683h = false;
        this.f444684i = 0;
        this.f444686k = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int h(wq4.ac2 r7) {
        /*
            r6 = this;
            boolean r0 = r6.j()
            r1 = 3
            if (r0 != 0) goto Lc
            int r7 = r7.getInteger(r1)
            return r7
        Lc:
            boolean r0 = r6.f444685j
            r2 = 0
            if (r0 == 0) goto L61
            r0 = 14
            com.tencent.mm.protobuf.f r0 = r7.getCustom(r0)
            wq4.li1 r0 = (wq4.li1) r0
            r3 = 0
            r4 = 2
            if (r0 == 0) goto L37
            int r0 = r0.getInteger(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r5 = r0.intValue()
            if (r5 <= 0) goto L2c
            r2 = 1
        L2c:
            if (r2 == 0) goto L2f
            goto L30
        L2f:
            r0 = r3
        L30:
            if (r0 == 0) goto L37
            int r7 = r0.intValue()
            goto L76
        L37:
            java.lang.Object r0 = r6.f282108b
            com.tencent.mm.modelbase.f r0 = (com.tencent.mm.modelbase.f) r0
            if (r0 == 0) goto L4b
            com.tencent.mm.modelbase.i r0 = r0.f66525f
            boolean r2 = r0 instanceof zg2.b
            if (r2 == 0) goto L46
            r3 = r0
            zg2.b r3 = (zg2.b) r3
        L46:
            if (r3 == 0) goto L4b
            java.lang.String r0 = r3.f444660v
            goto L4d
        L4b:
            java.lang.String r0 = ""
        L4d:
            java.util.HashMap r2 = bh2.k.f15921b
            java.lang.Object r0 = r2.get(r0)
            wq4.li1 r0 = (wq4.li1) r0
            if (r0 == 0) goto L5c
            int r7 = r0.getInteger(r4)
            goto L76
        L5c:
            int r7 = r7.getInteger(r1)
            goto L76
        L61:
            r0 = 16
            com.tencent.mm.protobuf.f r7 = r7.getCustom(r0)
            wq4.yb2 r7 = (wq4.yb2) r7
            if (r7 == 0) goto L70
            r0 = 7
            int r2 = r7.getInteger(r0)
        L70:
            if (r2 > 0) goto L75
            r7 = 300(0x12c, float:4.2E-43)
            goto L76
        L75:
            r7 = r2
        L76:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.j.h(wq4.ac2):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i() {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.j.i():boolean");
    }

    public final boolean j() {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) this.f282108b;
        if (fVar == null) {
            return false;
        }
        com.tencent.mm.modelbase.i iVar = fVar.f66525f;
        b bVar = iVar instanceof b ? (b) iVar : null;
        if (bVar == null) {
            return false;
        }
        int i16 = bVar.f444658t.f444642a;
        return i16 == 10 || i16 == 9;
    }

    @Override // jq1.f, jq1.d
    /* renamed from: k */
    public com.tencent.mm.modelbase.f a(boolean z16) {
        m2.j(this.f444680e, "removeCache: key=" + ((String) this.f282103a) + ", needRecycle=" + z16, null);
        return (com.tencent.mm.modelbase.f) super.a(z16);
    }
}
