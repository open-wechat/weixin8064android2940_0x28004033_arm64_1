package yo;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f437970d;

    /* renamed from: e, reason: collision with root package name */
    public Object f437971e;

    /* renamed from: f, reason: collision with root package name */
    public int f437972f;

    /* renamed from: g, reason: collision with root package name */
    public int f437973g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f437974h;

    public g(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(continuation);
        gVar.f437974h = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0089  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0065 -> B:16:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x007d -> B:15:0x0080). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f437973g
            r2 = 0
            java.lang.String r3 = "MicroMsg.ImageDataManager"
            com.tencent.mm.storage.v7 r4 = com.tencent.mm.storage.v7.f183842a
            r5 = 4
            r6 = 1
            if (r1 == 0) goto L2a
            if (r1 != r6) goto L22
            int r1 = r13.f437972f
            java.lang.Object r7 = r13.f437971e
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.lang.Object r8 = r13.f437970d
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.lang.Object r9 = r13.f437974h
            kotlinx.coroutines.flow.k r9 = (kotlinx.coroutines.flow.k) r9
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r13
            goto L80
        L22:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L2a:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f437974h
            kotlinx.coroutines.flow.k r14 = (kotlinx.coroutines.flow.k) r14
            java.lang.String r1 = yo.o.f438024b
            java.util.ArrayList r1 = r4.g(r1)
            r7 = 0
            r9 = r14
            r8 = r1
            r14 = r13
        L3b:
            java.lang.String r1 = yo.o.f438024b
            java.util.ArrayList r1 = r4.f(r1, r5, r7)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "getAllOldDataByPersonReq >> emit list size: "
            r10.<init>(r11)
            int r11 = r1.size()
            r10.append(r11)
            java.lang.String r11 = ", offset: "
            r10.append(r11)
            r10.append(r7)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r2)
            int r7 = r7 + 4
            boolean r10 = r1.isEmpty()
            r10 = r10 ^ r6
            if (r10 == 0) goto L83
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r8, r1)
            r14.f437974h = r9
            r14.f437970d = r8
            r14.f437971e = r1
            r14.f437972f = r7
            r14.f437973g = r6
            java.lang.Object r10 = r9.emit(r10, r14)
            if (r10 != r0) goto L7d
            return r0
        L7d:
            r12 = r7
            r7 = r1
            r1 = r12
        L80:
            r12 = r7
            r7 = r1
            r1 = r12
        L83:
            int r1 = r1.size()
            if (r1 >= r5) goto L3b
            java.lang.String r14 = "getAllOldDataByPersonReq >> emit all data"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r14, r2)
            long r0 = (long) r6
            fs4.l.f233253n = r0
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
