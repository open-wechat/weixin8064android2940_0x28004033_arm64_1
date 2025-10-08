package zn4;

import gp3.j;

/* loaded from: classes6.dex */
public class d extends j {

    /* renamed from: d */
    public final int f446393d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "uuid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "deviceid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "deadlinewording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "forceDisplay", "", 1, false, null)});
        this.f446393d = iAppendAttrs;
        super.set__serialName("showTeenageModeOpenNotify");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null});
    }

    public String k() {
        return super.getString(this.f446393d + 2);
    }

    public String m() {
        return super.getString(this.f446393d + 3);
    }

    public String o() {
        return super.getString(this.f446393d + 0);
    }
}
