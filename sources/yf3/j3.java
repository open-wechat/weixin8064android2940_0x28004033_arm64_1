package yf3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435657d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435657d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        item.f15686o = Integer.valueOf(R.dimen.aml);
        ContactMoreInfoUI.K6(this.f435657d, item, contact, 40);
        return oh5.f0.f319900a;
    }
}
