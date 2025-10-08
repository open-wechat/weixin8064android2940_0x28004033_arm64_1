package ym4;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public class f extends gp3.j {

    /* renamed from: d */
    public final int f437855d;

    public f() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "itemshowtype", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "coverpicimageurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "coverpicwidth", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "coverpicheight", "", 5, false, null), com.tencent.mm.protobuf.j.e(0, "piccount", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "showsourceinfo", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "isfindercontact", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "duration", "", 2, false, null)});
        this.f437855d = iAppendAttrs;
        super.set__serialName("AppMsgReaderShared");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Float fValueOf = Float.valueOf(0.0f);
        super.replaceDefault(iAppendAttrs, new Object[]{-1, "", fValueOf, fValueOf, 0, 0, "0", -1});
    }

    public void A(int i16) {
        super.set(this.f437855d + 0, Integer.valueOf(i16));
    }

    public void B(int i16) {
        super.set(this.f437855d + 4, Integer.valueOf(i16));
    }

    @Override // gp3.k
    public boolean checkValueSkip(String fieldSerializeName, Object obj, boolean z16) {
        o.g(fieldSerializeName, "fieldSerializeName");
        if (o.b(fieldSerializeName, "itemshowtype") || o.b(fieldSerializeName, "showsourceinfo")) {
            return false;
        }
        return super.checkValueSkip(fieldSerializeName, obj, z16);
    }

    public float k() {
        return super.getFloat(this.f437855d + 3);
    }

    public String m() {
        return super.getString(this.f437855d + 1);
    }

    public float o() {
        return super.getFloat(this.f437855d + 2);
    }

    public int p() {
        return super.getInteger(this.f437855d + 7);
    }

    public int r() {
        return super.getInteger(this.f437855d + 0);
    }

    public int s() {
        return super.getInteger(this.f437855d + 4);
    }

    public String t() {
        return super.getString(this.f437855d + 6);
    }

    public void u(float f16) {
        super.set(this.f437855d + 3, Float.valueOf(f16));
    }

    public void w(String str) {
        super.set(this.f437855d + 1, str);
    }

    public void x(float f16) {
        super.set(this.f437855d + 2, Float.valueOf(f16));
    }

    public void y(int i16) {
        super.set(this.f437855d + 7, Integer.valueOf(i16));
    }

    public void z(String str) {
        super.set(this.f437855d + 6, str);
    }
}
