package ys1;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.downloader_app.ui.BottomEntranceView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BottomEntranceView f439153d;

    public c(BottomEntranceView bottomEntranceView) {
        this.f439153d = bottomEntranceView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/downloader_app/ui/BottomEntranceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BottomEntranceView bottomEntranceView = this.f439153d;
        js1.g gVar = bottomEntranceView.f91983d;
        if (gVar != null && !x8.K0(gVar.f283854e)) {
            Bundle bundle = new Bundle();
            try {
                js1.g gVar2 = bottomEntranceView.f91983d;
                gVar2.f283854e = URLDecoder.decode(gVar2.f283854e, ProtocolPackage.ServerEncoding);
                Uri uri = Uri.parse(bottomEntranceView.f91983d.f283854e);
                String query = uri.getQuery();
                String queryParameter = uri.getQueryParameter("liteapp");
                String queryParameter2 = uri.getQueryParameter("wechat_pkgid");
                m2.j("MicroMsg.BottomEntranceView", "uri:%s query:%s liteapp:%s wechat_pkgid:%s", uri, query, queryParameter, queryParameter2);
                if (x8.K0(queryParameter)) {
                    m2.j("MicroMsg.BottomEntranceView", "liteapp is null, fallback to web", null);
                    bundle.putString("rawUrl", bottomEntranceView.f91983d.f283854e);
                    ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).fa(bottomEntranceView.getContext(), bundle);
                } else {
                    Uri uri2 = Uri.parse(queryParameter);
                    String host = uri2.getHost();
                    String queryParameter3 = uri2.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
                    if (!x8.K0(queryParameter2)) {
                        host = host + "@game?" + queryParameter2;
                    }
                    m2.j("MicroMsg.BottomEntranceView", "jump to liteapp. url: " + uri2 + ", appId: " + host + ", path: " + queryParameter3 + ", query: " + query + ", pkgId: " + queryParameter2, null);
                    i40.d0 d0Var = new i40.d0();
                    d0Var.f266620a = host;
                    d0Var.f266621b = queryParameter3;
                    d0Var.f266622c = query;
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(bottomEntranceView.getContext(), d0Var, new b(this, bundle));
                }
                vs1.a.b(10, 1005, 1, 40, "", "", "");
            } catch (UnsupportedEncodingException e16) {
                m2.n("MicroMsg.BottomEntranceView", e16, "gamelog.util, jumpToPage, UnsupportedEncodingException", new Object[0]);
                ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/BottomEntranceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/downloader_app/ui/BottomEntranceView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
