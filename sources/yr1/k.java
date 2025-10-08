package yr1;

import android.view.View;
import com.tencent.mm.plugin.datareport.sample.SampleUI;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class k implements tq1.a {
    public k(SampleUI sampleUI) {
    }

    @Override // tq1.a
    public boolean a(Object obj, String str, int i16) {
        return (obj instanceof View) && ym5.l.c(str, "view_clk") && i16 == 24184;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        if (ym5.l.c(str, "dr_click1")) {
            map.put("btn1_dynamicparams", "\u63a7\u4ef6\u52a8\u6001\u53c2\u6570");
        }
        return map;
    }
}
