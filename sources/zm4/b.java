package zm4;

import gp3.j;

/* loaded from: classes6.dex */
public class b extends j {

    /* renamed from: d */
    public final int f446326d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "shouldUseDynamicPage", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "cacheKey", "", 1, false, null)});
        this.f446326d = iAppendAttrs;
        super.set__serialName("WaDynamicPageInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null});
    }

    public int k() {
        return super.getInteger(this.f446326d + 0);
    }
}
