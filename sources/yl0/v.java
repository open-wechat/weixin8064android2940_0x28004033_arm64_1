package yl0;

import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class v extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f437610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f437611e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z zVar, Continuation continuation) {
        super(1, continuation);
        this.f437611e = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new v(this.f437611e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((v) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437610d;
        z zVar = this.f437611e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Size size = z.F;
            ql0.x xVar = zVar.f384194h;
            if (xVar != null) {
                this.f437610d = 1;
                if (xVar.i(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        Size size2 = z.F;
        ql0.x xVar2 = zVar.f384194h;
        if (xVar2 != null) {
            this.f437610d = 2;
            obj = xVar2.o(this);
            if (obj == aVar) {
                return aVar;
            }
        }
        return f0.f319900a;
    }
}
