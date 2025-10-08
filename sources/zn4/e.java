package zn4;

import gp3.j;

/* loaded from: classes6.dex */
public class e extends j {

    /* renamed from: d */
    public final int f446394d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "type", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "showTeenageModeOpenNotify", "", 8, false, d.class, null)});
        this.f446394d = iAppendAttrs;
        super.set__serialName("sysmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    public d k() {
        return (d) super.getCustom(this.f446394d + 1);
    }
}
