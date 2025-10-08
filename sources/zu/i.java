package zu;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f447451d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f447451d = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f447451d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ru0.p pVarD;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            if (((o20.g) n0.c(o20.g.class)) != null && (pVarD = ru0.p.d()) != null) {
                pVarD.k(this.f447451d.f447463e);
            }
        } catch (Exception e16) {
            m2.e("FlutterBSGetPoiHelper", "stop locationGeo failed: " + e16.getMessage(), null);
        }
        return f0.f319900a;
    }
}
