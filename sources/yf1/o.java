package yf1;

import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class o {
    public o(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(q0 updateImgFlag, boolean z16, String source) {
        kotlin.jvm.internal.o.g(updateImgFlag, "updateImgFlag");
        kotlin.jvm.internal.o.g(source, "source");
        updateImgFlag.f66411b = z16 ? 3 : 4;
        updateImgFlag.f66414e = "";
        updateImgFlag.f66413d = "";
        updateImgFlag.f66418i = -1;
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
        boolean zX0 = b1.ma().x0(updateImgFlag);
        m2.j("MicroMsg.Avatar.AvatarLoadDataFromRemotePPC", "clearImgFlagUrl user:" + updateImgFlag.e() + " existHead:" + z16 + " source:" + source + " ret:" + zX0, null);
        return zX0;
    }
}
