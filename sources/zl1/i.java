package zl1;

import kotlin.jvm.internal.o;
import wq4.xg3;
import wq4.yg3;

/* loaded from: classes8.dex */
public final class i extends c {

    /* renamed from: c, reason: collision with root package name */
    public final String f446031c;

    /* renamed from: d, reason: collision with root package name */
    public final g f446032d;

    /* renamed from: e, reason: collision with root package name */
    public final String f446033e;

    /* renamed from: f, reason: collision with root package name */
    public final String f446034f;

    /* renamed from: g, reason: collision with root package name */
    public final int f446035g;

    public i(String str, g scene, boolean z16) {
        o.g(scene, "scene");
        xg3 xg3Var = new xg3();
        xg3Var.f414305d = str;
        xg3Var.f414306e = scene.f446027d;
        xg3Var.f414307f = z16;
        super(xg3Var, new yg3());
        this.f446031c = str;
        this.f446032d = scene;
        this.f446033e = "MicroMsg.CgiGetAllPlateNo";
        this.f446034f = "/cgi-bin/mmbiz-bin/wxabusiness/getuserplateinfo";
        this.f446035g = 5976;
    }

    @Override // zl1.c
    public int a() {
        return this.f446035g;
    }

    @Override // zl1.c
    public String b() {
        return this.f446033e;
    }

    @Override // zl1.c
    public String c() {
        return this.f446034f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // zl1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object e(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof zl1.h
            if (r0 == 0) goto L13
            r0 = r8
            zl1.h r0 = (zl1.h) r0
            int r1 = r0.f446030f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f446030f = r1
            goto L18
        L13:
            zl1.h r0 = new zl1.h
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f446028d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f446030f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "send with appId:"
            r8.<init>(r2)
            java.lang.String r2 = r7.f446031c
            r8.append(r2)
            java.lang.String r2 = ", scene:"
            r8.append(r2)
            zl1.g r2 = r7.f446032d
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            r7.d(r8)
            r0.f446030f = r3
            java.lang.Object r8 = super.e(r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            r0 = r8
            wq4.yg3 r0 = (wq4.yg3) r0
            java.lang.String r1 = r0.f415162e
            r2 = 0
            if (r1 == 0) goto L7a
            int r4 = r1.length()
            if (r4 <= 0) goto L69
            r4 = r3
            goto L6a
        L69:
            r4 = r2
        L6a:
            if (r4 == 0) goto L7a
            yl1.b r4 = yl1.b.f437633a
            r4.getClass()
            ki5.v[] r5 = yl1.b.f437634b
            r5 = r5[r2]
            ue.s r6 = yl1.b.f437635c
            r6.c(r4, r5, r1)
        L7a:
            java.lang.String r1 = r0.f415163f
            if (r1 == 0) goto L96
            int r4 = r1.length()
            if (r4 <= 0) goto L85
            r2 = r3
        L85:
            if (r2 == 0) goto L96
            yl1.b r2 = yl1.b.f437633a
            r2.getClass()
            ki5.v[] r4 = yl1.b.f437634b
            r5 = 2
            r4 = r4[r5]
            ue.s r5 = yl1.b.f437637e
            r5.c(r2, r4, r1)
        L96:
            wq4.o6 r1 = r0.f415164g
            if (r1 == 0) goto La8
            yl1.b r2 = yl1.b.f437633a
            r2.getClass()
            ki5.v[] r4 = yl1.b.f437634b
            r3 = r4[r3]
            ue.s r4 = yl1.b.f437636d
            r4.c(r2, r3, r1)
        La8:
            wq4.oj6 r0 = r0.f415165h
            if (r0 == 0) goto Lb3
            yl1.b r1 = yl1.b.f437633a
            r1.getClass()
            yl1.b.f437638f = r0
        Lb3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: zl1.i.e(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
