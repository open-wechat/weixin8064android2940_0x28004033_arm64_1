package zd2;

/* loaded from: classes3.dex */
public abstract class e extends androidx.lifecycle.c1 implements c65.b {

    /* renamed from: d */
    public final tb2.e f443727d;

    /* renamed from: e */
    public final c65.c f443728e;

    public e(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f443727d = liveContext;
        this.f443728e = new c65.c();
    }

    public androidx.lifecycle.c1 business(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        tb2.e owner = this.f443727d;
        kotlin.jvm.internal.o.g(owner, "owner");
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(owner.getViewModel(), new tb2.a(owner)).a(bu5);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return c1VarA;
    }

    @Override // c65.b
    public void keep(c65.a target) {
        kotlin.jvm.internal.o.g(target, "target");
        this.f443728e.keep(target);
    }
}
