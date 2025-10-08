package yn4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import g73.d;
import gp3.j;

/* loaded from: classes6.dex */
public class a extends j {

    /* renamed from: d */
    public final int f437920d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.d(0, "simplemsginfo", "", 8, false, d.class, null), com.tencent.mm.protobuf.j.e(0, "isfunctiontips", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "isTop", "", 7, false, null), com.tencent.mm.protobuf.j.e(0, "isBottom", "", 7, false, null)});
        this.f437920d = iAppendAttrs;
        super.set__serialName("sharepreviewsimplemsgitem");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        Boolean bool = Boolean.FALSE;
        super.replaceDefault(iAppendAttrs, new Object[]{null, bool, 0, null, bool, bool});
    }

    public int getScene() {
        return super.getInteger(this.f437920d + 2);
    }

    public String getTitle() {
        return super.getString(this.f437920d + 3);
    }

    public d k() {
        return (d) super.getCustom(this.f437920d + 0);
    }

    public boolean m() {
        return super.getBoolean(this.f437920d + 5);
    }

    public boolean o() {
        return super.getBoolean(this.f437920d + 1);
    }

    public boolean p() {
        return super.getBoolean(this.f437920d + 4);
    }

    public void r(boolean z16) {
        super.set(this.f437920d + 5, Boolean.valueOf(z16));
    }

    public void s(boolean z16) {
        super.set(this.f437920d + 1, Boolean.valueOf(z16));
    }

    public void t(int i16) {
        super.set(this.f437920d + 2, Integer.valueOf(i16));
    }

    public void u(d dVar) {
        super.set(this.f437920d + 0, dVar);
    }

    public void w(String str) {
        super.set(this.f437920d + 3, str);
    }

    public void x(boolean z16) {
        super.set(this.f437920d + 4, Boolean.valueOf(z16));
    }
}
