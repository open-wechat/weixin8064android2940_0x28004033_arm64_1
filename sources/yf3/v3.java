package yf3;

import android.content.Intent;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;

/* loaded from: classes.dex */
public final class v3 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMoreInfoUI f436015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(ContactMoreInfoUI contactMoreInfoUI) {
        super(0);
        this.f436015d = contactMoreInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        ContactMoreInfoUI contactMoreInfoUI = this.f436015d;
        intent.putExtra("rawUrl", contactMoreInfoUI.f144945y);
        intent.putExtra("geta8key_username", nt0.w1.s());
        oq4.l.j(contactMoreInfoUI, "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
