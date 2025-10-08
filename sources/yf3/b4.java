package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;

/* loaded from: classes.dex */
public final class b4 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(ContactMoreInfoUI contactMoreInfoUI) {
        super(0);
        this.f435393d = contactMoreInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f435393d.getIntent().getStringExtra("Contact_Search_Mobile");
    }
}
