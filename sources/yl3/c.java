package yl3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes9.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437660d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f437661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vl3.a f437662f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f437663g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(vl3.a aVar, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f437662f = aVar;
        this.f437663g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f437662f, this.f437663g, continuation);
        cVar.f437661e = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437660d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.k kVar = (kotlinx.coroutines.flow.k) this.f437661e;
            StringBuilder sb6 = new StringBuilder("bindDataSource, requestExclusive is ");
            vl3.a aVar2 = this.f437662f;
            sb6.append(aVar2.f384297d.f438760g);
            m2.j("MicroMsg.ExclusiveRemoteDataSource", sb6.toString(), null);
            b bVar = new b(aVar2, kVar, this.f437663g, null);
            this.f437660d = 1;
            if (y3.b(2000L, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
