package yg;

/* loaded from: classes11.dex */
public class g0 implements dh.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f436389a;

    public g0(c1 c1Var) {
        this.f436389a = c1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    @Override // dh.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void accept(java.lang.Object r6) {
        /*
            r5 = this;
            yg.o2 r6 = (yg.o2) r6
            yg.d3 r0 = r6.f436476c
            bh.g r0 = (bh.g) r0
            yg.c1 r1 = r5.f436389a
            r1.getClass()
            boolean r2 = r0.f436354b
            if (r2 == 0) goto Lb5
            xg.f0 r2 = r1.f436319k
            if (r2 != 0) goto L14
            goto L2e
        L14:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0.f15822f = r3
            xg.a0 r2 = r2.f423264d
            boolean r2 = r2.D
            yg.b1 r3 = new yg.b1
            r3.<init>()
            yg.o0 r4 = new yg.o0
            r4.<init>(r1, r2, r3, r0)
            java.lang.Class<yg.k1> r0 = yg.k1.class
            r1.x(r0, r4)
        L2e:
            yg.d3 r6 = r6.f436476c
            bh.g r6 = (bh.g) r6
            java.util.Map r0 = r6.f15822f
            java.lang.String r1 = "JiffyUid"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.util.Map
            r2 = 0
            if (r1 == 0) goto L53
            java.util.Map r0 = (java.util.Map) r0
            java.lang.String r1 = "power-cpu-uidDiff"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.lang.Double
            if (r1 == 0) goto L53
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            goto L54
        L53:
            r0 = r2
        L54:
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            yg.x2 r0 = yg.x2.b(r0)
            r6.f15824g = r0
            yg.x2 r0 = r6.f15828i
            java.lang.Number r0 = r0.f436542a
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L8a
            java.util.Map r0 = r6.f15822f
            java.lang.String r1 = "power-mobile-statByte"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.lang.Double
            if (r1 == 0) goto L7f
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            goto L80
        L7f:
            r0 = r2
        L80:
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            yg.x2 r0 = yg.x2.b(r0)
            r6.f15828i = r0
        L8a:
            yg.x2 r0 = r6.f15830j
            java.lang.Number r0 = r0.f436542a
            java.lang.Double r0 = (java.lang.Double) r0
            double r0 = r0.doubleValue()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto Lb4
            java.util.Map r0 = r6.f15822f
            java.lang.String r1 = "power-wifi-statByte"
            java.lang.Object r0 = r0.get(r1)
            boolean r1 = r0 instanceof java.lang.Double
            if (r1 == 0) goto Laa
            java.lang.Double r0 = (java.lang.Double) r0
            double r2 = r0.doubleValue()
        Laa:
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            yg.x2 r0 = yg.x2.b(r0)
            r6.f15830j = r0
        Lb4:
            return
        Lb5:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Only support delta snapshot"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: yg.g0.accept(java.lang.Object):void");
    }
}
