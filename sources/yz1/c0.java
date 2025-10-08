package yz1;

/* loaded from: classes7.dex */
public class c0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440653d;

    public c0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "time", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "remark", "", 1, false, null)});
        this.f440653d = iAppendAttrs;
        super.set__serialName("remark");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0L, ""});
    }

    public String k() {
        return super.getString(this.f440653d + 1);
    }

    public long m() {
        return super.getLong(this.f440653d + 0);
    }

    public void o(String str) {
        super.set(this.f440653d + 1, str);
    }

    public void p(long j16) {
        super.set(this.f440653d + 0, Long.valueOf(j16));
    }
}
