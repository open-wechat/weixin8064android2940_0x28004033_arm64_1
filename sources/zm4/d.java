package zm4;

import com.google.android.gms.dynamite.ProviderConstants;
import gl.d4;
import gp3.j;
import jn4.l;

/* loaded from: classes7.dex */
public class d extends j {

    /* renamed from: d, reason: collision with root package name */
    public final int f446328d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, d4.COL_USERNAME, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, ProviderConstants.API_COLNAME_FEATURE_VERSION, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "subType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "weappiconurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "shareId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sharekey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "weapppagethumbrawurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pagepath", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tradingguaranteeflag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "messageextradata", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "wxaTradeCommentScore", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "pkginfo", "", 8, false, e.class, null), com.tencent.mm.protobuf.j.d(0, "wadynamicpageinfo", "", 8, false, b.class, null), com.tencent.mm.protobuf.j.d(0, "waupdatablemsginfov3", "", 8, false, c.class, null), com.tencent.mm.protobuf.j.e(0, "appservicetype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "secflagforsinglepagemode", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "videopageinfo", "", 8, false, l.class, null), com.tencent.mm.protobuf.j.d(0, "nativeappinfo", "", 8, false, a.class, null), com.tencent.mm.protobuf.j.e(0, "disableforward", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showRelievedBuyFlag", "", 2, false, null)});
        this.f446328d = iAppendAttrs;
        super.set__serialName("WeAppInfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, 0, 0, 0, null, null, null, null, null, 0, null, 0, null, null, null, 0, 0, null, null, 0, 0});
    }

    public int A() {
        return super.getInteger(this.f446328d + 12);
    }

    public void B(String str) {
        super.set(this.f446328d + 1, str);
    }

    public void C(int i16) {
        super.set(this.f446328d + 20, Integer.valueOf(i16));
    }

    public void D(String str) {
        super.set(this.f446328d + 11, str);
    }

    public void E(a aVar) {
        super.set(this.f446328d + 19, aVar);
    }

    public void G(String str) {
        super.set(this.f446328d + 9, str);
    }

    public void H(e eVar) {
        super.set(this.f446328d + 13, eVar);
    }

    public void J(int i16) {
        super.set(this.f446328d + 21, Integer.valueOf(i16));
    }

    public void K(int i16) {
        super.set(this.f446328d + 4, Integer.valueOf(i16));
    }

    public void L(int i16) {
        super.set(this.f446328d + 10, Integer.valueOf(i16));
    }

    public void M(int i16) {
        super.set(this.f446328d + 2, Integer.valueOf(i16));
    }

    public void O(String str) {
        super.set(this.f446328d + 0, str);
    }

    public void P(int i16) {
        super.set(this.f446328d + 3, Integer.valueOf(i16));
    }

    public void Q(String str) {
        super.set(this.f446328d + 5, str);
    }

    public void R(String str) {
        super.set(this.f446328d + 8, str);
    }

    public void S(int i16) {
        super.set(this.f446328d + 12, Integer.valueOf(i16));
    }

    public String getAppId() {
        return super.getString(this.f446328d + 1);
    }

    public int getSubType() {
        return super.getInteger(this.f446328d + 4);
    }

    public int getType() {
        return super.getInteger(this.f446328d + 2);
    }

    public int k() {
        return super.getInteger(this.f446328d + 20);
    }

    public String m() {
        return super.getString(this.f446328d + 11);
    }

    public a o() {
        return (a) super.getCustom(this.f446328d + 19);
    }

    public String p() {
        return super.getString(this.f446328d + 9);
    }

    public e r() {
        return (e) super.getCustom(this.f446328d + 13);
    }

    public int s() {
        return super.getInteger(this.f446328d + 21);
    }

    public String t() {
        return super.getString(this.f446328d + 0);
    }

    public int u() {
        return super.getInteger(this.f446328d + 3);
    }

    public b w() {
        return (b) super.getCustom(this.f446328d + 14);
    }

    public c x() {
        return (c) super.getCustom(this.f446328d + 15);
    }

    public String y() {
        return super.getString(this.f446328d + 5);
    }

    public String z() {
        return super.getString(this.f446328d + 8);
    }
}
