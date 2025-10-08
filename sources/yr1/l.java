package yr1;

import com.tencent.mm.plugin.datareport.sample.SampleUI;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class l implements tq1.a {
    public l(SampleUI sampleUI) {
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        if (ym5.l.c(str, "btn2_click")) {
            map.put("btn2_dynamicparams", "\u63a7\u4ef6\u52a8\u6001\u53c2\u6570");
        }
        return map;
    }
}
