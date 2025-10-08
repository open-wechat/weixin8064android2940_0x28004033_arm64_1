package z4;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class l {

    /* renamed from: a */
    public final i0 f441612a;

    /* renamed from: b */
    public final AtomicBoolean f441613b;

    /* renamed from: c */
    public final a5.z f441614c;

    /* renamed from: d */
    public final kotlinx.coroutines.flow.j f441615d;

    public l(kotlinx.coroutines.flow.j src, kotlinx.coroutines.x0 scope) {
        kotlin.jvm.internal.o.g(src, "src");
        kotlin.jvm.internal.o.g(scope, "scope");
        i0 i0Var = new i0();
        this.f441612a = i0Var;
        this.f441613b = new AtomicBoolean(false);
        this.f441614c = new a5.z(scope, 0, new kotlinx.coroutines.flow.l2(new j(this, src, null)), false, new k(i0Var), true, 8, null);
        this.f441615d = l4.a(new i(this, null));
    }
}
