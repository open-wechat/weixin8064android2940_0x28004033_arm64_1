package z4;

/* loaded from: classes12.dex */
public final class x1 {

    /* renamed from: a, reason: collision with root package name */
    public final e0 f441808a;

    /* renamed from: b, reason: collision with root package name */
    public final e0 f441809b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j f441810c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f441811d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f441812e;

    /* renamed from: f, reason: collision with root package name */
    public final h3 f441813f;

    public x1(di5.l pagingSourceFactory, Object obj, h3 config, e4 e4Var) {
        kotlin.jvm.internal.o.g(pagingSourceFactory, "pagingSourceFactory");
        kotlin.jvm.internal.o.g(config, "config");
        this.f441811d = pagingSourceFactory;
        this.f441812e = obj;
        this.f441813f = config;
        this.f441808a = new e0(null, 1, null);
        this.f441809b = new e0(null, 1, null);
        this.f441810c = l4.a(new t1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(z4.b4 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof z4.u1
            if (r0 == 0) goto L13
            r0 = r7
            z4.u1 r0 = (z4.u1) r0
            int r1 = r0.f441782e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f441782e = r1
            goto L18
        L13:
            z4.u1 r0 = new z4.u1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f441781d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f441782e
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f441785h
            z4.b4 r6 = (z4.b4) r6
            java.lang.Object r0 = r0.f441784g
            z4.x1 r0 = (z4.x1) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f441784g = r5
            r0.f441785h = r6
            r0.f441782e = r3
            di5.l r7 = r5.f441811d
            java.lang.Object r7 = r7.invoke(r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            r0 = r5
        L4a:
            z4.b4 r7 = (z4.b4) r7
            r1 = 0
            if (r7 == r6) goto L51
            r2 = r3
            goto L52
        L51:
            r2 = r1
        L52:
            if (r2 == 0) goto L8e
            z4.v1 r2 = new z4.v1
            r2.<init>(r0)
            r7.getClass()
            java.util.concurrent.CopyOnWriteArrayList r4 = r7.f441415a
            r4.add(r2)
            if (r6 == 0) goto L6d
            z4.w1 r2 = new z4.w1
            r2.<init>(r0)
            java.util.concurrent.CopyOnWriteArrayList r0 = r6.f441415a
            r0.remove(r2)
        L6d:
            if (r6 == 0) goto L8d
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.f441416b
            boolean r0 = r0.compareAndSet(r1, r3)
            if (r0 == 0) goto L8d
            java.util.concurrent.CopyOnWriteArrayList r6 = r6.f441415a
            java.util.Iterator r6 = r6.iterator()
        L7d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r6.next()
            di5.a r0 = (di5.a) r0
            r0.invoke()
            goto L7d
        L8d:
            return r7
        L8e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.x1.a(z4.b4, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
