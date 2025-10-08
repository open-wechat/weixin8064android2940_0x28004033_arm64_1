package yj1;

/* loaded from: classes9.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f437174d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ht4.u0 f437175e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var, ht4.u0 u0Var) {
        super(0);
        this.f437174d = f0Var;
        this.f437175e = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f437175e.f264845d;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.conversation.storage.BizFansContact");
        f0 f0Var = this.f437174d;
        xj1.e eVar = (xj1.e) f0Var.f437199g.get(((xj1.a) obj).field_openid);
        int iA0 = ph5.n0.a0(f0Var.f437198f, eVar);
        if (eVar != null) {
            eVar.D0();
        }
        f0Var.notifyItemChanged(iA0);
        return oh5.f0.f319900a;
    }
}
