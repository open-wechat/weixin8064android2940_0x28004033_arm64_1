package yf3;

import java.util.List;
import mx4.a;

/* loaded from: classes3.dex */
public final class va extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f436024d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(List list) {
        super(1);
        this.f436024d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a it = (a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(this.f436024d.contains(it.f307682d));
    }
}
