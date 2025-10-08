package yz1;

/* loaded from: classes14.dex */
public class r extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440673d;

    public r() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "topic", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "topicType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "fromFeedId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "patMusicId", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, oa.b.LOCATION, "", 8, false, t.class, null), com.tencent.mm.protobuf.j.d(0, "event", "", 8, false, q.class, null), com.tencent.mm.protobuf.j.d(0, "templateItem", "", 8, false, u.class, null)});
        this.f440673d = iAppendAttrs;
        super.set__serialName("finderTopic");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 0, "", "", "", "", null, null, null});
    }

    public void A(t tVar) {
        super.set(this.f440673d + 6, tVar);
    }

    public void B(String str) {
        super.set(this.f440673d + 5, str);
    }

    public void C(u uVar) {
        super.set(this.f440673d + 8, uVar);
    }

    public void D(String str) {
        super.set(this.f440673d + 0, str);
    }

    public void E(int i16) {
        super.set(this.f440673d + 1, Integer.valueOf(i16));
    }

    public String getIconUrl() {
        return super.getString(this.f440673d + 3);
    }

    public String k() {
        return super.getString(this.f440673d + 4);
    }

    public q m() {
        return (q) super.getCustom(this.f440673d + 7);
    }

    public String o() {
        return super.getString(this.f440673d + 2);
    }

    public t p() {
        return (t) super.getCustom(this.f440673d + 6);
    }

    public String r() {
        return super.getString(this.f440673d + 5);
    }

    public u s() {
        return (u) super.getCustom(this.f440673d + 8);
    }

    public String t() {
        return super.getString(this.f440673d + 0);
    }

    public int u() {
        return super.getInteger(this.f440673d + 1);
    }

    public void w(String str) {
        super.set(this.f440673d + 4, str);
    }

    public void x(q qVar) {
        super.set(this.f440673d + 7, qVar);
    }

    public void y(String str) {
        super.set(this.f440673d + 2, str);
    }

    public void z(String str) {
        super.set(this.f440673d + 3, str);
    }
}
