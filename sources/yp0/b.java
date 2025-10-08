package yp0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import lo0.k;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f438274d;

    /* renamed from: e, reason: collision with root package name */
    public int f438275e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f438276f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f438277g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f438276f = hVar;
        this.f438277g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f438276f, this.f438277g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        h hVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f438275e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vp0.b bVar = vp0.b.f385288e;
            h hVar2 = this.f438276f;
            this.f438274d = hVar2;
            this.f438275e = 1;
            obj = h.a(hVar2, bVar, this.f438277g, this);
            if (obj == aVar) {
                return aVar;
            }
            hVar = hVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (h) this.f438274d;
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
