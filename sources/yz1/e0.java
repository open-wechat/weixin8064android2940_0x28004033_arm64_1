package yz1;

/* loaded from: classes7.dex */
public class e0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440656d;

    public e0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "streamvideourl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "streamvideototaltime", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "streamvideotitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "streamvideowording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "streamvideoweburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "streamvideoaduxinfo", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "streamvideopublishid", "", 1, false, null)});
        this.f440656d = iAppendAttrs;
        super.set__serialName("streamvideo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0, "", "", "", "", ""});
    }

    public void A(String str) {
        super.set(this.f440656d + 4, str);
    }

    public void B(String str) {
        super.set(this.f440656d + 3, str);
    }

    public String k() {
        return super.getString(this.f440656d + 5);
    }

    public String m() {
        return super.getString(this.f440656d + 6);
    }

    public String o() {
        return super.getString(this.f440656d + 2);
    }

    public int p() {
        return super.getInteger(this.f440656d + 1);
    }

    public String r() {
        return super.getString(this.f440656d + 0);
    }

    public String s() {
        return super.getString(this.f440656d + 4);
    }

    public String t() {
        return super.getString(this.f440656d + 3);
    }

    public void u(String str) {
        super.set(this.f440656d + 5, str);
    }

    public void w(String str) {
        super.set(this.f440656d + 6, str);
    }

    public void x(String str) {
        super.set(this.f440656d + 2, str);
    }

    public void y(int i16) {
        super.set(this.f440656d + 1, Integer.valueOf(i16));
    }

    public void z(String str) {
        super.set(this.f440656d + 0, str);
    }
}
