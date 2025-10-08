package z73;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m implements w73.c {

    /* renamed from: a, reason: collision with root package name */
    public final th5.l f442377a;

    /* renamed from: b, reason: collision with root package name */
    public final b83.j f442378b;

    /* renamed from: c, reason: collision with root package name */
    public final f83.j f442379c;

    /* renamed from: d, reason: collision with root package name */
    public final List f442380d;

    /* renamed from: e, reason: collision with root package name */
    public final g83.a f442381e;

    /* renamed from: f, reason: collision with root package name */
    public final e83.d f442382f;

    /* renamed from: g, reason: collision with root package name */
    public final c83.d f442383g;

    /* renamed from: h, reason: collision with root package name */
    public final d83.a f442384h;

    public m(th5.l glCoroutineContext, b83.j renderTargetHolder, f83.j textureManager) {
        kotlin.jvm.internal.o.g(glCoroutineContext, "glCoroutineContext");
        kotlin.jvm.internal.o.g(renderTargetHolder, "renderTargetHolder");
        kotlin.jvm.internal.o.g(textureManager, "textureManager");
        this.f442377a = glCoroutineContext;
        this.f442378b = renderTargetHolder;
        this.f442379c = textureManager;
        ArrayList arrayList = new ArrayList();
        this.f442380d = arrayList;
        g83.a aVar = new g83.a();
        arrayList.add(aVar);
        this.f442381e = aVar;
        e83.d dVar = new e83.d();
        arrayList.add(dVar);
        this.f442382f = dVar;
        c83.d dVar2 = new c83.d();
        arrayList.add(dVar2);
        this.f442383g = dVar2;
        d83.a aVar2 = new d83.a();
        arrayList.add(aVar2);
        this.f442384h = aVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w73.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof z73.j
            if (r0 == 0) goto L13
            r0 = r8
            z73.j r0 = (z73.j) r0
            int r1 = r0.f442369g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f442369g = r1
            goto L18
        L13:
            z73.j r0 = new z73.j
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f442367e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442369g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r2 = r0.f442366d
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            java.lang.Object r2 = r0.f442366d
            z73.m r2 = (z73.m) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 0
            java.lang.String r2 = "MicroMsg.MTR.GLDispatchMTRTask"
            java.lang.String r6 = "init: "
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r8)
            r0.f442366d = r7
            r0.f442369g = r5
            if (r3 != r1) goto L52
            return r1
        L52:
            r2 = r7
        L53:
            java.util.List r8 = r2.f442380d
            java.util.Iterator r8 = r8.iterator()
            r2 = r8
        L5a:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L71
            java.lang.Object r8 = r2.next()
            w73.c r8 = (w73.c) r8
            r0.f442366d = r2
            r0.f442369g = r4
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L5a
            return r1
        L71:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: z73.m.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w73.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof z73.k
            if (r0 == 0) goto L13
            r0 = r8
            z73.k r0 = (z73.k) r0
            int r1 = r0.f442373g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f442373g = r1
            goto L18
        L13:
            z73.k r0 = new z73.k
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f442371e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f442373g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r2 = r0.f442370d
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            java.lang.Object r2 = r0.f442370d
            z73.m r2 = (z73.m) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 0
            java.lang.String r2 = "MicroMsg.MTR.GLDispatchMTRTask"
            java.lang.String r6 = "release: "
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r8)
            r0.f442370d = r7
            r0.f442373g = r5
            if (r3 != r1) goto L52
            return r1
        L52:
            r2 = r7
        L53:
            java.util.List r8 = r2.f442380d
            java.util.Iterator r8 = r8.iterator()
            r2 = r8
        L5a:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L71
            java.lang.Object r8 = r2.next()
            w73.c r8 = (w73.c) r8
            r0.f442370d = r2
            r0.f442373g = r4
            java.lang.Object r8 = r8.b(r0)
            if (r8 != r1) goto L5a
            return r1
        L71:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: z73.m.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011d A[PHI: r10
  0x011d: PHI (r10v9 z73.r) = (r10v0 z73.r), (r10v12 z73.r) binds: [B:27:0x00b7, B:47:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0210  */
    @Override // w73.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(z73.r r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z73.m.c(z73.r, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object e(String key, di5.p pVar, Continuation continuation) {
        b83.c cVar;
        b83.j jVar = this.f442378b;
        synchronized (jVar) {
            kotlin.jvm.internal.o.g(key, "key");
            cVar = (b83.c) jVar.f13059e.get(key);
        }
        if (cVar == null) {
            return null;
        }
        a83.l lVar = a83.m.f1590e;
        return kotlinx.coroutines.l.g(this.f442377a.plus(new a83.m(new a83.i(cVar))), new l(pVar, cVar, null), continuation);
    }
}
