package yl0;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f437555d;

    /* renamed from: e */
    public final /* synthetic */ z f437556e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(z zVar, Continuation continuation) {
        super(2, continuation);
        this.f437556e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f437556e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437555d;
        f0 f0Var = f0.f319900a;
        z zVar = this.f437556e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Size size = z.F;
            int i17 = zVar.f384201r;
            this.f437555d = 1;
            m2.j("MicroMsg.Camera.CameraXImpl", "bindCameraUseCases", null);
            Object objA = rl0.c.f346827a.a(new c(zVar, i17, true, null), this);
            if (objA != aVar) {
                objA = f0Var;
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
        zVar.e(zVar.f384200q);
        return f0Var;
    }
}
