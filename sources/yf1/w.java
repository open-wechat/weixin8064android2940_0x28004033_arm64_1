package yf1;

import android.graphics.Bitmap;
import bv4.n0;

/* loaded from: classes13.dex */
public final class w extends ct4.t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.t
    public void e() {
        String username = h().k("Avatar_Username");
        String imageKey = h().k("Common_ImageKey");
        Bitmap bitmapYa = ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).ya(imageKey);
        if (bitmapYa == null) {
            pe0.k kVar = (pe0.k) h().d("Common_BitmapOptions");
            bitmapYa = ((wf1.p) ((rt.b0) n0.c(rt.b0.class))).sa(kVar != null ? kVar.f326714d : 0.1f);
        }
        wf1.p pVar = (wf1.p) n0.c(wf1.p.class);
        pVar.getClass();
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        kotlin.jvm.internal.o.g(username, "username");
        ah0.v.N("notifyAvatarCallback", new wf1.m(pVar, imageKey, bitmapYa, username));
    }
}
