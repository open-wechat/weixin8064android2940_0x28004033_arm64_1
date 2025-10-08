package z4;

import java.util.List;

/* loaded from: classes10.dex */
public final class u0 extends ph5.h {

    /* renamed from: e, reason: collision with root package name */
    public final int f441778e;

    /* renamed from: f, reason: collision with root package name */
    public final int f441779f;

    /* renamed from: g, reason: collision with root package name */
    public final List f441780g;

    public u0(int i16, int i17, List items) {
        kotlin.jvm.internal.o.g(items, "items");
        this.f441778e = i16;
        this.f441779f = i17;
        this.f441780g = items;
    }

    @Override // ph5.b
    public int d() {
        return this.f441778e + this.f441780g.size() + this.f441779f;
    }

    @Override // java.util.List
    public Object get(int i16) {
        int i17 = this.f441778e;
        if (i16 >= 0 && i17 > i16) {
            return null;
        }
        List list = this.f441780g;
        int size = list.size() + i17;
        if (i17 <= i16 && size > i16) {
            return list.get(i16 - i17);
        }
        int size2 = i17 + list.size();
        int iD = d();
        if (size2 <= i16 && iD > i16) {
            return null;
        }
        throw new IndexOutOfBoundsException("Illegal attempt to access index " + i16 + " in ItemSnapshotList of size " + d());
    }
}
