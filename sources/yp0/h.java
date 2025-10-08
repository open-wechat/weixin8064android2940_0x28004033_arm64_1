package yp0;

import androidx.lifecycle.b1;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import rq0.n5;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final n5 f438291a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f438292b;

    /* renamed from: c, reason: collision with root package name */
    public final j0 f438293c;

    /* renamed from: d, reason: collision with root package name */
    public final j0 f438294d;

    /* renamed from: e, reason: collision with root package name */
    public final g0 f438295e;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f438296f;

    public h(n5 materialService) {
        o.g(materialService, "materialService");
        this.f438291a = materialService;
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f438292b = y0.a(((b3) objA).plus(b0.f293133a));
        j0 j0Var = new j0(new lo0.h(new vp0.e(null, 0, null, 7, null)));
        this.f438293c = j0Var;
        j0 j0Var2 = new j0(new lo0.h(new vp0.e(null, 0, null, 7, null)));
        this.f438294d = j0Var2;
        this.f438295e = b1.a(j0Var, new f());
        this.f438296f = b1.a(j0Var2, new g());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(yp0.h r4, vp0.b r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4.getClass()
            boolean r0 = r7 instanceof yp0.a
            if (r0 == 0) goto L16
            r0 = r7
            yp0.a r0 = (yp0.a) r0
            int r1 = r0.f438273h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f438273h = r1
            goto L1b
        L16:
            yp0.a r0 = new yp0.a
            r0.<init>(r4, r7)
        L1b:
            java.lang.Object r7 = r0.f438271f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f438273h
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f438270e
            r5 = r4
            vp0.b r5 = (vp0.b) r5
            java.lang.Object r4 = r0.f438269d
            yp0.h r4 = (yp0.h) r4
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f438269d = r4
            r0.f438270e = r5
            r0.f438273h = r3
            java.lang.Object r7 = r4.c(r5, r6, r0)
            if (r7 != r1) goto L4b
            goto L7d
        L4b:
            java.util.List r7 = (java.util.List) r7
            java.util.Iterator r6 = r7.iterator()
            r0 = 0
        L52:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r6.next()
            vp0.a r1 = (vp0.a) r1
            boolean r1 = r1.f385287c
            if (r1 == 0) goto L63
            goto L67
        L63:
            int r0 = r0 + 1
            goto L52
        L66:
            r0 = -1
        L67:
            r4.b(r5)
            vp0.e r4 = new vp0.e
            vp0.i r6 = vp0.i.f385303a
            r4.<init>(r7, r0, r6)
            lo0.h r6 = new lo0.h
            r6.<init>(r4)
            lo0.k r1 = new lo0.k
            int r4 = r5.f385291d
            r1.<init>(r4, r6)
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: yp0.h.a(yp0.h, vp0.b, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final lo0.h b(vp0.b bVar) {
        lo0.h hVar;
        int iOrdinal = bVar.ordinal();
        if (iOrdinal != 0) {
            return (iOrdinal == 1 && (hVar = (lo0.h) this.f438293c.getValue()) != null) ? hVar : new lo0.h(new vp0.e(null, 0, null, 7, null));
        }
        lo0.h hVar2 = (lo0.h) this.f438294d.getValue();
        return hVar2 == null ? new lo0.h(new vp0.e(null, 0, null, 7, null)) : hVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(vp0.b r12, java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof yp0.c
            if (r0 == 0) goto L13
            r0 = r14
            yp0.c r0 = (yp0.c) r0
            int r1 = r0.f438282h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f438282h = r1
            goto L18
        L13:
            yp0.c r0 = new yp0.c
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f438280f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f438282h
            r3 = 0
            r4 = 0
            ph5.p0 r5 = ph5.p0.f327427d
            r6 = 1
            if (r2 == 0) goto L3c
            if (r2 != r6) goto L34
            java.lang.Object r12 = r0.f438279e
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r12 = r0.f438278d
            yp0.h r12 = (yp0.h) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto L77
        L34:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3c:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.String r14 = "<this>"
            kotlin.jvm.internal.o.g(r12, r14)
            com.tencent.maas.material.g[] r14 = com.tencent.maas.material.g.values()
            int r2 = r14.length
            r7 = r4
        L4a:
            if (r7 >= r2) goto L5d
            r8 = r14[r7]
            int r9 = r8.f29698d
            int r10 = r12.f385291d
            if (r9 != r10) goto L56
            r9 = r6
            goto L57
        L56:
            r9 = r4
        L57:
            if (r9 == 0) goto L5a
            goto L5e
        L5a:
            int r7 = r7 + 1
            goto L4a
        L5d:
            r8 = r3
        L5e:
            if (r8 != 0) goto L61
            return r5
        L61:
            r12 = -1
            int r14 = r8.f29698d
            if (r12 != r14) goto L67
            return r5
        L67:
            r0.f438278d = r11
            r0.f438279e = r13
            r0.f438282h = r6
            rq0.n5 r12 = r11.f438291a
            java.lang.Object r14 = r12.R3(r14, r0)
            if (r14 != r1) goto L76
            return r1
        L76:
            r12 = r11
        L77:
            com.tencent.maas.material.MJMaterialPack r14 = (com.tencent.maas.material.MJMaterialPack) r14
            if (r14 == 0) goto L8b
            java.util.List r14 = r14.a()
            java.lang.Object r14 = ph5.n0.Y(r14, r4)
            com.tencent.maas.material.MJMaterialCategory r14 = (com.tencent.maas.material.MJMaterialCategory) r14
            if (r14 == 0) goto L8b
            java.util.List r3 = r14.a()
        L8b:
            if (r3 == 0) goto Lcc
            java.util.ArrayList r5 = new java.util.ArrayList
            r14 = 10
            int r14 = ph5.d0.q(r3, r14)
            r5.<init>(r14)
            java.util.Iterator r14 = r3.iterator()
        L9c:
            boolean r0 = r14.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r14.next()
            com.tencent.maas.material.MJMaterialInfo r0 = (com.tencent.maas.material.MJMaterialInfo) r0
            vp0.a r1 = new vp0.a
            kotlin.jvm.internal.o.d(r0)
            rq0.n5 r2 = r12.f438291a
            java.lang.String r3 = "getMaterialID(...)"
            java.lang.String r4 = r0.f29674b
            kotlin.jvm.internal.o.f(r4, r3)
            boolean r2 = r2.Q3(r4)
            if (r2 == 0) goto Lbf
            lo0.i r2 = lo0.i.f298887f
            goto Lc1
        Lbf:
            lo0.i r2 = lo0.i.f298885d
        Lc1:
            boolean r3 = kotlin.jvm.internal.o.b(r4, r13)
            r1.<init>(r0, r2, r3)
            r5.add(r1)
            goto L9c
        Lcc:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yp0.h.c(vp0.b, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d() {
        y0.d(this.f438292b, this + " onCleared.", null, 2, null);
    }

    public final void e() {
        this.f438293c.setValue(new lo0.h(new vp0.e(null, 0, null, 7, null)));
        this.f438294d.setValue(new lo0.h(new vp0.e(null, 0, null, 7, null)));
    }
}
