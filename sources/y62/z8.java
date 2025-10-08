package y62;

import kotlin.coroutines.Continuation;
import wq4.s32;

/* loaded from: classes3.dex */
public final class z8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f432310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s32 f432311e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(b9 b9Var, s32 s32Var, Continuation continuation) {
        super(2, continuation);
        this.f432310d = b9Var;
        this.f432311e = s32Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z8(this.f432310d, this.f432311e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z8 z8Var = (z8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r11)
            y62.b9 r11 = r10.f432310d
            r11.getClass()
            wq4.s32 r0 = r10.f432311e
            r1 = 0
            com.tencent.mm.protobuf.f r2 = r0.getCustom(r1)
            wq4.j91 r2 = (wq4.j91) r2
            r3 = 0
            if (r2 != 0) goto L20
            r11.R3(r1, r3)
            r11.f430284n = r3
            r11.T3()
            goto Lae
        L20:
            wq4.j91 r2 = r11.f430284n
            com.tencent.mm.protobuf.f r4 = r0.getCustom(r1)
            wq4.j91 r4 = (wq4.j91) r4
            r5 = 1
            if (r2 != 0) goto L2e
            if (r4 != 0) goto L2e
            goto L56
        L2e:
            if (r2 == 0) goto L58
            if (r4 != 0) goto L33
            goto L58
        L33:
            java.lang.String r6 = r2.getString(r1)
            java.lang.String r7 = ""
            if (r6 != 0) goto L3c
            r6 = r7
        L3c:
            java.lang.String r8 = r4.getString(r1)
            if (r8 != 0) goto L43
            goto L44
        L43:
            r7 = r8
        L44:
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            if (r6 == 0) goto L58
            long r6 = r2.getLong(r5)
            long r8 = r4.getLong(r5)
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 != 0) goto L58
        L56:
            r2 = r5
            goto L59
        L58:
            r2 = r1
        L59:
            if (r2 != 0) goto Lae
            com.tencent.mm.protobuf.f r2 = r0.getCustom(r1)
            wq4.j91 r2 = (wq4.j91) r2
            kotlin.jvm.internal.o.d(r2)
            wq4.j91 r4 = r11.f430284n
            if (r4 != 0) goto L69
            goto L86
        L69:
            r6 = 2
            java.lang.String r4 = r4.getString(r6)
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r7 = 2131762999(0x7f101f37, float:1.915709E38)
            java.lang.String r6 = r6.getString(r7)
            boolean r4 = kotlin.jvm.internal.o.b(r4, r6)
            if (r4 == 0) goto L86
            r4 = 7
            int r2 = r2.getInteger(r4)
            if (r2 != 0) goto L86
            r2 = r5
            goto L87
        L86:
            r2 = r1
        L87:
            if (r2 == 0) goto L8a
            goto Lae
        L8a:
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            wq4.j91 r0 = (wq4.j91) r0
            r11.f430284n = r0
            if (r0 == 0) goto L9c
            r2 = 6
            boolean r0 = r0.getBoolean(r2)
            if (r0 != r5) goto L9c
            goto L9d
        L9c:
            r5 = r1
        L9d:
            if (r5 != 0) goto La6
            r11.R3(r1, r3)
            r11.T3()
            goto Lae
        La6:
            y62.q8 r0 = new y62.q8
            r0.<init>(r11)
            r11.R3(r1, r0)
        Lae:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.z8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
