package yz1;

/* loaded from: classes7.dex */
public class w extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440677d;

    public w() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "label", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "lat", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "lng", "", 4, false, null), com.tencent.mm.protobuf.j.e(0, "scale", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "poiname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiCategoryTips", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiBusinessHour", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiPhone", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "poiPriceTips", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "isfrompoilist", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "buildingId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "floorName", "", 1, false, null)});
        this.f440677d = iAppendAttrs;
        super.set__serialName("locitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Double dValueOf = Double.valueOf(0.0d);
        super.replaceDefault(iAppendAttrs, new Object[]{"", dValueOf, dValueOf, 0, "", "", "", "", "", Float.valueOf(0.0f), 0, "", ""});
    }

    public void A(String str) {
        super.set(this.f440677d + 11, str);
    }

    public void B(String str) {
        super.set(this.f440677d + 12, str);
    }

    public void C(int i16) {
        super.set(this.f440677d + 10, Integer.valueOf(i16));
    }

    public void D(String str) {
        super.set(this.f440677d + 0, str);
    }

    public void E(double d16) {
        super.set(this.f440677d + 1, Double.valueOf(d16));
    }

    public void G(double d16) {
        super.set(this.f440677d + 2, Double.valueOf(d16));
    }

    public void H(String str) {
        super.set(this.f440677d + 7, str);
    }

    public void J(String str) {
        super.set(this.f440677d + 6, str);
    }

    public void K(String str) {
        super.set(this.f440677d + 4, str);
    }

    public void L(String str) {
        super.set(this.f440677d + 8, str);
    }

    public void M(float f16) {
        super.set(this.f440677d + 9, Float.valueOf(f16));
    }

    public void O(String str) {
        super.set(this.f440677d + 5, str);
    }

    public void P(int i16) {
        super.set(this.f440677d + 3, Integer.valueOf(i16));
    }

    public String getPoiName() {
        return super.getString(this.f440677d + 4);
    }

    public String k() {
        return super.getString(this.f440677d + 11);
    }

    public String m() {
        return super.getString(this.f440677d + 12);
    }

    public int o() {
        return super.getInteger(this.f440677d + 10);
    }

    public String p() {
        return super.getString(this.f440677d + 0);
    }

    public double r() {
        return super.getDouble(this.f440677d + 1);
    }

    public double s() {
        return super.getDouble(this.f440677d + 2);
    }

    public String t() {
        return super.getString(this.f440677d + 7);
    }

    public String u() {
        return super.getString(this.f440677d + 6);
    }

    public String w() {
        return super.getString(this.f440677d + 8);
    }

    public float x() {
        return super.getFloat(this.f440677d + 9);
    }

    public String y() {
        return super.getString(this.f440677d + 5);
    }

    public int z() {
        return super.getInteger(this.f440677d + 3);
    }
}
