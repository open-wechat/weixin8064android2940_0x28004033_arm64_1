package zk2;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.zw1;

/* loaded from: classes.dex */
public final class n6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f445688d;

    /* renamed from: e */
    public final /* synthetic */ p6 f445689e;

    /* renamed from: f */
    public final /* synthetic */ String f445690f;

    /* renamed from: g */
    public final /* synthetic */ Context f445691g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f445692h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(p6 p6Var, String str, Context context, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f445689e = p6Var;
        this.f445690f = str;
        this.f445691g = context;
        this.f445692h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n6(this.f445689e, this.f445690f, this.f445691g, this.f445692h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445688d;
        p6 p6Var = this.f445689e;
        String str = this.f445690f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f445688d = 1;
            obj = p6.e(p6Var, str, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        lf0.g gVar = new lf0.g(str);
        r2 r2Var = new r2(this.f445691g, gVar.optLong("productId"), gVar.optInt("reqScene"), new m6(p6Var, str, null));
        r2Var.f((zw1) obj);
        this.f445692h.invoke(r2Var.d());
        return oh5.f0.f319900a;
    }
}
