package yz1;

/* loaded from: classes7.dex */
public class g0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440660d;

    public g0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "listenItem", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "listenId", "", 1, false, null)});
        this.f440660d = iAppendAttrs;
        super.set__serialName("tingListenItem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", ""});
    }

    public String getListenId() {
        return super.getString(this.f440660d + 2);
    }

    public String k() {
        return super.getString(this.f440660d + 1);
    }

    public int m() {
        return super.getInteger(this.f440660d + 0);
    }

    public void o(String str) {
        super.set(this.f440660d + 2, str);
    }

    public void p(String str) {
        super.set(this.f440660d + 1, str);
    }

    public void r(int i16) {
        super.set(this.f440660d + 0, Integer.valueOf(i16));
    }
}
