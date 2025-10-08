package yb3;

import bv4.n0;
import com.tencent.mm.protobuf.f;
import f60.v;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l44.a0;
import rg0.j1;
import wq4.gj4;
import wq4.hj4;
import xb3.h;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lyb3/c;", "Lxb3/b;", "Lwq4/gj4;", "Lwq4/hj4;", "", "cmdId", "<init>", "(Ljava/lang/String;)V", "plugin-newlife_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class c extends xb3.b<gj4, hj4> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String cmdId) {
        super(cmdId);
        o.g(cmdId, "cmdId");
    }

    @Override // xb3.b
    public h a(f fVar) {
        gj4 gj4Var = (gj4) fVar;
        hj4 hj4Var = new hj4();
        if (o.b(gj4Var != null ? gj4Var.getString(0) : null, "openDiscoverEntry")) {
            ((a0) n0.c(a0.class)).isTeenMode();
            Object objL = j1.u().d().l(274436, null);
            o.e(objL, "null cannot be cast to non-null type kotlin.String");
            cv0.c.f((String) objL);
            ((v) n0.c(v.class)).getClass();
            hj4Var.set(0, 0);
        } else {
            hj4Var.set(0, 0);
        }
        return new h(hj4Var, 0, null, 6, null);
    }
}
