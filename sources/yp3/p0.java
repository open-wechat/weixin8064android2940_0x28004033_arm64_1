package yp3;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class p0 extends gp3.j {

    /* renamed from: d, reason: collision with root package name */
    public final int f438383d;

    public p0() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "show_packet_name", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 2, false, null), com.tencent.mm.protobuf.j.e(0, "redDot", "", 2, false, null), com.tencent.mm.protobuf.j.d(0, "items", "", 8, true, e.class, null), com.tencent.mm.protobuf.j.e(0, "original_data", "", 1, false, null)});
        this.f438383d = iAppendAttrs;
        super.set__serialName("TipsDataForLiteApp");
        super.set__xmlPrefixTag("");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{"", 1, 0, new LinkedList(), ""});
    }

    public int k() {
        return super.getInteger(this.f438383d + 2);
    }

    public String m() {
        return super.getString(this.f438383d + 0);
    }

    public void o(LinkedList linkedList) {
        super.set(this.f438383d + 3, linkedList);
    }

    public void p(String str) {
        super.set(this.f438383d + 4, str);
    }

    public void r(int i16) {
        super.set(this.f438383d + 2, Integer.valueOf(i16));
    }

    public void s(int i16) {
        super.set(this.f438383d + 1, Integer.valueOf(i16));
    }

    public void t(String str) {
        super.set(this.f438383d + 0, str);
    }
}
