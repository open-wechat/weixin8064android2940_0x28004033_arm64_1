package z4;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public final class x4 {

    /* renamed from: e, reason: collision with root package name */
    public static final x4 f441820e = new x4(0, ph5.p0.f327427d);

    /* renamed from: a, reason: collision with root package name */
    public final int[] f441821a;

    /* renamed from: b, reason: collision with root package name */
    public final List f441822b;

    /* renamed from: c, reason: collision with root package name */
    public final int f441823c;

    /* renamed from: d, reason: collision with root package name */
    public final List f441824d;

    public x4(int[] originalPageOffsets, List data, int i16, List list) {
        kotlin.jvm.internal.o.g(originalPageOffsets, "originalPageOffsets");
        kotlin.jvm.internal.o.g(data, "data");
        this.f441821a = originalPageOffsets;
        this.f441822b = data;
        this.f441823c = i16;
        this.f441824d = list;
        if (!(!(originalPageOffsets.length == 0))) {
            throw new IllegalArgumentException("originalPageOffsets cannot be empty when constructing TransformablePage".toString());
        }
        if (list == null || list.size() == data.size()) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("If originalIndices (size = ");
        kotlin.jvm.internal.o.d(list);
        sb6.append(list.size());
        sb6.append(") is provided, it must be same length as data (size = ");
        sb6.append(data.size());
        sb6.append(')');
        throw new IllegalArgumentException(sb6.toString().toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(x4.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.TransformablePage<*>");
        }
        x4 x4Var = (x4) obj;
        return Arrays.equals(this.f441821a, x4Var.f441821a) && !(kotlin.jvm.internal.o.b(this.f441822b, x4Var.f441822b) ^ true) && this.f441823c == x4Var.f441823c && !(kotlin.jvm.internal.o.b(this.f441824d, x4Var.f441824d) ^ true);
    }

    public int hashCode() {
        int iHashCode = ((((Arrays.hashCode(this.f441821a) * 31) + this.f441822b.hashCode()) * 31) + this.f441823c) * 31;
        List list = this.f441824d;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TransformablePage(originalPageOffsets=" + Arrays.toString(this.f441821a) + ", data=" + this.f441822b + ", hintOriginalPageOffset=" + this.f441823c + ", hintOriginalIndices=" + this.f441824d + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x4(int i16, List data) {
        this(new int[]{i16}, data, i16, null);
        kotlin.jvm.internal.o.g(data, "data");
    }
}
