package zu;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.brand_service.BSPOIInfo;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f447440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f447441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f447442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f447443g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(l lVar, float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f447441e = lVar;
        this.f447442f = f16;
        this.f447443g = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f447441e, this.f447442f, this.f447443g, continuation);
        eVar.f447440d = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x0 x0Var = (x0) this.f447440d;
        l lVar = this.f447441e;
        float f16 = this.f447442f;
        float f17 = this.f447443g;
        try {
            Result.Companion companion = Result.INSTANCE;
            lVar.f447460b = Result.m310boximpl(Result.m311constructorimpl(new BSPOIInfo(new Double(f16), new Double(f17))));
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            l lVar2 = this.f447441e;
            m2.n("FlutterBSGetPoiHelper", thM314exceptionOrNullimpl, "", new Object[0]);
            lVar2.f447460b = Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(thM314exceptionOrNullimpl)));
        }
        l lVar3 = this.f447441e;
        synchronized (x0Var) {
            if (y0.h(x0Var)) {
                di5.l lVar4 = lVar3.f447461c;
                if (lVar4 != null) {
                    Result result = lVar3.f447460b;
                    lVar4.invoke(Result.m310boximpl(result != null ? result.getValue() : Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("No Location")))));
                }
                lVar3.f447461c = null;
            }
        }
        return f0.f319900a;
    }
}
