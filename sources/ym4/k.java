package ym4;

/* loaded from: classes7.dex */
public class k extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f437859d;

    public k() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "from_username", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "card_id", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "from_scene", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "card_type", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "color", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "card_type_name", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "brand_name", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "card_ext", "", 1, false, null)});
        this.f437859d = iAppendAttrs;
        super.set__serialName("carditem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, 0, 0, null, null, null, null});
    }

    public String k() {
        return super.getString(this.f437859d + 6);
    }
}
