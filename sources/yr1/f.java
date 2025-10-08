package yr1;

import com.tencent.mm.plugin.datareport.sample.SampleUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes.dex */
public class f implements oq1.b {
    public f(SampleUI sampleUI) {
    }

    @Override // oq1.b
    public void a(long j16, String str, Map map) {
        m2.e("Amoeba.SampleUI", "[onEventOccur] eventId : " + str + ", params : " + map, null);
    }
}
