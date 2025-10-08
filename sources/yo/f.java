package yo;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f437961d;

    /* renamed from: e, reason: collision with root package name */
    public int f437962e;

    /* renamed from: f, reason: collision with root package name */
    public int f437963f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f437964g;

    public f(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(continuation);
        fVar.f437964g = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x005a -> B:14:0x006b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0068 -> B:14:0x006b). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f437963f
            r2 = 0
            java.lang.String r3 = "MicroMsg.ImageDataManager"
            r4 = 4
            r5 = 1
            if (r1 == 0) goto L24
            if (r1 != r5) goto L1c
            int r1 = r10.f437962e
            java.lang.Object r6 = r10.f437961d
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r7 = r10.f437964g
            kotlinx.coroutines.flow.k r7 = (kotlinx.coroutines.flow.k) r7
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r10
            goto L6b
        L1c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L24:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.f437964g
            kotlinx.coroutines.flow.k r11 = (kotlinx.coroutines.flow.k) r11
            r1 = 0
            r7 = r11
            r11 = r10
        L2e:
            com.tencent.mm.storage.v7 r6 = com.tencent.mm.storage.v7.f183842a
            java.lang.String r8 = yo.o.f438024b
            java.util.ArrayList r6 = r6.f(r8, r4, r1)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "getAllOldDataByNormalReq >> emit list size: "
            r8.<init>(r9)
            int r9 = r6.size()
            r8.append(r9)
            java.lang.String r9 = ", offset: "
            r8.append(r9)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r2)
            int r1 = r1 + 4
            boolean r8 = r6.isEmpty()
            r8 = r8 ^ r5
            if (r8 == 0) goto L6b
            r11.f437964g = r7
            r11.f437961d = r6
            r11.f437962e = r1
            r11.f437963f = r5
            java.lang.Object r8 = r7.emit(r6, r11)
            if (r8 != r0) goto L6b
            return r0
        L6b:
            int r6 = r6.size()
            if (r6 >= r4) goto L2e
            java.lang.String r11 = "getAllOldDataByNormalReq >> emit all data"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r11, r2)
            long r0 = (long) r5
            fs4.l.f233253n = r0
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
