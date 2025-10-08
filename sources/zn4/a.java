package zn4;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gp3.j;

/* loaded from: classes7.dex */
public class a extends j {

    /* renamed from: d */
    public final int f446390d;

    public a() {
        int iAppendAttrs = super.appendAttrs(new com.tencent.mm.protobuf.j[]{com.tencent.mm.protobuf.j.e(0, "appid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, WxaLiteAppInfo.KEY_PAGE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "timeout", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "uuid", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "forceShow", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "syncEscape", "", 1, false, null), com.tencent.mm.protobuf.j.e(0, "escapeChoise", "", 2, false, null)});
        this.f446390d = iAppendAttrs;
        super.set__serialName("CommonLiteAppGuidance");
        super.set__xmlPrefixTag("sysmsg");
        super.set__trim(true);
        super.replaceDefault(iAppendAttrs, new Object[]{null, null, null, null, null, null, null, 0});
    }

    public String getAppid() {
        return super.getString(this.f446390d + 0);
    }

    public int k() {
        return super.getInteger(this.f446390d + 7);
    }

    public String m() {
        return super.getString(this.f446390d + 1);
    }

    public String o() {
        return super.getString(this.f446390d + 5);
    }

    public String p() {
        return super.getString(this.f446390d + 6);
    }

    public String r() {
        return super.getString(this.f446390d + 3);
    }
}
