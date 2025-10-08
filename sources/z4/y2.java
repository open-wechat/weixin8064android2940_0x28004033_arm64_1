package z4;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class y2 {

    /* renamed from: a */
    public final kotlinx.coroutines.flow.h2 f441832a;

    /* renamed from: b */
    public z4 f441833b;

    /* renamed from: c */
    public final AtomicBoolean f441834c;

    /* renamed from: d */
    public final zk5.w f441835d;

    /* renamed from: e */
    public final z2 f441836e;

    /* renamed from: f */
    public final kotlinx.coroutines.b0 f441837f;

    /* renamed from: g */
    public final kotlinx.coroutines.flow.j f441838g;

    /* renamed from: h */
    public final Object f441839h;

    /* renamed from: i */
    public final b4 f441840i;

    /* renamed from: j */
    public final h3 f441841j;

    /* renamed from: k */
    public final kotlinx.coroutines.flow.j f441842k;

    /* renamed from: l */
    public final di5.a f441843l;

    public y2(Object obj, b4 pagingSource, h3 config, kotlinx.coroutines.flow.j retryFlow, boolean z16, g4 g4Var, c4 c4Var, di5.a invalidate) {
        kotlin.jvm.internal.o.g(pagingSource, "pagingSource");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(retryFlow, "retryFlow");
        kotlin.jvm.internal.o.g(invalidate, "invalidate");
        this.f441839h = obj;
        this.f441840i = pagingSource;
        this.f441841j = config;
        this.f441842k = retryFlow;
        this.f441843l = invalidate;
        if (!(config.f441559f == Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.".toString());
        }
        this.f441832a = kotlinx.coroutines.flow.q2.b(1, 0, null, 6, null);
        this.f441834c = new AtomicBoolean(false);
        this.f441835d = zk5.z.a(-2, null, null, 6, null);
        this.f441836e = new z2(config);
        kotlinx.coroutines.b0 b0VarA = kotlinx.coroutines.u2.a(null, 1, null);
        this.f441837f = b0VarA;
        this.f441838g = l4.a(new y(b0VarA, new p2(this, null), null));
    }

    public static final void a(y2 y2Var, kotlinx.coroutines.x0 x0Var) {
        if (y2Var.f441841j.f441559f != Integer.MIN_VALUE) {
            kotlinx.coroutines.l.d(x0Var, null, null, new v2(y2Var, null), 3, null);
        }
        kotlinx.coroutines.l.d(x0Var, null, null, new w2(y2Var, null), 3, null);
        kotlinx.coroutines.l.d(x0Var, null, null, new x2(y2Var, null), 3, null);
    }

    public final Object b(kotlinx.coroutines.flow.j simpleTransformLatest, a1 a1Var, Continuation continuation) {
        c2 c2Var = new c2(null, this, a1Var);
        Object obj = s0.f441747a;
        kotlin.jvm.internal.o.g(simpleTransformLatest, "$this$simpleTransformLatest");
        kotlinx.coroutines.flow.j simpleRunningReduce = l4.a(new r0(simpleTransformLatest, c2Var, null));
        d2 d2Var = new d2(a1Var, null);
        kotlin.jvm.internal.o.g(simpleRunningReduce, "$this$simpleRunningReduce");
        Object objA = kotlinx.coroutines.flow.l.c(new kotlinx.coroutines.flow.l2(new m0(simpleRunningReduce, d2Var, null)), -1, null, 2, null).a(new y1(this, a1Var), continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof z4.e2
            if (r0 == 0) goto L13
            r0 = r6
            z4.e2 r0 = (z4.e2) r0
            int r1 = r0.f441469e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441469e = r1
            goto L18
        L13:
            z4.e2 r0 = new z4.e2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f441468d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441469e
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r1 = r0.f441473i
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            java.lang.Object r2 = r0.f441472h
            z4.z2 r2 = (z4.z2) r2
            java.lang.Object r0 = r0.f441471g
            z4.y2 r0 = (z4.y2) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            z4.z2 r2 = r5.f441836e
            kotlinx.coroutines.sync.d r6 = r2.f441853a
            r0.f441471g = r5
            r0.f441472h = r2
            r0.f441473i = r6
            r0.f441469e = r4
            kotlinx.coroutines.sync.k r6 = (kotlinx.coroutines.sync.k) r6
            java.lang.Object r0 = r6.b(r3, r0)
            if (r0 != r1) goto L54
            return r1
        L54:
            r0 = r5
            r1 = r6
        L56:
            z4.c3 r6 = r2.f441854b     // Catch: java.lang.Throwable -> L64
            z4.z4 r0 = r0.f441833b     // Catch: java.lang.Throwable -> L64
            z4.c4 r6 = r6.a(r0)     // Catch: java.lang.Throwable -> L64
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            return r6
        L64:
            r6 = move-exception
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.y2.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x012d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0149 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x019b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01ac A[Catch: all -> 0x0213, TRY_ENTER, TryCatch #0 {all -> 0x0213, blocks: (B:186:0x019c, B:189:0x01ac, B:190:0x01b1, B:192:0x01b8), top: B:236:0x019c }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01b8 A[Catch: all -> 0x0213, TRY_LEAVE, TryCatch #0 {all -> 0x0213, blocks: (B:186:0x019c, B:189:0x01ac, B:190:0x01b1, B:192:0x01b8), top: B:236:0x019c }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x024f A[Catch: all -> 0x0273, TRY_LEAVE, TryCatch #1 {all -> 0x0273, blocks: (B:220:0x023e, B:222:0x024f), top: B:238:0x023e }] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v20, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [z4.b4] */
    /* JADX WARN: Type inference failed for: r2v35, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r2v45, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 672
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.y2.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:447:0x036c, code lost:
    
        r1.getClass();
        r0 = r14;
        r14 = r10;
        r10 = r15;
        r15 = r1;
        r17 = r12;
        r12 = r11;
        r11 = r17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x033c A[Catch: all -> 0x062c, TRY_LEAVE, TryCatch #6 {all -> 0x062c, blocks: (B:305:0x0329, B:307:0x033c), top: B:443:0x0329 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x04be A[Catch: all -> 0x04f1, TryCatch #1 {all -> 0x04f1, blocks: (B:363:0x04ad, B:365:0x04be, B:370:0x04e3, B:253:0x0142), top: B:434:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0533 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x054d A[Catch: all -> 0x0622, TRY_LEAVE, TryCatch #3 {all -> 0x0622, blocks: (B:385:0x0541, B:387:0x054d), top: B:438:0x0541 }] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x05a4 A[Catch: all -> 0x061f, TryCatch #8 {all -> 0x061f, blocks: (B:394:0x0590, B:396:0x05a4, B:398:0x05ae, B:400:0x05b2, B:402:0x05b7, B:401:0x05b5, B:403:0x05ba), top: B:445:0x0590 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x05b2 A[Catch: all -> 0x061f, TryCatch #8 {all -> 0x061f, blocks: (B:394:0x0590, B:396:0x05a4, B:398:0x05ae, B:400:0x05b2, B:402:0x05b7, B:401:0x05b5, B:403:0x05ba), top: B:445:0x0590 }] */
    /* JADX WARN: Removed duplicated region for block: B:401:0x05b5 A[Catch: all -> 0x061f, TryCatch #8 {all -> 0x061f, blocks: (B:394:0x0590, B:396:0x05a4, B:398:0x05ae, B:400:0x05b2, B:402:0x05b7, B:401:0x05b5, B:403:0x05ba), top: B:445:0x0590 }] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x05e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0611  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0635 A[Catch: all -> 0x063b, TRY_ENTER, TryCatch #5 {all -> 0x063b, blocks: (B:274:0x026c, B:281:0x027c, B:283:0x0287, B:286:0x0295, B:288:0x029b, B:290:0x02b1, B:291:0x02b6, B:293:0x02c1, B:295:0x02c7, B:298:0x02dd, B:425:0x0635, B:426:0x063a), top: B:442:0x026c }] */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(z4.a1 r20, z4.t0 r21, kotlin.coroutines.Continuation r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.y2.e(z4.a1, z4.t0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final x3 f(a1 loadType, Object obj) {
        a1 a1Var = a1.REFRESH;
        h3 h3Var = this.f441841j;
        int i16 = loadType == a1Var ? h3Var.f441557d : h3Var.f441554a;
        boolean z16 = h3Var.f441556c;
        kotlin.jvm.internal.o.g(loadType, "loadType");
        int iOrdinal = loadType.ordinal();
        if (iOrdinal == 0) {
            return new w3(obj, i16, z16);
        }
        if (iOrdinal == 1) {
            if (obj != null) {
                return new v3(obj, i16, z16);
            }
            throw new IllegalArgumentException("key cannot be null for prepend".toString());
        }
        if (iOrdinal != 2) {
            throw new oh5.j();
        }
        if (obj != null) {
            return new u3(obj, i16, z16);
        }
        throw new IllegalArgumentException("key cannot be null for append".toString());
    }

    public final Object g(c3 c3Var, a1 loadType, int i16, int i17) {
        int i18;
        c3Var.getClass();
        kotlin.jvm.internal.o.g(loadType, "loadType");
        int iOrdinal = loadType.ordinal();
        if (iOrdinal == 0) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (iOrdinal == 1) {
            i18 = c3Var.f441436f;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            i18 = c3Var.f441437g;
        }
        if (i16 != i18 || (c3Var.f441441k.b(loadType) instanceof v0) || i17 >= this.f441841j.f441555b) {
            return null;
        }
        a1 a1Var = a1.PREPEND;
        List list = c3Var.f441432b;
        return loadType == a1Var ? ((z3) ph5.n0.V(list)).f441856b : ((z3) ph5.n0.g0(list)).f441857c;
    }

    public final Object h(a1 a1Var, b5 b5Var, Continuation continuation) throws Throwable {
        if (a1Var.ordinal() != 0) {
            if (!(b5Var != null)) {
                throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint".toString());
            }
            ((kotlinx.coroutines.flow.p2) this.f441832a).e(b5Var);
        } else {
            Object objD = d(continuation);
            if (objD == uh5.a.f373049d) {
                return objD;
            }
        }
        return oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(z4.c3 r6, z4.a1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof z4.q2
            if (r0 == 0) goto L13
            r0 = r8
            z4.q2 r0 = (z4.q2) r0
            int r1 = r0.f441711e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441711e = r1
            goto L18
        L13:
            z4.q2 r0 = new z4.q2
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f441710d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441711e
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4d
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            z4.w0 r8 = z4.w0.f441797b
            boolean r6 = r6.f(r7, r8)
            if (r6 == 0) goto L4d
            zk5.w r6 = r5.f441835d
            z4.k1 r2 = new z4.k1
            r4 = 0
            r2.<init>(r7, r4, r8)
            r0.f441711e = r3
            zk5.o r6 = (zk5.o) r6
            java.lang.Object r6 = r6.p(r2, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.y2.i(z4.c3, z4.a1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
