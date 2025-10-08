package yz1;

import com.google.android.gms.dynamite.ProviderConstants;
import gl.d4;

/* loaded from: classes15.dex */
public class a extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440650d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pkgtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "iconurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "pagepath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourcedisplayname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, ProviderConstants.API_COLNAME_FEATURE_VERSION, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "disableforward", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "tradingguaranteeflag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showRelievedBuyFlag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "messageextradata", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "subtype", "", 2, false, null)});
        this.f440650d = iAppendAttrs;
        super.set__serialName("appbranditem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", 0, "", 0, "", "", 0, 0, 0, 0, "", 0});
    }

    public void A(String str) {
        super.set(this.f440650d + 11, str);
    }

    public void B(String str) {
        super.set(this.f440650d + 5, str);
    }

    public void C(int i16) {
        super.set(this.f440650d + 2, Integer.valueOf(i16));
    }

    public void D(int i16) {
        super.set(this.f440650d + 10, Integer.valueOf(i16));
    }

    public void E(String str) {
        super.set(this.f440650d + 6, str);
    }

    public void G(int i16) {
        super.set(this.f440650d + 12, Integer.valueOf(i16));
    }

    public void H(int i16) {
        super.set(this.f440650d + 9, Integer.valueOf(i16));
    }

    public void J(int i16) {
        super.set(this.f440650d + 4, Integer.valueOf(i16));
    }

    public void K(String str) {
        super.set(this.f440650d + 0, str);
    }

    public void L(int i16) {
        super.set(this.f440650d + 7, Integer.valueOf(i16));
    }

    public String getAppid() {
        return super.getString(this.f440650d + 1);
    }

    public String getIconUrl() {
        return super.getString(this.f440650d + 3);
    }

    public int getSubType() {
        return super.getInteger(this.f440650d + 12);
    }

    public int getType() {
        return super.getInteger(this.f440650d + 4);
    }

    public int k() {
        return super.getInteger(this.f440650d + 8);
    }

    public String m() {
        return super.getString(this.f440650d + 11);
    }

    public String o() {
        return super.getString(this.f440650d + 5);
    }

    public int p() {
        return super.getInteger(this.f440650d + 2);
    }

    @Override // gp3.k
    public boolean processXmlValueUseCData(Object value, String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (kotlin.jvm.internal.o.b(tagName, "messageextradata")) {
            return true;
        }
        return super.processXmlValueUseCData(value, tagName, itemTagName, z16);
    }

    public int r() {
        return super.getInteger(this.f440650d + 10);
    }

    public String s() {
        return super.getString(this.f440650d + 6);
    }

    public int t() {
        return super.getInteger(this.f440650d + 9);
    }

    public String u() {
        return super.getString(this.f440650d + 0);
    }

    public int w() {
        return super.getInteger(this.f440650d + 7);
    }

    public void x(String str) {
        super.set(this.f440650d + 1, str);
    }

    public void y(int i16) {
        super.set(this.f440650d + 8, Integer.valueOf(i16));
    }

    public void z(String str) {
        super.set(this.f440650d + 3, str);
    }
}
