package yf1;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.vfs.r6;

/* loaded from: classes13.dex */
public final class y extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @dt4.a
    public final ft4.b handleAvatarCheckExpired(ct4.z state, wf1.b action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        r6 r6Var = (r6) state.i("Common_TempFolder");
        String strK = state.k("Common_ImageKey");
        int iOrdinal = action.f391546b.ordinal();
        if (iOrdinal == 0) {
            return new ct4.a0(null, 1, null);
        }
        if (iOrdinal == 1) {
            String strO = new r6(r6Var, action.f391547c).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            return new iu0.b(strK, strO);
        }
        if (iOrdinal != 2) {
            return new ct4.v(null, 1, null);
        }
        ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ta(strK);
        return new ct4.a0(null, 1, null);
    }

    @Override // yf1.c
    @dt4.a
    public ft4.b handleAvatarImgFlag(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleAvatarImgFlag(state, action);
    }

    @Override // pe0.l
    @dt4.a
    public ft4.b handleConvertDataToBitmap(ct4.z state, pe0.e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        Bitmap bitmap = action.f326702c;
        if (bitmap == null) {
            return new ct4.v(null, 1, null);
        }
        ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).hb(action.f326701b, bitmap);
        ct4.z zVar = new ct4.z();
        zVar.l("Avatar_ImgBitmap", bitmap);
        return new ct4.a0(zVar);
    }

    @Override // pe0.l
    @dt4.a
    public ft4.b handleDataFromRemote(ct4.z state, iu0.c action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        if (action.f272449d != null) {
            state.l("Avatar_ImgPath", action.f272448c);
        }
        return super.handleDataFromRemote(state, action);
    }

    @Override // pe0.l, ct4.f
    public ft4.b l(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        return new d(state.k("Avatar_Username"));
    }
}
