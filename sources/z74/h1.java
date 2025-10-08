package z74;

import b94.x2;
import com.tencent.unit_rc.BaseObject;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class h1 extends BaseObject implements x2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f442464d;

    public h1(i1 i1Var) {
        this.f442464d = i1Var;
    }

    @Override // b94.x2
    public void Q(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // b94.x2
    public void e(byte[] context, int i16, byte[] msg) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // b94.x2
    public void m(long j16, long j17, long j18) {
        i1 i1Var = this.f442464d;
        b0 b0Var = i1Var.f442471d;
        a84.c cVarO0 = b0Var != null ? b0Var.o0() : null;
        if (cVarO0 != null) {
            Iterator it = i1Var.f442473f.iterator();
            while (it.hasNext()) {
                ((t) it.next()).t(cVarO0, j16, j18);
            }
        }
    }
}
