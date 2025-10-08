package zn4;

import gp3.j;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: d */
    public final int f446391d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "fromusername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tousername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "newmsgid", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "climsgid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, oa.b.ORIGIN, "", 1, false, null)});
        this.f446391d = iAppendAttrs;
        super.set__serialName("uploadfinishmsg");
        super.set__xmlPrefixTag("sysmsg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0L, "", ""});
    }

    public String getFromUsername() {
        return super.getString(this.f446391d + 0);
    }

    public String getToUsername() {
        return super.getString(this.f446391d + 1);
    }

    public long k() {
        return super.getLong(this.f446391d + 2);
    }
}
