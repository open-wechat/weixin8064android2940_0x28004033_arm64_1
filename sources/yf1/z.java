package yf1;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes13.dex */
public class z extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @dt4.a
    public ft4.b handleAvatarCheckExpired(ct4.z state, wf1.b action) {
        ft4.b pVar;
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        r6 r6Var = (r6) state.i("Common_TempFolder");
        String strK = state.k("Common_ImageKey");
        int iOrdinal = action.f391546b.ordinal();
        String str = action.f391547c;
        if (iOrdinal == 0) {
            String strO = new r6(r6Var, str).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            pVar = new pe0.p(strK, strO);
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return new ct4.v(null, 1, null);
                }
                ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ta(strK);
                return new ct4.a0(null, 1, null);
            }
            String strO2 = new r6(r6Var, str).o();
            kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
            pVar = new iu0.b(strK, strO2);
        }
        return pVar;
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
        wf1.p pVar = (wf1.p) ((rt.b0) n0.c(rt.b0.class));
        String str = action.f326701b;
        pVar.hb(str, bitmap);
        m2.j("MicroMsg.Avatar.HdAvatarLoadBitmapFlowPPC", "put HD bitmap to cache " + str, null);
        ct4.z zVar = new ct4.z();
        zVar.l("Avatar_HdImgBitmap", bitmap);
        return new ct4.a0(zVar);
    }

    @Override // pe0.l
    @dt4.a
    public ft4.b handleDataFromFile(ct4.z state, pe0.q action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        if (action.f326731d != null) {
            state.l("Avatar_HdImgPath", action.f326730c);
        }
        return super.handleDataFromFile(state, action);
    }

    @Override // pe0.l
    @dt4.a
    public ft4.b handleDataFromRemote(ct4.z state, iu0.c action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        if (action.f272449d != null) {
            state.l("Avatar_HdImgPath", action.f272448c);
        }
        return super.handleDataFromRemote(state, action);
    }

    @Override // pe0.l, ct4.f
    public ft4.b l(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        String strK = state.k("Common_ImageKey");
        String strK2 = state.k("Avatar_Username");
        Bitmap bitmapYa = ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).ya(strK);
        if (bitmapYa == null) {
            return new d(strK2);
        }
        m2.j("MicroMsg.Avatar.HdAvatarLoadBitmapFlowPPC", "hit hd bitmap cache " + strK, null);
        ct4.z zVar = new ct4.z();
        zVar.l("Avatar_HdImgBitmap", bitmapYa);
        return new ct4.a0(zVar);
    }
}
