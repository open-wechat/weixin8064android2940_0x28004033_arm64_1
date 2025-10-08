package yz1;

/* loaded from: classes7.dex */
public class n extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f440669d;

    public n() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "activityKey", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverMaskImageURL", "", 1, false, null)});
        this.f440669d = iAppendAttrs;
        super.set__serialName("instantDiscountActivityExtra");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null});
    }

    public String k() {
        return super.getString(this.f440669d + 0);
    }

    public String m() {
        return super.getString(this.f440669d + 1);
    }

    public void o(String str) {
        super.set(this.f440669d + 0, str);
    }

    public void p(String str) {
        super.set(this.f440669d + 1, str);
    }
}
