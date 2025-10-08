package ym4;

/* loaded from: classes6.dex */
public class h extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f437856d;

    public h() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "shareUrlOriginal", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "shareUrlOpen", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "jsAppId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "publisherId", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "publisherReqId", "", 1, false, null)});
        this.f437856d = iAppendAttrs;
        super.set__serialName("AppMsgWebViewShared");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", "", "", "", ""});
    }

    public String k() {
        return super.getString(this.f437856d + 2);
    }

    public String m() {
        return super.getString(this.f437856d + 1);
    }

    public String o() {
        return super.getString(this.f437856d + 0);
    }
}
