package z4;

/* loaded from: classes12.dex */
public final class e0 {

    /* renamed from: a */
    public final kotlinx.coroutines.flow.i2 f441461a;

    /* renamed from: b */
    public final kotlinx.coroutines.flow.j f441462b;

    public e0(Object obj, int i16, kotlin.jvm.internal.i iVar) {
        kotlinx.coroutines.flow.i2 i2VarA = kotlinx.coroutines.flow.h3.a(new oh5.l(Integer.MIN_VALUE, (i16 & 1) != 0 ? null : obj));
        this.f441461a = i2VarA;
        this.f441462b = new d0(i2VarA);
    }

    public final void a(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlinx.coroutines.flow.i2 i2Var = this.f441461a;
        ((kotlinx.coroutines.flow.g3) i2Var).i(new oh5.l(Integer.valueOf(((Number) ((oh5.l) ((kotlinx.coroutines.flow.g3) i2Var).getValue()).f319907d).intValue() + 1), data));
    }
}
