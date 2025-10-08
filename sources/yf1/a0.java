package yf1;

import com.tencent.mm.vfs.r6;

/* loaded from: classes13.dex */
public final class a0 extends z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // yf1.z
    @dt4.a
    public ft4.b handleAvatarCheckExpired(ct4.z state, wf1.b action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        r6 r6Var = (r6) state.i("Common_TempFolder");
        String strK = state.k("Avatar_Username");
        int iOrdinal = action.f391546b.ordinal();
        String str = action.f391547c;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                return new ct4.v(null, 1, null);
            }
            String strO = new r6(r6Var, str).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            return new iu0.b(strK, strO);
        }
        String strO2 = new r6(r6Var, str).o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        ct4.z zVar = new ct4.z();
        zVar.l("Avatar_HdImgPath", strO2);
        return new ct4.a0(zVar);
    }

    @Override // yf1.z, yf1.c
    @dt4.a
    public ft4.b handleAvatarImgFlag(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleAvatarImgFlag(state, action);
    }

    @Override // yf1.z, pe0.l
    @dt4.a
    public ft4.b handleDataFromRemote(ct4.z state, iu0.c action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        if (action.f272449d == null) {
            return new ct4.v(null, 1, null);
        }
        ct4.z zVar = new ct4.z();
        zVar.l("Avatar_HdImgPath", action.f272448c);
        return new ct4.a0(zVar);
    }

    @Override // yf1.z, pe0.l, ct4.f
    public ft4.b l(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        return new d(state.k("Avatar_Username"));
    }
}
