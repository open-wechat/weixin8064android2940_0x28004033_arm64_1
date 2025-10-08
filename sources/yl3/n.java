package yl3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437688d;

    /* renamed from: e */
    public final /* synthetic */ vl3.g f437689e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(vl3.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f437689e = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f437689e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0081 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f437688d
            vl3.g r2 = r9.f437689e
            r3 = 0
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L1a
            if (r1 != r4) goto L12
            kotlin.ResultKt.throwOnFailure(r10)
            goto L82
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1a:
            kotlin.ResultKt.throwOnFailure(r10)
            yq4.n0 r10 = r2.f384325d
            boolean r1 = r10.f438788h
            if (r1 != 0) goto Laa
            int r1 = r10.f438787g
            if (r1 != 0) goto Laa
            int r1 = r10.f438784d
            r6 = 2
            if (r1 == r6) goto L2e
            goto Laa
        L2e:
            yq4.g r1 = r10.f438786f
            if (r1 != 0) goto L33
            return r5
        L33:
            cm3.k r7 = cm3.l.E
            cm3.i r1 = r7.e(r1, r10)
            r1.f25281f = r10
            java.lang.Class<pp2.f5> r10 = pp2.f5.class
            bv4.m r10 = bv4.n0.c(r10)
            pp2.f5 r10 = (pp2.f5) r10
            r10.getClass()
            b32.l r10 = b32.l.f11570a
            java.lang.String r7 = r1.f25286k
            java.lang.String r8 = r1.e()
            r10.e(r7, r5, r8)
            xl3.d r10 = xl3.d.f424706a
            r9.f437688d = r4
            yq4.n0 r7 = r1.f25281f
            if (r7 == 0) goto L5f
            int r8 = r7.f438784d
            if (r8 != r6) goto L5f
            r6 = r4
            goto L60
        L5f:
            r6 = r3
        L60:
            if (r6 == 0) goto L71
            com.tencent.mm.protocal.protobuf.FinderObject r6 = r1.f25279d
            if (r6 != 0) goto L7e
            java.lang.Object r10 = r10.b(r1, r9)
            if (r10 != r0) goto L6d
            goto L7f
        L6d:
            r1 = r10
            cm3.i r1 = (cm3.i) r1
            goto L7e
        L71:
            if (r7 == 0) goto L79
            int r10 = r7.f438784d
            if (r10 != r4) goto L79
            r10 = r4
            goto L7a
        L79:
            r10 = r3
        L7a:
            if (r10 == 0) goto L7d
            goto L7e
        L7d:
            r1 = r5
        L7e:
            r10 = r1
        L7f:
            if (r10 != r0) goto L82
            return r0
        L82:
            cm3.i r10 = (cm3.i) r10
            if (r10 == 0) goto La6
            com.tencent.mm.protocal.protobuf.FinderObject r10 = r10.f25279d
            if (r10 == 0) goto La6
            com.tencent.mm.protocal.protobuf.FinderObjectDesc r10 = r10.getObjectDesc()
            if (r10 == 0) goto La6
            java.util.LinkedList r10 = r10.getMedia()
            if (r10 == 0) goto La6
            java.lang.Object r10 = ph5.n0.X(r10)
            com.tencent.mm.protocal.protobuf.FinderMedia r10 = (com.tencent.mm.protocal.protobuf.FinderMedia) r10
            if (r10 == 0) goto La6
            int r10 = r10.getMediaType()
            r0 = 4
            if (r10 != r0) goto La6
            r3 = r4
        La6:
            if (r3 != 0) goto La9
            return r5
        La9:
            return r2
        Laa:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: yl3.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
