package zl4;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;

/* loaded from: classes13.dex */
public final class m {

    /* renamed from: a */
    public final WXRTEditText f446219a;

    public m(t tVar, LinearLayout intervalLayout, int i16) {
        kotlin.jvm.internal.o.g(intervalLayout, "intervalLayout");
        WXRTEditText wXRTEditText = (WXRTEditText) intervalLayout.findViewById(R.id.azn);
        wXRTEditText.setEditTextType(2);
        wXRTEditText.f177919p1 = i16;
        tVar.f446193d.k(wXRTEditText);
        wXRTEditText.F = tVar;
        this.f446219a = wXRTEditText;
    }
}
