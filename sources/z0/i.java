package z0;

/* loaded from: classes12.dex */
public final class i implements e {

    /* renamed from: a */
    public final float f440802a;

    /* renamed from: b */
    public final boolean f440803b;

    /* renamed from: c */
    public final di5.p f440804c;

    /* renamed from: d */
    public final float f440805d;

    public i(float f16, boolean z16, di5.p pVar, kotlin.jvm.internal.i iVar) {
        this.f440802a = f16;
        this.f440803b = z16;
        this.f440804c = pVar;
        this.f440805d = f16;
    }

    @Override // z0.d, z0.l
    public float a() {
        return this.f440805d;
    }

    @Override // z0.d
    public void b(i3.f fVar, int i16, int[] sizes, i3.s layoutDirection, int[] outPositions) {
        int i17;
        int iMin;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(sizes, "sizes");
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        kotlin.jvm.internal.o.g(outPositions, "outPositions");
        if (sizes.length == 0) {
            return;
        }
        int iJ = fVar.J(this.f440802a);
        boolean z16 = this.f440803b && layoutDirection == i3.s.Rtl;
        p pVar = p.f440844a;
        if (z16) {
            i17 = 0;
            iMin = 0;
            for (int length = sizes.length - 1; -1 < length; length--) {
                int i18 = sizes[length];
                int iMin2 = Math.min(i17, i16 - i18);
                outPositions[length] = iMin2;
                iMin = Math.min(iJ, (i16 - iMin2) - i18);
                i17 = outPositions[length] + i18 + iMin;
            }
        } else {
            int length2 = sizes.length;
            int i19 = 0;
            i17 = 0;
            iMin = 0;
            int i26 = 0;
            while (i19 < length2) {
                int i27 = sizes[i19];
                int iMin3 = Math.min(i17, i16 - i27);
                outPositions[i26] = iMin3;
                int iMin4 = Math.min(iJ, (i16 - iMin3) - i27);
                int i28 = outPositions[i26] + i27 + iMin4;
                i19++;
                i26++;
                iMin = iMin4;
                i17 = i28;
            }
        }
        int i29 = i17 - iMin;
        di5.p pVar2 = this.f440804c;
        if (pVar2 == null || i29 >= i16) {
            return;
        }
        int iIntValue = ((Number) pVar2.invoke(Integer.valueOf(i16 - i29), layoutDirection)).intValue();
        int length3 = outPositions.length;
        for (int i36 = 0; i36 < length3; i36++) {
            outPositions[i36] = outPositions[i36] + iIntValue;
        }
    }

    @Override // z0.l
    public void c(i3.f fVar, int i16, int[] sizes, int[] outPositions) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(sizes, "sizes");
        kotlin.jvm.internal.o.g(outPositions, "outPositions");
        b(fVar, i16, sizes, i3.s.Ltr, outPositions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return i3.h.a(this.f440802a, iVar.f440802a) && this.f440803b == iVar.f440803b && kotlin.jvm.internal.o.b(this.f440804c, iVar.f440804c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = Float.hashCode(this.f440802a) * 31;
        boolean z16 = this.f440803b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        int i17 = (iHashCode + i16) * 31;
        di5.p pVar = this.f440804c;
        return i17 + (pVar == null ? 0 : pVar.hashCode());
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f440803b ? "" : "Absolute");
        sb6.append("Arrangement#spacedAligned(");
        sb6.append((Object) i3.h.b(this.f440802a));
        sb6.append(", ");
        sb6.append(this.f440804c);
        sb6.append(')');
        return sb6.toString();
    }
}
