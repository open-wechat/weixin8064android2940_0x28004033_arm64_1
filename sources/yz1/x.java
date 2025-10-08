package yz1;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class x extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440678d;

    public x() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "mvObjectId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvNonceId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvCoverUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mvMakerFinderNickname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "singerName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "albumName", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "musicGenre", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "issueDate", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "identification", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "musicDuration", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "musicOperationUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "mid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appIdForSourceDisplay", "", 1, false, null)});
        this.f440678d = iAppendAttrs;
        super.set__serialName("musicShareItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", "", "", "", 0L, "", 0, "", "", "", ""});
    }

    public String A() {
        return super.getString(this.f440678d + 0);
    }

    public String B() {
        return super.getString(this.f440678d + 4);
    }

    public void C(String str) {
        super.set(this.f440678d + 5, str);
    }

    public void D(String str) {
        super.set(this.f440678d + 13, str);
    }

    public void E(String str) {
        super.set(this.f440678d + 10, str);
    }

    public void G(String str) {
        super.set(this.f440678d + 8, str);
    }

    public void H(long j16) {
        super.set(this.f440678d + 7, Long.valueOf(j16));
    }

    public void J(String str) {
        super.set(this.f440678d + 12, str);
    }

    public void K(int i16) {
        super.set(this.f440678d + 9, Integer.valueOf(i16));
    }

    public void L(String str) {
        super.set(this.f440678d + 6, str);
    }

    public void M(String str) {
        super.set(this.f440678d + 11, str);
    }

    public void O(String str) {
        super.set(this.f440678d + 2, str);
    }

    public void P(String str) {
        super.set(this.f440678d + 3, str);
    }

    public void Q(String str) {
        super.set(this.f440678d + 1, str);
    }

    public void R(String str) {
        super.set(this.f440678d + 0, str);
    }

    public void S(String str) {
        super.set(this.f440678d + 4, str);
    }

    public String k() {
        return super.getString(this.f440678d + 5);
    }

    public String m() {
        return super.getString(this.f440678d + 13);
    }

    public String o() {
        return super.getString(this.f440678d + 10);
    }

    public String p() {
        return super.getString(this.f440678d + 8);
    }

    @Override // gp3.k
    public boolean processXmlValueUseCData(Object value, String tagName, String itemTagName, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(tagName, "tagName");
        kotlin.jvm.internal.o.g(itemTagName, "itemTagName");
        if (kotlin.jvm.internal.o.b(tagName, TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO) || kotlin.jvm.internal.o.b(tagName, "identification")) {
            return true;
        }
        return super.processXmlValueUseCData(value, tagName, itemTagName, z16);
    }

    public long r() {
        return super.getLong(this.f440678d + 7);
    }

    public String s() {
        return super.getString(this.f440678d + 12);
    }

    public int t() {
        return super.getInteger(this.f440678d + 9);
    }

    public String u() {
        return super.getString(this.f440678d + 6);
    }

    public String w() {
        return super.getString(this.f440678d + 11);
    }

    public String x() {
        return super.getString(this.f440678d + 2);
    }

    public String y() {
        return super.getString(this.f440678d + 3);
    }

    public String z() {
        return super.getString(this.f440678d + 1);
    }
}
