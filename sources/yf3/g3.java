package yf3;

import com.tencent.mm.plugin.profile.ui.ContactMoreInfoUI;

/* loaded from: classes.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ContactMoreInfoUI f435560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(ContactMoreInfoUI contactMoreInfoUI) {
        super(2);
        this.f435560d = contactMoreInfoUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 it = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(it, "it");
        item.f15681g = this.f435560d.f144940t;
        return oh5.f0.f319900a;
    }
}
