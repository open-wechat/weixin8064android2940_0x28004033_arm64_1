package yz1;

/* loaded from: classes7.dex */
public class h0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440662d;

    public h0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "tvtitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tvdesc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tvthumb_url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tvinfo", "", 1, false, null)});
        this.f440662d = iAppendAttrs;
        super.set__serialName("tvitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", ""});
    }

    public String k() {
        return super.getString(this.f440662d + 1);
    }

    public String m() {
        return super.getString(this.f440662d + 3);
    }

    public String o() {
        return super.getString(this.f440662d + 2);
    }

    public String p() {
        return super.getString(this.f440662d + 0);
    }

    public void r(String str) {
        super.set(this.f440662d + 1, str);
    }

    public void s(String str) {
        super.set(this.f440662d + 3, str);
    }

    public void t(String str) {
        super.set(this.f440662d + 2, str);
    }

    public void u(String str) {
        super.set(this.f440662d + 0, str);
    }
}
