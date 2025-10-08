package yr1;

import com.tencent.mm.plugin.datareport.sample.SampleUI;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class j implements tq1.a {
    public j(SampleUI sampleUI) {
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        if (ym5.l.c(str, "page_in")) {
            map.put("sampleui_dynamicparams", "\u9875\u9762\u52a8\u6001\u53c2\u6570");
        }
        return map;
    }
}
