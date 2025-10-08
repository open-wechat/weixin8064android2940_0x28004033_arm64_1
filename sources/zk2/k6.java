package zk2;

import android.content.Context;
import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.nc;
import wq4.zw1;

/* loaded from: classes.dex */
public final class k6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f445619d;

    /* renamed from: e, reason: collision with root package name */
    public Object f445620e;

    /* renamed from: f, reason: collision with root package name */
    public int f445621f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f445622g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f445623h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f445624i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f445625m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f445626n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f445627o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f445628p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(long j16, long j17, long j18, String str, int i16, boolean z16, com.tencent.mm.ipcinvoker.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f445622g = j16;
        this.f445623h = j17;
        this.f445624i = j18;
        this.f445625m = str;
        this.f445626n = i16;
        this.f445627o = z16;
        this.f445628p = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k6(this.f445622g, this.f445623h, this.f445624i, this.f445625m, this.f445626n, this.f445627o, this.f445628p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ipcinvoker.r rVar;
        tb2.e eVar;
        Object objCa;
        com.tencent.mm.ipcinvoker.r rVar2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f445621f;
        com.tencent.mm.ipcinvoker.r rVar3 = this.f445628p;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            nc ncVar = nc.f334681a;
            tb2.e eVar2 = nc.E;
            if (eVar2 == null) {
                rVar = rVar3;
                rVar.a(null);
                return oh5.f0.f319900a;
            }
            long j16 = this.f445622g;
            long j17 = this.f445623h;
            long j18 = this.f445624i;
            int i17 = this.f445626n;
            boolean z16 = this.f445627o;
            com.tencent.mm.feature.finder.live.z5 z5Var = (com.tencent.mm.feature.finder.live.z5) bv4.n0.c(com.tencent.mm.feature.finder.live.z5.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            String str = this.f445625m;
            kotlin.jvm.internal.o.d(str);
            this.f445619d = rVar3;
            this.f445620e = eVar2;
            this.f445621f = 1;
            eVar = eVar2;
            rVar = rVar3;
            objCa = z5Var.Ca(context, j16, j17, j18, str, i17, z16, false, this);
            if (objCa == aVar) {
                return aVar;
            }
            rVar2 = rVar;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tb2.e eVar3 = (tb2.e) this.f445620e;
            com.tencent.mm.ipcinvoker.r rVar4 = (com.tencent.mm.ipcinvoker.r) this.f445619d;
            ResultKt.throwOnFailure(obj);
            eVar = eVar3;
            rVar = rVar3;
            objCa = obj;
            rVar2 = rVar4;
        }
        zw1 zw1Var = (zw1) objCa;
        Bundle bundle = new Bundle();
        bundle.putByteArray("FinderProductAutoScrollRespKey", zw1Var != null ? zw1Var.toByteArray() : null);
        rVar2.a(bundle);
        if (eVar == null) {
            rVar.a(null);
        }
        return oh5.f0.f319900a;
    }
}
