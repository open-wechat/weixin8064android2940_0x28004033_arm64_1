package zg2;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import wq4.dr2;

/* loaded from: classes9.dex */
public final class e extends jq1.f {

    /* renamed from: e */
    public final String f444668e;

    /* renamed from: f */
    public boolean f444669f;

    /* renamed from: g */
    public final wh2.b f444670g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String themeId, String key) {
        super(key);
        kotlin.jvm.internal.o.g(themeId, "themeId");
        kotlin.jvm.internal.o.g(key, "key");
        this.f444668e = themeId;
        c1 c1VarA = u.f207372a.e(w6.class).a(wh2.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f444670g = (wh2.b) c1VarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0013  */
    @Override // jq1.f, jq1.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof zg2.d
            if (r0 == 0) goto L13
            r0 = r6
            zg2.d r0 = (zg2.d) r0
            int r1 = r0.f444667g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f444667g = r1
            goto L18
        L13:
            zg2.d r0 = new zg2.d
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f444665e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f444667g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r0 = r0.f444664d
            zg2.e r0 = (zg2.e) r0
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
            r5.f444669f = r6
            r0.f444664d = r5
            r0.f444667g = r4
            java.lang.Object r6 = jq1.f.f(r5, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r0 = r5
        L52:
            com.tencent.mm.modelbase.f r6 = (com.tencent.mm.modelbase.f) r6
            r0.f444669f = r3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "requestCache: errType = "
            r0.<init>(r1)
            r1 = 0
            if (r6 == 0) goto L69
            int r2 = r6.f66520a
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L6a
        L69:
            r3 = r1
        L6a:
            r0.append(r3)
            java.lang.String r2 = ", errCode="
            r0.append(r2)
            if (r6 == 0) goto L7c
            int r2 = r6.f66521b
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            goto L7d
        L7c:
            r3 = r1
        L7d:
            r0.append(r3)
            java.lang.String r2 = ", cache="
            r0.append(r2)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "LiveThemeStreamCache"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.e.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // jq1.f, jq1.d
    public void c(Object obj, long j16) {
        com.tencent.mm.modelbase.f result = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.g(result, "result");
        this.f282108b = result;
        this.f282109c = j16;
        if (((dr2) result.f66523d) != null) {
            wh2.b bVar = this.f444670g;
            bVar.E3(r3.f397540w * 1000);
            StringBuilder sb6 = new StringBuilder("saveCache: prefetchInterval = ");
            String themeId = this.f444668e;
            kotlin.jvm.internal.o.g(themeId, "themeId");
            sb6.append(bVar.f392074h);
            sb6.append(" themeId: ");
            sb6.append(themeId);
            m2.j("LiveThemeStreamCache", sb6.toString(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x004e  */
    @Override // jq1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d() {
        /*
            r11 = this;
            java.lang.Object r0 = r11.f282108b
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            wh2.b r0 = r11.f444670g
            r0.getClass()
            java.lang.String r2 = r11.f444668e
            java.lang.String r3 = "themeId"
            kotlin.jvm.internal.o.g(r2, r3)
            java.util.HashMap r3 = r0.f392075i
            java.lang.Object r3 = r3.get(r2)
            wq4.br2 r3 = (wq4.br2) r3
            if (r3 == 0) goto L20
            int r3 = r3.f395872e
            goto L21
        L20:
            r3 = r1
        L21:
            long r3 = (long) r3
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L2e
            int r3 = r0.f392072f
            long r3 = (long) r3
        L2e:
            boolean r7 = r11.f444669f
            if (r7 != 0) goto L4e
            r0.getClass()
            java.util.HashMap r7 = r0.f392073g
            java.lang.Object r7 = r7.get(r2)
            java.lang.Long r7 = (java.lang.Long) r7
            if (r7 != 0) goto L41
            r7 = r5
            goto L45
        L41:
            long r7 = r7.longValue()
        L45:
            long r7 = r7 + r3
            long r9 = java.lang.System.currentTimeMillis()
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L4f
        L4e:
            r1 = 1
        L4f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "checkCacheAvailable: result="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r8 = ", doNotCheckTime="
            r7.append(r8)
            boolean r8 = r11.f444669f
            r7.append(r8)
            java.lang.String r8 = ", preloadEffectiveTime="
            r7.append(r8)
            r7.append(r3)
            java.lang.String r3 = ", lastRespSetTime="
            r7.append(r3)
            r0.getClass()
            java.util.HashMap r0 = r0.f392073g
            java.lang.Object r0 = r0.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 != 0) goto L7e
            goto L82
        L7e:
            long r5 = r0.longValue()
        L82:
            r7.append(r5)
            java.lang.String r0 = r7.toString()
            r2 = 0
            java.lang.String r3 = "LiveThemeStreamCache"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.e.d():boolean");
    }
}
