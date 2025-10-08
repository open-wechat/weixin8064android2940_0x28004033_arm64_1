package yz1;

/* loaded from: classes14.dex */
public class t extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440674d;

    public t() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "poiClassifyId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "longitude", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "latitude", "", 5, false, null)});
        this.f440674d = iAppendAttrs;
        super.set__serialName("finderTopicLocation");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{"", fValueOf, fValueOf});
    }

    public float getLatitude() {
        return super.getFloat(this.f440674d + 2);
    }

    public float getLongitude() {
        return super.getFloat(this.f440674d + 1);
    }

    public String k() {
        return super.getString(this.f440674d + 0);
    }

    public void m(float f16) {
        super.set(this.f440674d + 2, Float.valueOf(f16));
    }

    public void o(float f16) {
        super.set(this.f440674d + 1, Float.valueOf(f16));
    }

    public void p(String str) {
        super.set(this.f440674d + 0, str);
    }
}
