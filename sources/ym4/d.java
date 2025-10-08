package ym4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

/* loaded from: classes7.dex */
public class d extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f437853d;

    public d() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "tid", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "desc", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "iconUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "secondUrl", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "pageType", "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "setKey", "", 1, false, null)});
        this.f437853d = iAppendAttrs;
        super.set__serialName("AppMsgEmoticonPageShared");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{0, "", "", "", "", 0, ""});
    }

    public String getIconUrl() {
        return super.getString(this.f437853d + 3);
    }

    public String k() {
        return super.getString(this.f437853d + 6);
    }

    public void m(String str) {
        super.set(this.f437853d + 2, str);
    }

    public void o(String str) {
        super.set(this.f437853d + 3, str);
    }

    public void p(int i16) {
        super.set(this.f437853d + 5, Integer.valueOf(i16));
    }

    public void r(String str) {
        super.set(this.f437853d + 4, str);
    }

    public void s(String str) {
        super.set(this.f437853d + 6, str);
    }

    public void t(int i16) {
        super.set(this.f437853d + 0, Integer.valueOf(i16));
    }

    public void u(String str) {
        super.set(this.f437853d + 1, str);
    }
}
