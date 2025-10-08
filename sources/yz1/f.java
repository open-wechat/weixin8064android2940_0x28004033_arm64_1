package yz1;

/* loaded from: classes7.dex */
public class f extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440657d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "label", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lat", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "lng", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "scale", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "poiname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiCategoryTips", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiBusinessHour", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiPhone", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiPriceTips", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "isfrompoilist", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "buildingId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "floorName", "", 1, false, null)});
        this.f440657d = iAppendAttrs;
        super.set__serialName("locitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Double dValueOf = Double.valueOf(0.0d);
        super.replaceDefault(iAppendAttrs, new Object[]{"", dValueOf, dValueOf, 0, "", "", "", "", "", Float.valueOf(0.0f), 0, "", ""});
    }

    public void A(String str) {
        super.set(this.f440657d + 12, str);
    }

    public void B(int i16) {
        super.set(this.f440657d + 10, Integer.valueOf(i16));
    }

    public void C(String str) {
        super.set(this.f440657d + 0, str);
    }

    public void D(double d16) {
        super.set(this.f440657d + 1, Double.valueOf(d16));
    }

    public void E(double d16) {
        super.set(this.f440657d + 2, Double.valueOf(d16));
    }

    public void G(String str) {
        super.set(this.f440657d + 7, str);
    }

    public void H(String str) {
        super.set(this.f440657d + 6, str);
    }

    public void J(String str) {
        super.set(this.f440657d + 5, str);
    }

    public void K(String str) {
        super.set(this.f440657d + 4, str);
    }

    public void L(String str) {
        super.set(this.f440657d + 8, str);
    }

    public void M(float f16) {
        super.set(this.f440657d + 9, Float.valueOf(f16));
    }

    public void O(int i16) {
        super.set(this.f440657d + 3, Integer.valueOf(i16));
    }

    public String getPoiId() {
        return super.getString(this.f440657d + 5);
    }

    public String getPoiName() {
        return super.getString(this.f440657d + 4);
    }

    public String k() {
        return super.getString(this.f440657d + 11);
    }

    public String m() {
        return super.getString(this.f440657d + 12);
    }

    public String o() {
        return super.getString(this.f440657d + 0);
    }

    public double p() {
        return super.getDouble(this.f440657d + 1);
    }

    public double r() {
        return super.getDouble(this.f440657d + 2);
    }

    public String s() {
        return super.getString(this.f440657d + 7);
    }

    public String t() {
        return super.getString(this.f440657d + 6);
    }

    public String u() {
        return super.getString(this.f440657d + 8);
    }

    public float w() {
        return super.getFloat(this.f440657d + 9);
    }

    public int x() {
        return super.getInteger(this.f440657d + 3);
    }

    public int y() {
        return super.getInteger(this.f440657d + 10);
    }

    public void z(String str) {
        super.set(this.f440657d + 11, str);
    }
}
