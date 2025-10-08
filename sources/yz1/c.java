package yz1;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class c extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440652d;

    public c() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, TPReportKeys.Common.COMMON_VID, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "videourl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mpurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "bizusrname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "biznickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumburl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "thumbwidth", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "thumbheight", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 2, false, null)});
        this.f440652d = iAppendAttrs;
        super.set__serialName("favbrandmpvideo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", 0, 0, 0});
    }

    public void A(String str) {
        super.set(this.f440652d + 4, str);
    }

    public void B(String str) {
        super.set(this.f440652d + 3, str);
    }

    public void C(String str) {
        super.set(this.f440652d + 0, str);
    }

    public void D(int i16) {
        super.set(this.f440652d + 7, Integer.valueOf(i16));
    }

    public void E(String str) {
        super.set(this.f440652d + 1, str);
    }

    public void G(int i16) {
        super.set(this.f440652d + 6, Integer.valueOf(i16));
    }

    public String k() {
        return super.getString(this.f440652d + 5);
    }

    public int m() {
        return super.getInteger(this.f440652d + 8);
    }

    public String o() {
        return super.getString(this.f440652d + 2);
    }

    public String p() {
        return super.getString(this.f440652d + 4);
    }

    public String r() {
        return super.getString(this.f440652d + 3);
    }

    public String s() {
        return super.getString(this.f440652d + 0);
    }

    public int t() {
        return super.getInteger(this.f440652d + 7);
    }

    public String u() {
        return super.getString(this.f440652d + 1);
    }

    public int w() {
        return super.getInteger(this.f440652d + 6);
    }

    public void x(String str) {
        super.set(this.f440652d + 5, str);
    }

    public void y(int i16) {
        super.set(this.f440652d + 8, Integer.valueOf(i16));
    }

    public void z(String str) {
        super.set(this.f440652d + 2, str);
    }
}
