package zz1;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vz1.r1;

/* loaded from: classes13.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f448418d;

    /* renamed from: e, reason: collision with root package name */
    public int f448419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f448420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f448421g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f448422h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var, List list, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f448420f = a0Var;
        this.f448421g = list;
        this.f448422h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f448420f, this.f448421g, this.f448422h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f448419e;
        int i17 = 1;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r1.m(8);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f448418d = jCurrentTimeMillis;
            this.f448419e = 1;
            obj = this.f448420f.N3(this.f448421g, this);
            if (obj == aVar) {
                return aVar;
            }
            j16 = jCurrentTimeMillis;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f448418d;
            ResultKt.throwOnFailure(obj);
        }
        h hVar = (h) obj;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j16;
        int i18 = hVar.f448348c;
        int i19 = hVar.f448349d;
        if (i18 == 0 && i19 == 0) {
            i17 = 0;
        }
        int i26 = i17;
        if (i26 != 0) {
            r1.j(0, i26, i18, i19, jCurrentTimeMillis2, false);
        } else {
            r1.k(0, 0, hVar.f448347b, hVar.f448346a, jCurrentTimeMillis2, 0, false);
        }
        r1.c();
        this.f448422h.invoke();
        return f0.f319900a;
    }
}
