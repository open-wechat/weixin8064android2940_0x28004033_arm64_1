package zl3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f446167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vl3.g f446168e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m mVar, vl3.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f446167d = mVar;
        this.f446168e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f446167d, this.f446168e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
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
            zl3.m r11 = r10.f446167d
            com.tencent.mm.view.refreshLayout.WxRefreshLayout r0 = r11.B3()
            r1 = 1
            r0.f(r1)
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r0 = r11.f446184g
            r2 = 0
            if (r0 == 0) goto L1f
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L1f
            int r0 = r0.size()
            goto L20
        L1f:
            r0 = r2
        L20:
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r3 = r11.f446184g
            vl3.g r4 = r10.f446168e
            if (r3 == 0) goto L59
            java.util.List r3 = r3.getData()
            if (r3 == 0) goto L59
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L34
        L32:
            r3 = r1
            goto L56
        L34:
            java.util.Iterator r3 = r3.iterator()
        L38:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L32
            java.lang.Object r5 = r3.next()
            vl3.f r5 = (vl3.f) r5
            long r6 = r4.getItemId()
            long r8 = r5.getItemId()
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 != 0) goto L52
            r5 = r1
            goto L53
        L52:
            r5 = r2
        L53:
            if (r5 == 0) goto L38
            r3 = r2
        L56:
            if (r3 != r1) goto L59
            goto L5a
        L59:
            r1 = r2
        L5a:
            if (r1 == 0) goto L69
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r1 = r11.f446184g
            if (r1 == 0) goto L69
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L69
            r1.add(r4)
        L69:
            com.tencent.mm.view.recyclerview.WxRecyclerAdapter r11 = r11.f446184g
            if (r11 == 0) goto L70
            r11.notifyItemInserted(r0)
        L70:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: zl3.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
