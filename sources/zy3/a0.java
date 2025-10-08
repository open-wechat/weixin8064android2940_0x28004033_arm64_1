package zy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f448233a;

    /* renamed from: b, reason: collision with root package name */
    public final String f448234b;

    /* renamed from: c, reason: collision with root package name */
    public final int f448235c;

    /* renamed from: d, reason: collision with root package name */
    public final int f448236d;

    public a0(String str, String str2, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        str = (i18 & 1) != 0 ? null : str;
        str2 = (i18 & 2) != 0 ? null : str2;
        i16 = (i18 & 4) != 0 ? -1 : i16;
        i17 = (i18 & 8) != 0 ? -1 : i17;
        this.f448233a = str;
        this.f448234b = str2;
        this.f448235c = i16;
        this.f448236d = i17;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
            return true;
        }
        if (!(obj instanceof a0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
            return false;
        }
        a0 a0Var = (a0) obj;
        if (!kotlin.jvm.internal.o.b(this.f448233a, a0Var.f448233a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f448234b, a0Var.f448234b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
            return false;
        }
        if (this.f448235c != a0Var.f448235c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
            return false;
        }
        int i16 = this.f448236d;
        int i17 = a0Var.f448236d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
        String str = this.f448233a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f448234b;
        int iHashCode2 = ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.f448235c)) * 31) + Integer.hashCode(this.f448236d);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
        String str = "ImproveLoadInfo(seqUpLimit=" + this.f448233a + ", seqDownLimit=" + this.f448234b + ", adTimeUpLimit=" + this.f448235c + ", adTimeDownLimit=" + this.f448236d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveLoadInfo");
        return str;
    }
}
