package yt4;

/* loaded from: classes8.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f439688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(l0 l0Var) {
        super(1);
        this.f439688d = l0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l0 l0Var = this.f439688d;
        if (l0Var != null) {
            l0Var.onOp(Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}
