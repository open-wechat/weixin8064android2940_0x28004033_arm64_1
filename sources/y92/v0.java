package y92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f433201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f433202e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Context context, x0 x0Var) {
        super(0);
        this.f433201d = context;
        this.f433202e = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        x0 x0Var = this.f433202e;
        tb2.e eVarA = ((y62.n2) x0Var.f433217J).a();
        n92.c cVar = x0Var.K;
        if (cVar == null) {
            cVar = x0Var.R;
        }
        return new aa2.q0(this.f433201d, eVarA, cVar, new u0(x0Var));
    }
}
