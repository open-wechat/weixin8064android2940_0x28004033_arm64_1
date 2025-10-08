package yz1;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class l0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440668d;

    public l0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, TPReportKeys.Common.COMMON_VID, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "srcusername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "srcdisplayname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cover", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "itemshowtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "ispaysubscribe", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "nativepage", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "width", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "height", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "pubtime", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "funcflag", "", 2, false, null)});
        this.f440668d = iAppendAttrs;
        super.set__serialName("appmsgshareitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", 0, 0, 0, 0, 0, 0, 0, 0});
    }

    public void A(int i16) {
        super.set(this.f440668d + 10, Integer.valueOf(i16));
    }

    public void B(int i16) {
        super.set(this.f440668d + 11, Integer.valueOf(i16));
    }

    public void C(int i16) {
        super.set(this.f440668d + 4, Integer.valueOf(i16));
    }

    public void D(int i16) {
        super.set(this.f440668d + 6, Integer.valueOf(i16));
    }

    public void E(int i16) {
        super.set(this.f440668d + 5, Integer.valueOf(i16));
    }

    public void G(int i16) {
        super.set(this.f440668d + 9, Integer.valueOf(i16));
    }

    public void H(String str) {
        super.set(this.f440668d + 2, str);
    }

    public void J(String str) {
        super.set(this.f440668d + 1, str);
    }

    public void K(String str) {
        super.set(this.f440668d + 0, str);
    }

    public void L(int i16) {
        super.set(this.f440668d + 8, Integer.valueOf(i16));
    }

    public void M(int i16) {
        super.set(this.f440668d + 7, Integer.valueOf(i16));
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        kotlin.jvm.internal.o.g(fieldSerializeName, "fieldSerializeName");
        return kotlin.jvm.internal.o.b(fieldSerializeName, "itemshowtype") ? obj == null || kotlin.jvm.internal.o.b(obj, 0) || kotlin.jvm.internal.o.b(obj, -1) : super.checkValueSkip(fieldSerializeName, obj, z16);
    }

    public int getFuncFlag() {
        return super.getInteger(this.f440668d + 11);
    }

    public String k() {
        return super.getString(this.f440668d + 3);
    }

    public int m() {
        return super.getInteger(this.f440668d + 10);
    }

    public int o() {
        return super.getInteger(this.f440668d + 4);
    }

    public int p() {
        return super.getInteger(this.f440668d + 6);
    }

    public int r() {
        return super.getInteger(this.f440668d + 9);
    }

    public String s() {
        return super.getString(this.f440668d + 2);
    }

    public String t() {
        return super.getString(this.f440668d + 1);
    }

    public String u() {
        return super.getString(this.f440668d + 0);
    }

    public int w() {
        return super.getInteger(this.f440668d + 8);
    }

    public int x() {
        return super.getInteger(this.f440668d + 7);
    }

    public int y() {
        return super.getInteger(this.f440668d + 5);
    }

    public void z(String str) {
        super.set(this.f440668d + 3, str);
    }
}
