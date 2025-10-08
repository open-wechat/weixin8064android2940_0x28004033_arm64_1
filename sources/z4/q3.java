package z4;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes12.dex */
public abstract class q3 {

    /* renamed from: a */
    public f3 f441713a;

    /* renamed from: b */
    public y4 f441714b;

    /* renamed from: c */
    public final e1 f441715c;

    /* renamed from: d */
    public final CopyOnWriteArrayList f441716d;

    /* renamed from: e */
    public final u4 f441717e;

    /* renamed from: f */
    public volatile boolean f441718f;

    /* renamed from: g */
    public volatile int f441719g;

    /* renamed from: h */
    public final p3 f441720h;

    /* renamed from: i */
    public final kotlinx.coroutines.flow.i2 f441721i;

    /* renamed from: j */
    public final f0 f441722j;

    /* renamed from: k */
    public final kotlinx.coroutines.o0 f441723k;

    public q3(f0 differCallback, kotlinx.coroutines.o0 mainDispatcher) {
        kotlin.jvm.internal.o.g(differCallback, "differCallback");
        kotlin.jvm.internal.o.g(mainDispatcher, "mainDispatcher");
        this.f441722j = differCallback;
        this.f441723k = mainDispatcher;
        f3 f3Var = f3.f441493e;
        f3 f3Var2 = f3.f441493e;
        if (f3Var2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.PagePresenter<T>");
        }
        this.f441713a = f3Var2;
        e1 e1Var = new e1();
        this.f441715c = e1Var;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f441716d = copyOnWriteArrayList;
        this.f441717e = new u4(true);
        this.f441720h = new p3(this);
        this.f441721i = kotlinx.coroutines.flow.h3.a(e1Var.c());
        k3 k3Var = new k3(this);
        copyOnWriteArrayList.add(k3Var);
        k3Var.invoke(e1Var.c());
    }
}
