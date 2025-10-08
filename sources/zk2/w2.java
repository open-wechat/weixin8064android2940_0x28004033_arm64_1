package zk2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f445832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f445833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(long j16, m3 m3Var, Continuation continuation) {
        super(2, continuation);
        this.f445832d = j16;
        this.f445833e = m3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w2(this.f445832d, this.f445833e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r13)
            zk2.m3 r13 = r12.f445833e
            android.view.ViewGroup r0 = r13.f445663n
            r1 = 0
            long r2 = r12.f445832d
            if (r0 == 0) goto L23
            java.lang.Object r0 = r0.getTag()
            boolean r4 = r0 instanceof java.lang.Long
            if (r4 != 0) goto L17
            goto L23
        L17:
            java.lang.Number r0 = (java.lang.Number) r0
            long r4 = r0.longValue()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L23
            r0 = 1
            goto L24
        L23:
            r0 = r1
        L24:
            oh5.f0 r4 = oh5.f0.f319900a
            r5 = 0
            if (r0 == 0) goto L42
            java.lang.String r13 = r13.f445660h
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "bubbleAttachToParent id:"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = " view have attach!"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r13, r0, r5)
            return r4
        L42:
            android.view.ViewGroup r0 = r13.f445656d
            r6 = 2131318942(0x7f09589e, float:1.8256436E38)
            android.view.View r0 = r0.findViewById(r6)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r13.f445663n = r0
            android.view.ViewGroup r0 = r13.f445663n
            if (r0 == 0) goto L5d
            int r0 = r0.indexOfChild(r13)
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r0)
            goto L5e
        L5d:
            r6 = r5
        L5e:
            if (r6 != 0) goto L61
            goto L75
        L61:
            int r0 = r6.intValue()
            r6 = -1
            if (r0 != r6) goto L75
            md2.k4 r0 = md2.k4.f304092a
            r0.Q2(r13)
            android.view.ViewGroup r0 = r13.f445663n
            if (r0 == 0) goto L7c
            r0.addView(r13)
            goto L7c
        L75:
            java.lang.String r0 = r13.f445660h
            java.lang.String r6 = "bubbleAttachToParent, have contain child!"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r5)
        L7c:
            android.view.ViewGroup r0 = r13.f445663n
            if (r0 != 0) goto L81
            goto L84
        L81:
            r0.setVisibility(r1)
        L84:
            android.view.ViewGroup r0 = r13.f445663n
            if (r0 != 0) goto L89
            goto L91
        L89:
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r2)
            r0.setTag(r1)
        L91:
            java.lang.Class<dz0.pa> r0 = dz0.pa.class
            bv4.m r0 = bv4.n0.c(r0)
            dz0.pa r0 = (dz0.pa) r0
            wq4.al2 r1 = r13.getReportObj()
            md2.k4 r5 = md2.k4.f304092a
            aj0.c r6 = r13.f445657e
            java.lang.String r7 = "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout"
            kotlin.jvm.internal.o.e(r6, r7)
            com.tencent.mm.plugin.finder.live.view.k0 r6 = (com.tencent.mm.plugin.finder.live.view.k0) r6
            tb2.e r6 = r6.getBuContext()
            r7 = 31
            java.lang.String r8 = java.lang.String.valueOf(r2)
            r9 = 0
            r10 = 8
            r11 = 0
            wq4.hj0 r5 = md2.k4.m0(r5, r6, r7, r8, r9, r10, r11)
            dz0.d2 r0 = (dz0.d2) r0
            r6 = 18054(0x4686, float:2.5299E-41)
            r0.yc(r1, r6, r5)
            qb2.f r13 = r13.M
            r13.a(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.w2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
