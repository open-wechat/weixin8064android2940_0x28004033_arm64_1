package z0;

/* loaded from: classes12.dex */
public final class g implements e {

    /* renamed from: a */
    public final float f440781a = 0;

    @Override // z0.d, z0.l
    public float a() {
        return this.f440781a;
    }

    @Override // z0.d
    public void b(i3.f fVar, int i16, int[] sizes, i3.s layoutDirection, int[] outPositions) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(sizes, "sizes");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(outPositions, "outPositions");
        if (layoutDirection == i3.s.Ltr) {
            p.f440844a.e(i16, sizes, outPositions, false);
        } else {
            p.f440844a.e(i16, sizes, outPositions, true);
        }
    }

    @Override // z0.l
    public void c(i3.f fVar, int i16, int[] sizes, int[] outPositions) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(sizes, "sizes");
        kotlin.jvm.internal.o.g(outPositions, "outPositions");
        p.f440844a.e(i16, sizes, outPositions, false);
    }

    public String toString() {
        return "Arrangement#SpaceBetween";
    }
}
