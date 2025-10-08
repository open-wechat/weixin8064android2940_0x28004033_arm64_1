package zu;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.pigeon.brand_service.BSPOIInfo;
import di5.p;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r;
import kotlinx.coroutines.x0;
import oh5.f0;
import pp4.u;

/* loaded from: classes.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public Object f447453d;

    /* renamed from: e */
    public Object f447454e;

    /* renamed from: f */
    public Object f447455f;

    /* renamed from: g */
    public int f447456g;

    /* renamed from: h */
    public /* synthetic */ Object f447457h;

    /* renamed from: i */
    public final /* synthetic */ l f447458i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f447458i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f447458i, continuation);
        kVar.f447457h = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l lVar;
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f447456g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f447457h;
            l lVar2 = this.f447458i;
            try {
                Result.Companion companion = Result.INSTANCE;
                this.f447457h = lVar2;
                this.f447453d = x0Var;
                this.f447454e = this;
                this.f447455f = lVar2;
                this.f447456g = 1;
                r rVar = new r(uh5.f.b(this), 1);
                rVar.j();
                lVar2.getClass();
                h70.j jVar = (h70.j) n0.c(h70.j.class);
                Context context = a3.f181960a;
                ((g70.f) jVar).getClass();
                if (u.d(context, "android.permission.ACCESS_FINE_LOCATION", false)) {
                    lVar2.f447461c = new h(rVar, x0Var);
                    ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
                    ru0.p.d().j(lVar2.f447463e, true, false, false);
                    rVar.l(new j(lVar2));
                } else {
                    rVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("No Location Permission"))));
                }
                obj = rVar.i();
                if (obj == aVar) {
                    return aVar;
                }
                lVar = lVar2;
            } catch (Throwable th6) {
                th = th6;
                lVar = lVar2;
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th));
                lVar.f447460b = Result.m310boximpl(objM311constructorimpl);
                return f0.f319900a;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar = (l) this.f447455f;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th7) {
                th = th7;
                Result.Companion companion22 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th));
                lVar.f447460b = Result.m310boximpl(objM311constructorimpl);
                return f0.f319900a;
            }
        }
        objM311constructorimpl = Result.m311constructorimpl((BSPOIInfo) obj);
        lVar.f447460b = Result.m310boximpl(objM311constructorimpl);
        return f0.f319900a;
    }
}
