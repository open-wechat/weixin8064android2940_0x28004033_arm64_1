package yr1;

import android.widget.ScrollView;
import com.tencent.mm.plugin.datareport.sample.ScrollSampleUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public class r implements tw4.i {
    public r(ScrollSampleUI scrollSampleUI) {
    }

    @Override // tw4.i
    public void a(ScrollView scrollView, int i16, int i17, int i18, int i19) {
        m2.e("Amoeba.ScrollSampleUI", "onScrollChange", null);
    }
}
