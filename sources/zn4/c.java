package zn4;

import gp3.j;

/* loaded from: classes6.dex */
public class c extends j {

    /* renamed from: d */
    public final int f446392d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "type", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "uploadfinishmsg", "", 8, false, b.class, null)});
        this.f446392d = iAppendAttrs;
        super.set__serialName("sysmsg");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"uploadfinishmsg", null});
    }

    public b k() {
        return (b) super.getCustom(this.f446392d + 1);
    }
}
