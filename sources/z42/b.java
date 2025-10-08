package z42;

import android.view.View;
import c75.s0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import rg0.j1;
import rj1.c1;
import sj1.b0;
import sj1.f0;
import vn.w0;
import y42.l0;
import y42.o;

/* loaded from: classes2.dex */
public final class b extends o {
    @Override // y42.k
    public void m() {
        String url;
        Html5Info html5_info;
        StringBuilder sb6 = new StringBuilder("doPreload jumpInfoEx is null=");
        sb6.append(this.f429587b == null);
        m2.j("Finder.DramaEventHandler", sb6.toString(), null);
        l0 l0Var = this.f429587b;
        if (l0Var != null) {
            FinderJumpInfo finderJumpInfo = l0Var.f429607a;
            if (finderJumpInfo != null && finderJumpInfo.getJumpinfo_type() == 2) {
                if (finderJumpInfo == null || (html5_info = finderJumpInfo.getHtml5_info()) == null || (url = html5_info.getUrl()) == null) {
                    url = "";
                }
                if (url.length() == 0) {
                    m2.e("Finder.DramaEventHandler", "doPreload url is null", null);
                    return;
                }
                m2.j("Finder.DramaEventHandler", "[preloadH5] url:".concat(url), null);
                b0 b0Var = new b0();
                b0Var.f356750a = url;
                b0Var.f356752c = com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX;
                ArrayList arrayList = new ArrayList();
                arrayList.add(b0Var);
                ((c1) ((f0) j1.s(f0.class))).h(arrayList);
            }
        }
    }

    @Override // y42.o, y42.k
    public void s(s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        String str = w0.k() + '_' + String.valueOf(System.currentTimeMillis());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sessionId", str);
        infoEx.f429612c0 = linkedHashMap;
        super.s(holder, jumpView, infoEx);
    }
}
