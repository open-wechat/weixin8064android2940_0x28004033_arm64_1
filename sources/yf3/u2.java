package yf3;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final u2 f435981d = new u2();

    public u2() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        bg3.c item = (bg3.c) obj;
        com.tencent.mm.storage.d3 it = (com.tencent.mm.storage.d3) obj2;
        kotlin.jvm.internal.o.g(item, "$this$item");
        kotlin.jvm.internal.o.g(it, "it");
        item.f15683i = true;
        item.f15686o = Integer.valueOf(R.dimen.aml);
        return oh5.f0.f319900a;
    }
}
