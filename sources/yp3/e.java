package yp3;

import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;

/* loaded from: classes9.dex */
public class e extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f438356d;

    public e() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, DownloadInfo.PRIORITY, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "wording", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "swiperId", "", 1, false, null), com.tencent.mm.protobuf.j.d(0, "check_type", "", 8, false, np3.a.class, null), com.tencent.mm.protobuf.j.e(0, "installed", "", 2, false, null)});
        this.f438356d = iAppendAttrs;
        super.set__serialName("items");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", new np3.a(), 0});
    }

    public void k(np3.a aVar) {
        super.set(this.f438356d + 3, aVar);
    }

    public void m(int i16) {
        super.set(this.f438356d + 4, Integer.valueOf(i16));
    }

    public void o(int i16) {
        super.set(this.f438356d + 0, Integer.valueOf(i16));
    }

    public void p(String str) {
        super.set(this.f438356d + 2, str);
    }

    public void r(String str) {
        super.set(this.f438356d + 1, str);
    }
}
