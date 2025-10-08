package ym4;

/* loaded from: classes7.dex */
public class b extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f437852d;

    public b() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "designeruin", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "designername", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "designerrediretcturl", "", 1, false, null)});
        this.f437852d = iAppendAttrs;
        super.set__serialName("AppMsgDesignerShared");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", ""});
    }

    public String k() {
        return super.getString(this.f437852d + 1);
    }

    public String m() {
        return super.getString(this.f437852d + 2);
    }

    public int o() {
        return super.getInteger(this.f437852d + 0);
    }

    public void p(String str) {
        super.set(this.f437852d + 1, str);
    }

    public void r(String str) {
        super.set(this.f437852d + 2, str);
    }

    public void s(int i16) {
        super.set(this.f437852d + 0, Integer.valueOf(i16));
    }
}
