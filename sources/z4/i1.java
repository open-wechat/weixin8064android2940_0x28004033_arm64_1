package z4;

import java.util.List;

/* loaded from: classes12.dex */
public final class i1 extends l1 {

    /* renamed from: f, reason: collision with root package name */
    public static final i1 f441569f;

    /* renamed from: g, reason: collision with root package name */
    public static final g1 f441570g;

    /* renamed from: a, reason: collision with root package name */
    public final a1 f441571a;

    /* renamed from: b, reason: collision with root package name */
    public final List f441572b;

    /* renamed from: c, reason: collision with root package name */
    public final int f441573c;

    /* renamed from: d, reason: collision with root package name */
    public final int f441574d;

    /* renamed from: e, reason: collision with root package name */
    public final a0 f441575e;

    static {
        g1 g1Var = new g1(null);
        f441570g = g1Var;
        x4 x4Var = x4.f441820e;
        List listC = ph5.b0.c(x4.f441820e);
        x0 x0Var = x0.f441807c;
        x0 x0Var2 = x0.f441806b;
        f441569f = g1Var.a(listC, 0, 0, new a0(x0Var, x0Var2, x0Var2, new z0(x0Var, x0Var2, x0Var2), null, 16, null));
    }

    public i1(a1 a1Var, List list, int i16, int i17, a0 a0Var) {
        super(null);
        this.f441571a = a1Var;
        this.f441572b = list;
        this.f441573c = i16;
        this.f441574d = i17;
        this.f441575e = a0Var;
        if (!(a1Var == a1.APPEND || i16 >= 0)) {
            throw new IllegalArgumentException(("Prepend insert defining placeholdersBefore must be > 0, but was " + i16).toString());
        }
        if (a1Var == a1.PREPEND || i17 >= 0) {
            if (!(a1Var != a1.REFRESH || (list.isEmpty() ^ true))) {
                throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.".toString());
            }
        } else {
            throw new IllegalArgumentException(("Append insert defining placeholdersAfter must be > 0, but was " + i17).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0090 -> B:18:0x00b2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00ed -> B:26:0x00f5). Please report as a decompilation issue!!! */
    @Override // z4.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(di5.p r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.i1.a(di5.p, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return kotlin.jvm.internal.o.b(this.f441571a, i1Var.f441571a) && kotlin.jvm.internal.o.b(this.f441572b, i1Var.f441572b) && this.f441573c == i1Var.f441573c && this.f441574d == i1Var.f441574d && kotlin.jvm.internal.o.b(this.f441575e, i1Var.f441575e);
    }

    public int hashCode() {
        a1 a1Var = this.f441571a;
        int iHashCode = (a1Var != null ? a1Var.hashCode() : 0) * 31;
        List list = this.f441572b;
        int iHashCode2 = (((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + Integer.hashCode(this.f441573c)) * 31) + Integer.hashCode(this.f441574d)) * 31;
        a0 a0Var = this.f441575e;
        return iHashCode2 + (a0Var != null ? a0Var.hashCode() : 0);
    }

    public String toString() {
        return "Insert(loadType=" + this.f441571a + ", pages=" + this.f441572b + ", placeholdersBefore=" + this.f441573c + ", placeholdersAfter=" + this.f441574d + ", combinedLoadStates=" + this.f441575e + ")";
    }
}
