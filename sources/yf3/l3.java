package yf3;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final l3 f435713d = new l3();

    public l3() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        item.f15688q = bg3.f.f15696d;
        item.f15686o = Integer.valueOf(R.dimen.aml);
        return oh5.f0.f319900a;
    }
}
