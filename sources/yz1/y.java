package yz1;

/* loaded from: classes7.dex */
public class y extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440679d;

    public y() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "noteauthor", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "noteeditor", "", 1, false, null)});
        this.f440679d = iAppendAttrs;
        super.set__serialName("noteinfo");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", ""});
    }

    public String k() {
        return super.getString(this.f440679d + 0);
    }

    public String m() {
        return super.getString(this.f440679d + 1);
    }

    public void o(String str) {
        super.set(this.f440679d + 0, str);
    }

    public void p(String str) {
        super.set(this.f440679d + 1, str);
    }
}
