package zk5;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes12.dex */
public final class a1 extends z0 {

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f445934i;

    public a1(Object obj, kotlinx.coroutines.q qVar, di5.l lVar) {
        super(obj, qVar);
        this.f445934i = lVar;
    }

    @Override // kotlinx.coroutines.internal.t
    public boolean q() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!super.q()) {
            return false;
        }
        z();
        return true;
    }

    @Override // zk5.w0
    public void z() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        th5.l lVar = ((kotlinx.coroutines.r) this.f446001h).f293222e;
        kotlinx.coroutines.internal.v0 v0VarA = kotlinx.coroutines.internal.d0.a(this.f445934i, this.f446000g, null);
        if (v0VarA != null) {
            kotlinx.coroutines.t0.a(lVar, v0VarA);
        }
    }
}
