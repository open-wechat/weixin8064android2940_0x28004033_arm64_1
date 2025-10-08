package z74;

import b94.x2;
import com.tencent.unit_rc.BaseObject;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class r extends BaseObject implements x2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f442530d;

    public r(s sVar) {
        this.f442530d = sVar;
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
        s sVar = this.f442530d;
        b0 b0Var = sVar.f442539c;
        a84.c cVarO0 = b0Var != null ? b0Var.o0() : null;
        if (cVarO0 != null) {
            Iterator it = sVar.f442541e.iterator();
            while (it.hasNext()) {
                ((t) it.next()).t(cVarO0, j16, j18);
            }
        }
    }
}
