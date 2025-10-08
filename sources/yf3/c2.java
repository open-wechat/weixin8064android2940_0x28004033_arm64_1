package yf3;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f435443e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f435444f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f435445g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(ContactMoreInfoUI contactMoreInfoUI, String str, com.tencent.mm.storage.d3 d3Var, String str2) {
        super(0);
        this.f435442d = contactMoreInfoUI;
        this.f435443e = str;
        this.f435444f = d3Var;
        this.f435445g = str2;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.i9 i9Var = com.tencent.mm.sdk.platformtools.i9.ContactWeCom;
        ContactMoreInfoUI contactMoreInfoUI = this.f435442d;
        if (i9Var.k(contactMoreInfoUI.getContext(), null)) {
            if (vx0.i.a()) {
                Intent intent = new Intent();
                intent.setFlags(268435456);
                intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181960a, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
                intent.putExtra("rawUrl", this.f435443e);
                intent.putExtra("geta8key_scene", 58);
                oq4.l.j(com.tencent.mm.sdk.platformtools.a3.f181960a, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
            } else {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(contactMoreInfoUI.getContext());
                r1Var.g(contactMoreInfoUI.getString(R.string.bd_));
                r1Var.m(R.string.f46346t8);
                r1Var.b(new b2(contactMoreInfoUI));
                r1Var.o();
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15319, this.f435444f.V0(), 6, this.f435445g);
        }
        return oh5.f0.f319900a;
    }
}
