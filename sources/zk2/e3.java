package zk2;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class e3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f445484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f445485e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f445486f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f445487g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(m3 m3Var, qd2.m0 m0Var, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f445485e = m3Var;
        this.f445486f = m0Var;
        this.f445487g = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e3(this.f445485e, this.f445486f, this.f445487g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0091 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x008f -> B:12:0x0026). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f445484d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r9)
            goto L25
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L18:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            goto L70
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            zk2.m3 r9 = r8.f445485e
            r1 = 0
            r9.E = r1
        L25:
            r9 = r8
        L26:
            zk2.m3 r1 = r9.f445485e
            int r4 = r1.E
            qd2.m0 r5 = r9.f445486f
            zk2.m3.b(r1, r5, r4)
            r9.f445484d = r3
            r1.getClass()
            kotlinx.coroutines.r r4 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r5 = uh5.f.b(r9)
            r4.<init>(r5, r3)
            r4.j()
            us4.n r5 = new us4.n
            r5.<init>(r4)
            float[] r6 = new float[r2]
            r6 = {x0092: FILL_ARRAY_DATA , data: [1058642330, 1065353216} // fill-array
            android.widget.LinearLayout r1 = r1.f445675z
            java.lang.String r7 = "alpha"
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r1, r7, r6)
            zk2.v2 r6 = new zk2.v2
            r6.<init>(r5)
            r1.addListener(r6)
            r5 = 200(0xc8, double:9.9E-322)
            r1.setDuration(r5)
            r1.start()
            java.lang.Object r1 = r4.i()
            uh5.a r4 = uh5.a.f373049d
            if (r1 != r4) goto L6b
            goto L6d
        L6b:
            oh5.f0 r1 = oh5.f0.f319900a
        L6d:
            if (r1 != r0) goto L70
            return r0
        L70:
            zk2.m3 r1 = r9.f445485e
            int r4 = r1.E
            int r4 = r4 + r3
            java.util.LinkedList r5 = r9.f445487g
            int r5 = r5.size()
            int r4 = r4 % r5
            r1.E = r4
            qd2.m0 r1 = r9.f445486f
            wq4.cu2 r1 = r1.f335606v
            r4 = 56
            int r1 = r1.getInteger(r4)
            long r4 = (long) r1
            r9.f445484d = r2
            java.lang.Object r1 = kotlinx.coroutines.j1.b(r4, r9)
            if (r1 != r0) goto L26
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.e3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
