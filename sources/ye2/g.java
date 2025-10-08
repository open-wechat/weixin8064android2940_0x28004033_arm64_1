package ye2;

import sf2.j5;

/* loaded from: classes2.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f435139d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(kotlin.jvm.internal.g0 g0Var) {
        super(1);
        this.f435139d = g0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j5 it = (j5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.getItemId() == this.f435139d.f292780d);
    }
}
