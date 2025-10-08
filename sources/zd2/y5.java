package zd2;

import dz0.qa;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ri1;
import wq4.s52;

/* loaded from: classes3.dex */
public final class y5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f444350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c6 f444351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f444352f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(c6 c6Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f444351e = c6Var;
        this.f444352f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y5(this.f444351e, this.f444352f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.protobuf.g byteString;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f444350d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) bv4.n0.c(qa.class);
            c6 c6Var = this.f444351e;
            long j16 = ((x0) c6Var.business(x0.class)).f444313m;
            long j17 = ((x0) c6Var.business(x0.class)).f444317q.getLong(0);
            int i17 = this.f444352f;
            String str = ((v0) c6Var.business(v0.class)).f444185n;
            this.f444350d = 1;
            ((f12.a1) qaVar).getClass();
            obj = uk2.i3.f373753a.v(j16, j17, i17, str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        s52 s52Var = (s52) obj;
        ri1 ri1Var = new ri1();
        byte[] bArrG = (s52Var == null || (byteString = s52Var.getByteString(1)) == null) ? null : byteString.g();
        if (bArrG != null) {
            try {
                ri1Var.parseFrom(bArrG);
                return ri1Var;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        return null;
    }
}
