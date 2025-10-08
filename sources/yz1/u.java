package yz1;

/* loaded from: classes9.dex */
public class u extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440675d;

    public u() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "templateTopicId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "templateType", "", 2, false, null)});
        this.f440675d = iAppendAttrs;
        super.set__serialName("finderTopicTemplateItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0});
    }

    public String k() {
        return super.getString(this.f440675d + 0);
    }

    public int m() {
        return super.getInteger(this.f440675d + 1);
    }

    public void o(String str) {
        super.set(this.f440675d + 0, str);
    }

    public void p(int i16) {
        super.set(this.f440675d + 1, Integer.valueOf(i16));
    }
}
