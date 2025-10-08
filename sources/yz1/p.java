package yz1;

/* loaded from: classes7.dex */
public class p extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440671d;

    public p() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "coverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "height", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "width", "", 5, false, null)});
        this.f440671d = iAppendAttrs;
        super.set__serialName("media");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{null, fValueOf, fValueOf});
    }

    public String getCoverUrl() {
        return super.getString(this.f440671d + 0);
    }

    public float getHeight() {
        return super.getFloat(this.f440671d + 1);
    }

    public float getWidth() {
        return super.getFloat(this.f440671d + 2);
    }

    public void k(String str) {
        super.set(this.f440671d + 0, str);
    }

    public void m(float f16) {
        super.set(this.f440671d + 1, Float.valueOf(f16));
    }

    public void o(float f16) {
        super.set(this.f440671d + 2, Float.valueOf(f16));
    }
}
