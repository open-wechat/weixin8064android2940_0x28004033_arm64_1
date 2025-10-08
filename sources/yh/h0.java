package yh;

import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes11.dex */
public class h0 {
    public final String a() {
        String str = (String) MMBugReportContents.f50582k.f50787p.c(false);
        return str != null ? str.replace(',', ';') : "";
    }

    public final int b(String str) {
        if (str.equalsIgnoreCase(a3.f181961b)) {
            return 1033;
        }
        if (str.equalsIgnoreCase(a3.f181961b + ":tools")) {
            return 1187;
        }
        if (str.equalsIgnoreCase(a3.f181961b + ":push")) {
            return 1189;
        }
        if (str.startsWith(a3.f181961b + ":appbrand")) {
            return 1190;
        }
        return com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX;
    }

    public final int c(String str) {
        if (str.endsWith("SnsTimeLineUI")) {
            return 0;
        }
        if (str.endsWith("ChattingUIFragment") || str.endsWith("ChattingUI")) {
            return 20;
        }
        if (str.endsWith("MainUI")) {
            return 40;
        }
        if (str.endsWith("FinderHomeUI") || str.endsWith("FinderHomeAffinityUI")) {
            return 100;
        }
        if (str.endsWith("FinderProfileUI")) {
            return 120;
        }
        if (str.endsWith("FinderTimelineLbsUI")) {
            return 140;
        }
        return str.endsWith("AddressUI") ? 160 : -1;
    }

    public final int d(String str) {
        if (str.equalsIgnoreCase(a3.f181961b)) {
            return 1192;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.f181961b);
        sb6.append(":tools");
        return str.equalsIgnoreCase(sb6.toString()) ? com.tencent.mm.plugin.appbrand.jsapi.profile.p.CTRL_INDEX : com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX;
    }
}
