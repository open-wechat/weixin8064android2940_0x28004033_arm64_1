package yd2;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f434950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f434951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f434952f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.g f434953g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f434954h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f434955i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f434956m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, boolean z16, com.tencent.mm.protobuf.g gVar, List list, List list2, List list3, Continuation continuation) {
        super(2, continuation);
        this.f434951e = sVar;
        this.f434952f = z16;
        this.f434953g = gVar;
        this.f434954h = list;
        this.f434955i = list2;
        this.f434956m = list3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f434951e, this.f434952f, this.f434953g, this.f434954h, this.f434955i, this.f434956m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f434950d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            q qVar = new q(this.f434951e, this.f434952f, this.f434953g, this.f434954h, this.f434955i, this.f434956m, null);
            this.f434950d = 1;
            if (kotlinx.coroutines.l.g(f3Var, qVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
