package y92;

import android.content.Context;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f433169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f433170e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(Context context, x0 x0Var) {
        super(0);
        this.f433169d = context;
        this.f433170e = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new g(this.f433169d, new q0(this.f433170e));
    }
}
