package yz1;

/* loaded from: classes7.dex */
public class f0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440658d;

    public f0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "categoryId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "categoryItem", "", 1, false, null)});
        this.f440658d = iAppendAttrs;
        super.set__serialName("tingCategoryItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", ""});
    }

    public int getType() {
        return super.getInteger(this.f440658d + 0);
    }

    public String k() {
        return super.getString(this.f440658d + 1);
    }

    public String m() {
        return super.getString(this.f440658d + 2);
    }

    public void o(String str) {
        super.set(this.f440658d + 1, str);
    }

    public void p(String str) {
        super.set(this.f440658d + 2, str);
    }

    public void r(int i16) {
        super.set(this.f440658d + 0, Integer.valueOf(i16));
    }
}
