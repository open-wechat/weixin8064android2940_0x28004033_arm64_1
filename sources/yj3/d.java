package yj3;

import kotlin.jvm.internal.o;
import wq4.ks;

/* loaded from: classes9.dex */
public final class d implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final ks f437391d;

    public d(ks categoryItem) {
        o.g(categoryItem, "categoryItem");
        this.f437391d = categoryItem;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
