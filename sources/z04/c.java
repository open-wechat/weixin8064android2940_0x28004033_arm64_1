package z04;

import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import oh5.l;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a */
    public static final c f440988a = new c();

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getSnsMediaDir", "com.tencent.mm.plugin.sns.util.SnsFilePathUtil");
        String str = q7.b("draft") + '/';
        if (!w6.k(str)) {
            m2.j("MicroMsg.SnsFilePathUtil", "create sns draft dir:" + str + " result:" + w6.v(str), null);
        }
        SnsMethodCalculate.markEndTimeMs("getSnsMediaDir", "com.tencent.mm.plugin.sns.util.SnsFilePathUtil");
        return str;
    }

    public final l b() {
        SnsMethodCalculate.markStartTimeMs("getSnsMediaPath", "com.tencent.mm.plugin.sns.util.SnsFilePathUtil");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = a();
        l lVar = new l(strA + "video_" + jCurrentTimeMillis + ".mp4", strA + "thumb_" + jCurrentTimeMillis + ResourcesUtils.JPG);
        SnsMethodCalculate.markEndTimeMs("getSnsMediaPath", "com.tencent.mm.plugin.sns.util.SnsFilePathUtil");
        return lVar;
    }
}
