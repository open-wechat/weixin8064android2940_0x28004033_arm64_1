package yp0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import lo0.k;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public Object f438283d;

    /* renamed from: e */
    public int f438284e;

    /* renamed from: f */
    public final /* synthetic */ h f438285f;

    /* renamed from: g */
    public final /* synthetic */ String f438286g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f438285f = hVar;
        this.f438286g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f438285f, this.f438286g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438284e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vp0.b bVar = vp0.b.f385289f;
            h hVar2 = this.f438285f;
            this.f438283d = hVar2;
            this.f438284e = 1;
            obj = h.a(hVar2, bVar, this.f438286g, this);
            if (obj == aVar) {
                return aVar;
            }
            hVar = hVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (h) this.f438283d;
            ResultKt.throwOnFailure(obj);
        }
        k kVar = (k) obj;
        hVar.getClass();
        int i17 = kVar.f298892a;
        vp0.b bVar2 = vp0.b.f385288e;
        lo0.h hVar3 = kVar.f298893b;
        if (i17 == 3) {
            hVar.f438293c.setValue(hVar3);
        } else if (i17 == 2) {
            hVar.f438294d.setValue(hVar3);
        }
        return f0.f319900a;
    }
}
