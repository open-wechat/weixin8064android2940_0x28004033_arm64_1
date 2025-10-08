package yp3;

import com.tencent.mm.plugin.setting.ui.setting.cg;
import com.tencent.mm.ui.widget.dialog.m3;

/* loaded from: classes14.dex */
public class g0 implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cg f438363a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f438364b;

    public g0(cg cgVar, m mVar) {
        this.f438363a = cgVar;
        this.f438364b = mVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        this.f438363a.a(this.f438364b.R);
    }
}
