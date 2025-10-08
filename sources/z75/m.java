package z75;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import u75.c4;

/* loaded from: classes13.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f442618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f442619e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f442620f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f442621g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i16, int i17, s sVar, Continuation continuation) {
        super(2, continuation);
        this.f442619e = i16;
        this.f442620f = i17;
        this.f442621g = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f442619e, this.f442620f, this.f442621g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f442618d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.ILinkVoIPCameraHelper", "onCameraPreviewApply: " + this.f442619e + ", " + this.f442620f, null);
            s sVar = this.f442621g;
            c4 c4Var = sVar.f442645d;
            int i17 = sVar.f442649h;
            int i18 = this.f442619e;
            int i19 = this.f442620f;
            rd4.a aVar2 = sVar.f442648g;
            int i26 = aVar2 != null ? aVar2.f344460b : 0;
            boolean z16 = aVar2 == null || aVar2.f344459a;
            this.f442618d = 1;
            if (c4Var.d(i17, i18, i19, i26, z16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
