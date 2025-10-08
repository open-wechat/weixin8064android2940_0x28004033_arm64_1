package zd2;

import wq4.e70;

/* loaded from: classes3.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e70 f443744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(e70 e70Var) {
        super(1);
        this.f443744d = e70Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(kotlin.jvm.internal.o.b(((e70) obj).getString(0), this.f443744d.getString(0)));
    }
}
