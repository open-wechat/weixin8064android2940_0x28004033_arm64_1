package yz1;

/* loaded from: classes7.dex */
public class j extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440664d;

    public j() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "content", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "excerptkey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "excerpturl", "", 1, false, null)});
        this.f440664d = iAppendAttrs;
        super.set__serialName("excerptitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", ""});
    }

    public String getContent() {
        return super.getString(this.f440664d + 0);
    }

    public String k() {
        return super.getString(this.f440664d + 1);
    }

    public String m() {
        return super.getString(this.f440664d + 2);
    }

    public void o(String str) {
        super.set(this.f440664d + 0, str);
    }

    public void p(String str) {
        super.set(this.f440664d + 1, str);
    }

    public void r(String str) {
        super.set(this.f440664d + 2, str);
    }
}
