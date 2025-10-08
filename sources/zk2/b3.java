package zk2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f445411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m3 f445412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f445413f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.k0 f445414g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(Context context, m3 m3Var, tb2.e eVar, qd2.k0 k0Var) {
        super(1);
        this.f445411d = context;
        this.f445412e = m3Var;
        this.f445413f = eVar;
        this.f445414g = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ah0.v.V(new a3(this.f445411d, ((Boolean) obj).booleanValue(), this.f445412e, this.f445413f, this.f445414g));
        return oh5.f0.f319900a;
    }
}
