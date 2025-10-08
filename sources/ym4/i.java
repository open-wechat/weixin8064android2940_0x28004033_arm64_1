package ym4;

/* loaded from: classes6.dex */
public class i extends gp3.j {

    /* renamed from: d */
    public final int f437857d;

    public i() {
        int iAppendAttrs = appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "totallen", "", 3, false, null), com.tencent.mm.protobuf.j.e(0, "attachid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "cdnattachurl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "aeskey", "", 1, false, null)});
        this.f437857d = iAppendAttrs;
        set__serialName("BaseAppAttach");
        set__xmlPrefixTag("");
        set__trim(true);
        replaceDefault(iAppendAttrs, new Object[]{0L, "", "", ""});
    }
}
