package zm4;

import gp3.j;

/* loaded from: classes7.dex */
public class e extends j {

    /* renamed from: d */
    public final int f446329d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "md5", "", 1, false, null)});
        this.f446329d = iAppendAttrs;
        super.set__serialName("WeAppPkgInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null});
    }

    public int getType() {
        return super.getInteger(this.f446329d + 0);
    }

    public void k(String str) {
        super.set(this.f446329d + 1, str);
    }

    public void m(int i16) {
        super.set(this.f446329d + 0, Integer.valueOf(i16));
    }
}
