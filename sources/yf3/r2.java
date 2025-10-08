package yf3;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final r2 f435888d = new r2();

    public r2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 contact = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(contact, "contact");
        item.f15686o = Integer.valueOf(R.dimen.aml);
        return oh5.f0.f319900a;
    }
}
