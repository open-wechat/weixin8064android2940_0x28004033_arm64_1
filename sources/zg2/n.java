package zg2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ac2;

/* loaded from: classes9.dex */
public final class n extends jq1.f {

    /* renamed from: e, reason: collision with root package name */
    public long f444696e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f444697f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String key) {
        super(key);
        kotlin.jvm.internal.o.g(key, "key");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // jq1.f, jq1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof zg2.m
            if (r0 == 0) goto L13
            r0 = r6
            zg2.m r0 = (zg2.m) r0
            int r1 = r0.f444695g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f444695g = r1
            goto L18
        L13:
            zg2.m r0 = new zg2.m
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f444693e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f444695g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.f444692d
            zg2.n r0 = (zg2.n) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L52
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.e1 r6 = r5.f282110d
            if (r6 == 0) goto L43
            boolean r6 = r6.a()
            if (r6 != r4) goto L43
            r6 = r4
            goto L44
        L43:
            r6 = r3
        L44:
            r5.f444697f = r6
            r0.f444692d = r5
            r0.f444695g = r4
            java.lang.Object r6 = jq1.f.f(r5, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r0 = r5
        L52:
            com.tencent.mm.modelbase.f r6 = (com.tencent.mm.modelbase.f) r6
            r0.f444697f = r3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "requestCache: key="
            r1.<init>(r2)
            java.lang.Object r0 = r0.f282103a
            java.lang.String r0 = (java.lang.String) r0
            r1.append(r0)
            java.lang.String r0 = ", errType="
            r1.append(r0)
            r0 = 0
            if (r6 == 0) goto L75
            int r2 = r6.f66520a
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L76
        L75:
            r3 = r0
        L76:
            r1.append(r3)
            java.lang.String r2 = ", errCode="
            r1.append(r2)
            if (r6 == 0) goto L88
            int r2 = r6.f66521b
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L89
        L88:
            r3 = r0
        L89:
            r1.append(r3)
            java.lang.String r2 = ", cache="
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "NearLiveVerticalStreamCache"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.n.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jq1.f, jq1.d
    public void c(Object obj, long j16) {
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(result, "result");
        this.f282108b = result;
        this.f282109c = j16;
        if (((ac2) result.f66523d) != null) {
            this.f444696e = System.currentTimeMillis();
            m2.j("NearLiveVerticalStreamCache", "saveCache: prefetchInterval = 0", null);
        }
    }

    @Override // jq1.f
    public boolean d() {
        ac2 ac2Var;
        if (this.f282108b == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f444696e;
        boolean z16 = this.f444697f || jCurrentTimeMillis <= ((long) ((Number) a20.f118939a.u0().p()).intValue());
        StringBuilder sb6 = new StringBuilder("checkCacheAvailable: result=");
        sb6.append(z16);
        sb6.append(", doNotCheckTime=");
        sb6.append(this.f444697f);
        sb6.append("prefech_min_interval=");
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) this.f282108b;
        sb6.append((fVar == null || (ac2Var = (ac2) fVar.f66523d) == null) ? null : Integer.valueOf(ac2Var.getInteger(3)));
        sb6.append(", lastRespSetTime=");
        sb6.append(this.f444696e);
        sb6.append(", cacheTime: ");
        sb6.append(jCurrentTimeMillis);
        m2.j("NearLiveVerticalStreamCache", sb6.toString(), null);
        return z16;
    }
}
