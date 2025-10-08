package yf3;

import android.content.Intent;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;

/* loaded from: classes.dex */
public final class r3 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f435889d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f435890e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(ContactMoreInfoUI contactMoreInfoUI, com.tencent.mm.storage.d3 d3Var) {
        super(0);
        this.f435889d = contactMoreInfoUI;
        this.f435890e = d3Var;
    }

    @Override // di5.a
    public Object invoke() {
        ContactMoreInfoUI contactMoreInfoUI = this.f435889d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(contactMoreInfoUI.f144939s)) {
            contactMoreInfoUI.f144939s = this.f435890e.f248418v1;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(contactMoreInfoUI.f144939s)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", contactMoreInfoUI.f144939s);
            intent.putExtra("geta8key_username", nt0.w1.s());
            oq4.l.j(contactMoreInfoUI, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        return oh5.f0.f319900a;
    }
}
