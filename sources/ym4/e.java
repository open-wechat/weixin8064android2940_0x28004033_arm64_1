package ym4;

/* loaded from: classes6.dex */
public class e extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f437854d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "packageflag", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "packageid", "", 1, false, null)});
        this.f437854d = iAppendAttrs;
        super.set__serialName("AppMsgEmoticonShared");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, ""});
    }

    public String k() {
        return super.getString(this.f437854d + 1);
    }

    public void m(int i16) {
        super.set(this.f437854d + 0, Integer.valueOf(i16));
    }

    public void o(String str) {
        super.set(this.f437854d + 1, str);
    }
}
