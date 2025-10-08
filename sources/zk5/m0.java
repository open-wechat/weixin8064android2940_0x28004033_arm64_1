package zk5;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class m0 extends k {
    @Override // zk5.k
    public void C(Object obj, e0 e0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlinx.coroutines.internal.v0 v0VarA = null;
        if (obj != null) {
            boolean z16 = obj instanceof ArrayList;
            di5.l lVar = this.f445979d;
            if (z16) {
                ArrayList arrayList = (ArrayList) obj;
                kotlinx.coroutines.internal.v0 v0VarA2 = null;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    w0 w0Var = (w0) arrayList.get(size);
                    if (w0Var instanceof m) {
                        v0VarA2 = lVar != null ? kotlinx.coroutines.internal.d0.a(lVar, ((m) w0Var).f445972g, v0VarA2) : null;
                    } else {
                        w0Var.x(e0Var);
                    }
                }
                v0VarA = v0VarA2;
            } else {
                w0 w0Var2 = (w0) obj;
                if (!(w0Var2 instanceof m)) {
                    w0Var2.x(e0Var);
                } else if (lVar != null) {
                    v0VarA = kotlinx.coroutines.internal.d0.a(lVar, ((m) w0Var2).f445972g, null);
                }
            }
        }
        if (v0VarA != null) {
            throw v0VarA;
        }
    }

    @Override // zk5.o
    public final boolean s() {
        return false;
    }

    @Override // zk5.o
    public final boolean t() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zk5.o
    public Object u(Object obj) {
        u0 u0Var;
        do {
            Object objU = super.u(obj);
            kotlinx.coroutines.internal.l0 l0Var = l.f445965b;
            if (objU == l0Var) {
                return l0Var;
            }
            if (objU != l.f445966c) {
                if (objU instanceof e0) {
                    return objU;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + objU).toString());
            }
            kotlinx.coroutines.internal.m mVar = this.f445980e;
            m mVar2 = new m(obj);
            while (true) {
                kotlinx.coroutines.internal.t tVarN = mVar.n();
                if (tVarN instanceof u0) {
                    u0Var = (u0) tVarN;
                    break;
                }
                if (tVarN.i(mVar2, mVar)) {
                    u0Var = null;
                    break;
                }
            }
            if (u0Var == null) {
                return l0Var;
            }
        } while (!(u0Var instanceof e0));
        return u0Var;
    }

    @Override // zk5.k
    public final boolean y() {
        return true;
    }

    @Override // zk5.k
    public final boolean z() {
        return true;
    }
}
