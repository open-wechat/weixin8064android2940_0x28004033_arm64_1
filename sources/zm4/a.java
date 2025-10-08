package zm4;

import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d */
    public final int f446325d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "appnamemultilanguagekey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourcename", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "sourceiconurl", "", 1, false, null)});
        this.f446325d = iAppendAttrs;
        super.set__serialName("NativeInfoApp");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, null, null, null});
    }

    public String getSourceName() {
        return super.getString(this.f446325d + 2);
    }

    public String k() {
        return super.getString(this.f446325d + 3);
    }

    public void m(String str) {
        super.set(this.f446325d + 1, str);
    }

    public void o(String str) {
        super.set(this.f446325d + 3, str);
    }

    public void p(String str) {
        super.set(this.f446325d + 2, str);
    }

    public void r(int i16) {
        super.set(this.f446325d + 0, Integer.valueOf(i16));
    }
}
