package zk2;

import wq4.ms0;

/* loaded from: classes.dex */
public final class y4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qp2.f f445881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b5 f445882e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f445883f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ms0 f445884g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4(qp2.f fVar, b5 b5Var, di5.a aVar, ms0 ms0Var) {
        super(3);
        this.f445881d = fVar;
        this.f445882e = b5Var;
        this.f445883f = aVar;
        this.f445884g = ms0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    @Override // di5.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            r4 = this;
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            java.lang.String r6 = (java.lang.String) r6
            wq4.fu1 r7 = (wq4.fu1) r7
            java.lang.String r0 = "errMsg"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "<anonymous parameter 2>"
            kotlin.jvm.internal.o.g(r7, r0)
            qp2.f r7 = r4.f445881d
            r7.b()
            zk2.b5 r7 = r4.f445882e
            if (r5 == 0) goto L86
            tb2.e r5 = r7.f445417i
            java.lang.Class<zd2.c6> r6 = zd2.c6.class
            androidx.lifecycle.c1 r5 = r5.a(r6)
            zd2.c6 r5 = (zd2.c6) r5
            wq4.jn2 r5 = r5.f443671x0
            wq4.xt1 r6 = new wq4.xt1
            r6.<init>()
            wq4.ms0 r0 = r4.f445884g
            r1 = 1
            com.tencent.mm.protobuf.g r0 = r0.getByteString(r1)
            r2 = 0
            if (r0 == 0) goto L3d
            byte[] r0 = r0.g()
            goto L3e
        L3d:
            r0 = r2
        L3e:
            if (r0 != 0) goto L41
            goto L51
        L41:
            r6.parseFrom(r0)     // Catch: java.lang.Exception -> L45
            goto L52
        L45:
            r6 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r0 = "safeParser"
            java.lang.String r3 = ""
            com.tencent.mm.sdk.platformtools.m2.m(r0, r3, r6)
        L51:
            r6 = r2
        L52:
            if (r6 == 0) goto L71
            if (r5 != 0) goto L57
            goto L63
        L57:
            r0 = 0
            int r2 = r6.getInteger(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.set(r0, r2)
        L63:
            if (r5 != 0) goto L66
            goto L71
        L66:
            int r6 = r6.getInteger(r1)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r5.set(r1, r6)
        L71:
            r5 = 2131764916(0x7f1026b4, float:1.9160979E38)
            com.tencent.mm.ui.MMActivity r6 = r7.f445416h
            java.lang.String r5 = r6.getString(r5)
            r7 = 2131690794(0x7f0f052a, float:1.9010642E38)
            tw4.u7.i(r6, r5, r7)
            di5.a r5 = r4.f445883f
            r5.invoke()
            goto L8b
        L86:
            com.tencent.mm.ui.MMActivity r5 = r7.f445416h
            tw4.u7.g(r5, r6)
        L8b:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.y4.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
