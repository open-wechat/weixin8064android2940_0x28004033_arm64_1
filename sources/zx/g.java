package zx;

/* loaded from: classes.dex */
public final class g implements n {
    @Override // zx.n
    public e a() {
        e eVar = f.f447813a;
        return f.f447822j;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    @Override // zx.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(int r6, android.content.Context r7, org.json.JSONObject r8, ox.y1 r9, org.json.JSONObject r10) {
        /*
            r5 = this;
            java.lang.String r6 = "data"
            kotlin.jvm.internal.o.g(r8, r6)
            java.lang.String r7 = "callback"
            kotlin.jvm.internal.o.g(r9, r7)
            org.json.JSONObject r6 = r8.optJSONObject(r6)
            if (r6 != 0) goto L14
            r9.a()
            return
        L14:
            java.lang.String r7 = "stepName"
            java.lang.String r6 = r6.optString(r7)
            r7 = 0
            r8 = 1
            if (r6 == 0) goto L27
            int r10 = r6.length()
            if (r10 != 0) goto L25
            goto L27
        L25:
            r10 = r7
            goto L28
        L27:
            r10 = r8
        L28:
            if (r10 == 0) goto L2e
            r9.a()
            return
        L2e:
            java.lang.Class<ox.e2> r10 = ox.e2.class
            bv4.m r0 = bv4.n0.c(r10)
            ox.e2 r0 = (ox.e2) r0
            r0.getClass()
            java.lang.String r0 = "ecsExtraFreightPay"
            boolean r0 = kotlin.jvm.internal.o.b(r6, r0)
            if (r0 == 0) goto Lb2
            bv4.m r10 = bv4.n0.c(r10)
            ox.e2 r10 = (ox.e2) r10
            kotlin.jvm.internal.o.d(r6)
            nx.n r10 = (nx.n) r10
            r10.getClass()
            int r0 = r6.length()
            if (r0 <= 0) goto L56
            r7 = r8
        L56:
            r8 = 0
            java.lang.String r0 = "Ecs.EcsMonitorService"
            if (r7 == 0) goto La9
            java.util.Map r7 = r10.f314973d
            r10 = r7
            java.util.LinkedHashMap r10 = (java.util.LinkedHashMap) r10
            java.lang.Object r10 = r10.get(r6)
            java.lang.Long r10 = (java.lang.Long) r10
            if (r10 == 0) goto L9f
            long r1 = r10.longValue()
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "endStep stepName = "
            r10.<init>(r1)
            r10.append(r6)
            java.lang.String r1 = ", duration = "
            r10.append(r1)
            r10.append(r3)
            java.lang.String r1 = " ms"
            r10.append(r1)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r8)
            com.tencent.wechat.aff.brand_service.a r10 = com.tencent.wechat.aff.brand_service.a.f202667b
            com.tencent.wechat.mm.brand_service.l1 r1 = com.tencent.wechat.mm.brand_service.l1.EcsStepMonitor
            int r2 = (int) r3
            r10.d(r1, r2, r6)
            java.lang.Object r7 = r7.remove(r6)
            java.lang.Long r7 = (java.lang.Long) r7
            if (r7 != 0) goto Lae
        L9f:
            java.lang.String r7 = "endStep called without matching beginStep for stepName = "
            java.lang.String r6 = r7.concat(r6)
            com.tencent.mm.sdk.platformtools.m2.s(r0, r6, r8)
            goto Lae
        La9:
            java.lang.String r6 = "endStep called with empty stepName"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r6, r8)
        Lae:
            r9.c(r8)
            return
        Lb2:
            r9.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zx.g.c(int, android.content.Context, org.json.JSONObject, ox.y1, org.json.JSONObject):void");
    }

    @Override // zx.n
    public boolean e() {
        return true;
    }
}
