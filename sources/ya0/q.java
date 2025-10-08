package ya0;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;
import r53.b4;

/* loaded from: classes.dex */
public class q implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) throws JSONException {
        if (map != null) {
            boolean z16 = x8.D1((String) map.get(".sysmsg.mmsearch_reddot_new.reddot_type"), 0) == 9;
            if (((wb3.v) ((f60.v) n0.c(f60.v.class))).sa() && !z16) {
                m2.s("MicroMsg.NewLife.FtsRedPointNewXmlReceiver", "onNewXmlReceived: showNewK1KEntry ,return ", null);
            } else {
                if (str == null || !str.equals("mmsearch_reddot_new")) {
                    return;
                }
                ((g94.m) n0.c(g94.m.class)).aa().n(map, "");
            }
        }
    }
}
