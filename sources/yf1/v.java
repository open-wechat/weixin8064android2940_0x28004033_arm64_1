package yf1;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // yf1.i
    @dt4.a
    public ft4.b handleAvatarCheckExpired(ct4.z state, wf1.b action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleAvatarCheckExpired(state, action);
    }

    @Override // yf1.i, yf1.c
    @dt4.a
    public ft4.b handleAvatarImgFlag(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleAvatarImgFlag(state, action);
    }

    @Override // yf1.i, pe0.l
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
        m2.j("MicroMsg.Avatar.HdAvatarLoadPathFlowPPC", "put small bitmap to cache " + str, null);
        String str2 = (String) state.d("Avatar_ImgPath");
        ct4.z zVar = new ct4.z();
        zVar.l("Avatar_ImgPath", str2);
        zVar.l("Avatar_ImgBitmap", bitmap);
        return new ct4.a0(zVar);
    }

    @Override // yf1.i, pe0.l
    @dt4.a
    public ft4.b handleDataFromFile(ct4.z state, pe0.q action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        if (action.f326731d != null) {
            state.l("Avatar_ImgPath", action.f326730c);
        }
        return super.handleDataFromFile(state, action);
    }

    @Override // yf1.i, pe0.l
    @dt4.a
    public ft4.b handleDataFromRemote(ct4.z state, iu0.c action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        if (action.f272449d != null) {
            state.l("Avatar_ImgPath", action.f272448c);
        }
        return super.handleDataFromRemote(state, action);
    }

    @Override // yf1.i, pe0.l, ct4.f
    public ft4.b l(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        return new d(state.k("Avatar_Username"));
    }
}
