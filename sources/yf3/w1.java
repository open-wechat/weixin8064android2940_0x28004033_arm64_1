package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;
import di5.a;

/* loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f436040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(ContactMoreInfoUI contactMoreInfoUI) {
        super(0);
        this.f436040d = contactMoreInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f436040d.getIntent().getIntExtra("Contact_Scene", 9));
    }
}
