package yz1;

/* loaded from: classes7.dex */
public class i extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440663d;

    public i() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.a(0, "sourcetype", "", 2, false, null), com.tencent.mm.protobuf.j.a(0, "sourceid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "fromusr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "tousr", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "realchatname", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "msgid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "eventid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "link", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "brandid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "hashusername", "", 1, false, null)});
        this.f440663d = iAppendAttrs;
        super.set__serialName("dataitemsource");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", "", "", "", "", "", "", "", ""});
    }

    public void A(String str) {
        super.set(this.f440663d + 5, str);
    }

    public void B(String str) {
        super.set(this.f440663d + 4, str);
    }

    public void C(String str) {
        super.set(this.f440663d + 1, str);
    }

    public void D(int i16) {
        super.set(this.f440663d + 0, Integer.valueOf(i16));
    }

    public void E(String str) {
        super.set(this.f440663d + 3, str);
    }

    public String getAppId() {
        return super.getString(this.f440663d + 7);
    }

    public String getLink() {
        return super.getString(this.f440663d + 8);
    }

    public String getMsgId() {
        return super.getString(this.f440663d + 5);
    }

    public String getSourceId() {
        return super.getString(this.f440663d + 1);
    }

    public int getSourceType() {
        return super.getInteger(this.f440663d + 0);
    }

    public String k() {
        return super.getString(this.f440663d + 9);
    }

    public String m() {
        return super.getString(this.f440663d + 6);
    }

    public String o() {
        return super.getString(this.f440663d + 2);
    }

    public String p() {
        return super.getString(this.f440663d + 10);
    }

    public String r() {
        return super.getString(this.f440663d + 4);
    }

    public String s() {
        return super.getString(this.f440663d + 3);
    }

    public void t(String str) {
        super.set(this.f440663d + 7, str);
    }

    public void u(String str) {
        super.set(this.f440663d + 9, str);
    }

    public void w(String str) {
        super.set(this.f440663d + 6, str);
    }

    public void x(String str) {
        super.set(this.f440663d + 2, str);
    }

    public void y(String str) {
        super.set(this.f440663d + 10, str);
    }

    public void z(String str) {
        super.set(this.f440663d + 8, str);
    }
}
