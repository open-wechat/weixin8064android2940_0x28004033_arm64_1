package yz1;

/* loaded from: classes7.dex */
public class h extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440661d;

    public h() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "recordinfo", "", 8, false, g.class, null)});
        this.f440661d = iAppendAttrs;
        super.set__serialName("DataRecordItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null});
    }

    public g k() {
        return (g) super.getCustom(this.f440661d + 0);
    }

    public void m(g gVar) {
        super.set(this.f440661d + 0, gVar);
    }
}
