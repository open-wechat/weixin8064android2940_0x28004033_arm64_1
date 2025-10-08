package yl0;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437576d;

    /* renamed from: e */
    public final /* synthetic */ z f437577e;

    /* renamed from: f */
    public final /* synthetic */ int f437578f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(z zVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f437577e = zVar;
        this.f437578f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f437577e, this.f437578f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437576d;
        int i17 = this.f437578f;
        z zVar = this.f437577e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f437576d = 1;
            Size size = z.F;
            zVar.getClass();
            m2.j("MicroMsg.Camera.CameraXImpl", "bindCameraUseCases", null);
            Object objA = rl0.c.f346827a.a(new c(zVar, i17, false, null), this);
            if (objA != aVar) {
                objA = f0.f319900a;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Size size2 = z.F;
        zVar.f384201r = i17;
        return Boolean.TRUE;
    }
}
