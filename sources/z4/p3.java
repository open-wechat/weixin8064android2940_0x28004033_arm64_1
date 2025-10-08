package z4;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class p3 implements d3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q3 f441692a;

    public p3(q3 q3Var) {
        this.f441692a = q3Var;
    }

    public void a(int i16, int i17) {
        androidx.paging.compose.c cVar = (androidx.paging.compose.c) this.f441692a.f441722j;
        if (i17 > 0) {
            androidx.paging.compose.e.a(cVar.f7389a);
        } else {
            cVar.getClass();
        }
    }

    public void b(int i16, int i17) {
        androidx.paging.compose.c cVar = (androidx.paging.compose.c) this.f441692a.f441722j;
        if (i17 > 0) {
            androidx.paging.compose.e.a(cVar.f7389a);
        } else {
            cVar.getClass();
        }
    }

    public void c(int i16, int i17) {
        androidx.paging.compose.c cVar = (androidx.paging.compose.c) this.f441692a.f441722j;
        if (i17 > 0) {
            androidx.paging.compose.e.a(cVar.f7389a);
        } else {
            cVar.getClass();
        }
    }

    public void d(a1 loadType, boolean z16, y0 loadState) {
        kotlin.jvm.internal.o.g(loadType, "loadType");
        kotlin.jvm.internal.o.g(loadState, "loadState");
        q3 q3Var = this.f441692a;
        e1 e1Var = q3Var.f441715c;
        e1Var.getClass();
        z0 z0Var = z16 ? e1Var.f441467e : e1Var.f441466d;
        if (kotlin.jvm.internal.o.b(z0Var != null ? z0Var.b(loadType) : null, loadState)) {
            return;
        }
        q3Var.f441715c.b(loadType, z16, loadState);
        a0 a0VarC = q3Var.f441715c.c();
        Iterator it = q3Var.f441716d.iterator();
        while (it.hasNext()) {
            ((di5.l) it.next()).invoke(a0VarC);
        }
    }
}
