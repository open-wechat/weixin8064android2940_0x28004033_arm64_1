package zk2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o0 f445538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(o0 o0Var) {
        super(0);
        this.f445538d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return new g0(new WeakReference(this.f445538d));
    }
}
