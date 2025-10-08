package yz1;

/* loaded from: classes7.dex */
public class a0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440651d;

    public a0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "producttitle", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productdesc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productthumb_url", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "productinfo", "", 1, false, null)});
        this.f440651d = iAppendAttrs;
        super.set__serialName("productitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", "", ""});
    }

    public int getType() {
        return super.getInteger(this.f440651d + 0);
    }

    public String k() {
        return super.getString(this.f440651d + 2);
    }

    public String m() {
        return super.getString(this.f440651d + 4);
    }

    public String o() {
        return super.getString(this.f440651d + 3);
    }

    public String p() {
        return super.getString(this.f440651d + 1);
    }

    public void r(String str) {
        super.set(this.f440651d + 2, str);
    }

    public void s(String str) {
        super.set(this.f440651d + 4, str);
    }

    public void t(String str) {
        super.set(this.f440651d + 3, str);
    }

    public void u(String str) {
        super.set(this.f440651d + 1, str);
    }

    public void w(int i16) {
        super.set(this.f440651d + 0, Integer.valueOf(i16));
    }
}
