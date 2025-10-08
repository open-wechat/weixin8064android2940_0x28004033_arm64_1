package z75;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f442623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a85.v f442624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar, a85.v vVar, Continuation continuation) {
        super(2, continuation);
        this.f442623d = sVar;
        this.f442624e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f442623d, this.f442624e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r13)
            z75.s r13 = r12.f442623d
            int r0 = r13.f442655q
            oh5.f0 r1 = oh5.f0.f319900a
            r2 = 1
            if (r0 <= r2) goto Lf
            return r1
        Lf:
            rd4.a r0 = r13.f442648g
            if (r0 == 0) goto Ld9
            android.util.Size r0 = r0.f344464f
            if (r0 == 0) goto Ld9
            int r3 = r0.getWidth()
            int r4 = r0.getHeight()
            if (r3 >= r4) goto L22
            r3 = r4
        L22:
            a85.v r4 = r12.f442624e
            int r5 = r4.f1630a
            int r4 = r4.f1631b
            if (r5 >= r4) goto L2b
            r5 = r4
        L2b:
            if (r3 == r5) goto Ld9
            r4 = 640(0x280, float:8.97E-43)
            r6 = 1280(0x500, float:1.794E-42)
            if (r5 == r4) goto L3a
            if (r5 == r6) goto L81
            r4 = 1920(0x780, float:2.69E-42)
            if (r5 == r4) goto L82
            goto L81
        L3a:
            boolean r7 = nd4.b0.o()
            if (r7 == 0) goto L81
            z75.w r7 = r13.f442654p
            r8 = 0
            if (r7 == 0) goto L7e
            int r9 = nd4.b0.r()
            oh5.g r7 = r7.f442673c
            java.lang.Object r7 = r7.getValue()
            nd4.i r7 = (nd4.i) r7
            java.util.List r10 = r7.f310429l
            java.lang.Object r11 = ph5.n0.i0(r10)
            if (r11 == 0) goto L66
            java.lang.Object r7 = ph5.n0.g0(r10)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 <= r9) goto L7a
            goto L78
        L66:
            java.util.List r7 = r7.f310427j
            java.lang.Object r7 = ph5.n0.i0(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 == 0) goto L75
            int r7 = r7.intValue()
            goto L76
        L75:
            r7 = r8
        L76:
            if (r7 <= r9) goto L7a
        L78:
            r7 = r2
            goto L7b
        L7a:
            r7 = r8
        L7b:
            if (r7 != r2) goto L7e
            r8 = r2
        L7e:
            if (r8 == 0) goto L81
            goto L82
        L81:
            r4 = r6
        L82:
            int r6 = r0.getHeight()
            float r6 = (float) r6
            int r0 = r0.getWidth()
            float r0 = (float) r0
            float r6 = r6 / r0
            android.util.Size r0 = new android.util.Size
            float r7 = (float) r4
            float r7 = r7 * r6
            int r6 = (int) r7
            r0.<init>(r4, r6)
            rd4.a r4 = r13.f442648g
            r6 = 0
            if (r4 == 0) goto Lab
            int r7 = r0.getWidth()
            int r0 = r0.getHeight()
            boolean r0 = r4.g(r7, r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto Lac
        Lab:
            r0 = r6
        Lac:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.o.b(r0, r4)
            if (r0 == 0) goto Ld9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "current switch preview "
            r0.<init>(r4)
            r0.append(r3)
            java.lang.String r3 = " and "
            r0.append(r3)
            r0.append(r5)
            java.lang.String r3 = " failed"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "MicroMsg.ILinkVoIPCameraHelper"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r6)
            int r0 = r13.f442655q
            int r0 = r0 + r2
            r13.f442655q = r0
        Ld9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: z75.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
