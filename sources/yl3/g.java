package yl3;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f437673d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f437674e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f437675f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f437676g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(List list, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f437675f = list;
        this.f437676g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g gVar = new g(this.f437675f, this.f437676g, continuation);
        gVar.f437674e = obj;
        return gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((kotlinx.coroutines.flow.k) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f437673d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f fVar = new f(this.f437675f, (kotlinx.coroutines.flow.k) this.f437674e, this.f437676g, new ArrayList(), null);
            this.f437673d = 1;
            if (y3.c(5000L, fVar, this) == aVar) {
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
