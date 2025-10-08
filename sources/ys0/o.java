package ys0;

import android.util.ArrayMap;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wq4.gm6;

/* loaded from: classes6.dex */
public final class o {

    /* renamed from: h, reason: collision with root package name */
    public static e f439143h;

    /* renamed from: i, reason: collision with root package name */
    public static q2 f439144i;

    /* renamed from: a, reason: collision with root package name */
    public static final o f439136a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f439137b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f439138c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f439139d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public static final x0 f439140e = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    /* renamed from: f, reason: collision with root package name */
    public static final x0 f439141f = y0.b();

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayMap f439142g = new ArrayMap();

    /* renamed from: j, reason: collision with root package name */
    public static final ArrayMap f439145j = new ArrayMap();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(ys0.o r5, int r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys0.o.a(ys0.o, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof ys0.f
            if (r0 == 0) goto L13
            r0 = r11
            ys0.f r0 = (ys0.f) r0
            int r1 = r0.f439110i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f439110i = r1
            goto L18
        L13:
            ys0.f r0 = new ys0.f
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f439108g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f439110i
            r3 = 2
            r4 = 1
            java.lang.String r5 = "MicroMsg.Maas.CreationSameInfoHolder"
            r6 = 0
            if (r2 == 0) goto L4f
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r9 = r0.f439106e
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r0.f439105d
            ys0.o r10 = (ys0.o) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lbc
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            int r9 = r0.f439107f
            java.lang.Object r10 = r0.f439106e
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r2 = r0.f439105d
            ys0.o r2 = (ys0.o) r2
            kotlin.ResultKt.throwOnFailure(r11)
            r7 = r10
            r10 = r9
            r9 = r7
            goto L96
        L4f:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "await info "
            r11.<init>(r2)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r11, r6)
            java.util.concurrent.ConcurrentHashMap r11 = ys0.o.f439137b
            boolean r11 = r11.contains(r9)
            if (r11 != 0) goto Lb6
            java.lang.String r11 = "awaitInfo no cache, need await"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r11, r6)
            android.util.ArrayMap r11 = ys0.o.f439142g
            java.lang.Object r11 = r11.get(r9)
            kotlinx.coroutines.q2 r11 = (kotlinx.coroutines.q2) r11
            if (r11 == 0) goto L9d
            boolean r2 = r11.a()
            if (r2 == 0) goto L81
            goto L82
        L81:
            r11 = r6
        L82:
            if (r11 == 0) goto L9d
            r0.f439105d = r8
            r0.f439106e = r9
            r0.f439107f = r10
            r0.f439110i = r4
            kotlinx.coroutines.b3 r11 = (kotlinx.coroutines.b3) r11
            java.lang.Object r11 = r11.S(r0)
            if (r11 != r1) goto L95
            return r1
        L95:
            r2 = r8
        L96:
            oh5.f0 r11 = oh5.f0.f319900a
            r7 = r11
            r11 = r10
            r10 = r2
            r2 = r7
            goto La0
        L9d:
            r11 = r10
            r2 = r6
            r10 = r8
        La0:
            if (r2 != 0) goto Lbc
            java.lang.String r2 = "awaitInfo template not been preloaded"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r2, r6)
            ys0.o r2 = ys0.o.f439136a
            r0.f439105d = r10
            r0.f439106e = r9
            r0.f439110i = r3
            java.lang.Object r11 = r2.g(r9, r11, r0)
            if (r11 != r1) goto Lbc
            return r1
        Lb6:
            java.lang.String r10 = "awaitInfo load template from cache"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r6)
            r10 = r8
        Lbc:
            wq4.gm6 r9 = r10.d(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ys0.o.b(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(int r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ys0.o.c(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final gm6 d(String templateId) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        gm6 gm6Var = (gm6) f439137b.get(templateId);
        StringBuilder sb6 = new StringBuilder("get ");
        sb6.append(templateId);
        sb6.append(" info ");
        sb6.append(gm6Var != null);
        m2.j("MicroMsg.Maas.CreationSameInfoHolder", sb6.toString(), null);
        return gm6Var;
    }

    public final void e(String templateId, int i16) {
        kotlin.jvm.internal.o.g(templateId, "templateId");
        if (templateId.length() == 0) {
            m2.s("MicroMsg.Maas.CreationSameInfoHolder", "template id is empty", null);
        } else {
            f439142g.put(templateId, kotlinx.coroutines.l.d(f439141f, null, null, new k(templateId, i16, null), 3, null));
        }
    }

    public final void f(int i16, String cacheKey) {
        kotlin.jvm.internal.o.g(cacheKey, "cacheKey");
        e eVar = (e) f439138c.get(cacheKey);
        if (System.currentTimeMillis() > (eVar != null ? eVar.f439103a : 0L)) {
            q2 q2Var = f439144i;
            boolean z16 = false;
            if (q2Var != null && q2Var.a()) {
                z16 = true;
            }
            if (!z16) {
                StringBuilder sb6 = new StringBuilder("preloadTemplateList cached list expire ");
                sb6.append(eVar != null ? Long.valueOf(eVar.f439103a) : null);
                m2.j("MicroMsg.Maas.CreationSameInfoHolder", sb6.toString(), null);
                f439143h = null;
                f439144i = kotlinx.coroutines.l.d(f439140e, null, null, new l(i16, cacheKey, null), 3, null);
                return;
            }
        }
        f439143h = eVar;
        StringBuilder sb7 = new StringBuilder("preloadTemplateList not expired ");
        sb7.append(eVar != null ? Long.valueOf(eVar.f439103a) : null);
        sb7.append(", loading: ");
        q2 q2Var2 = f439144i;
        sb7.append(q2Var2 != null ? Boolean.valueOf(q2Var2.a()) : null);
        sb7.append(' ');
        m2.j("MicroMsg.Maas.CreationSameInfoHolder", sb7.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.lang.String r6, int r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ys0.m
            if (r0 == 0) goto L13
            r0 = r8
            ys0.m r0 = (ys0.m) r0
            int r1 = r0.f439132g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f439132g = r1
            goto L18
        L13:
            ys0.m r0 = new ys0.m
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f439130e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f439132g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.f439129d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L65
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "reqImpl templateId: "
            r8.<init>(r2)
            r8.append(r6)
            java.lang.String r2 = ", scene: "
            r8.append(r2)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = "MicroMsg.Maas.CreationSameInfoHolder"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r4)
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293216c
            ys0.n r2 = new ys0.n
            r2.<init>(r6, r7, r4)
            r0.f439129d = r6
            r0.f439132g = r3
            java.lang.Object r8 = kotlinx.coroutines.l.g(r8, r2, r0)
            if (r8 != r1) goto L65
            return r1
        L65:
            wq4.gm6 r8 = (wq4.gm6) r8
            if (r8 == 0) goto L6f
            java.util.concurrent.ConcurrentHashMap r7 = ys0.o.f439137b
            r7.put(r6, r8)
            goto L74
        L6f:
            java.util.HashSet r7 = ys0.o.f439139d
            r7.remove(r6)
        L74:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ys0.o.g(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
