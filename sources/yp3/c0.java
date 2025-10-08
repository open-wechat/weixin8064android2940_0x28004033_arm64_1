package yp3;

import com.tencent.mm.plugin.setting.ui.setting.cg;
import com.tencent.mm.ui.widget.dialog.m3;

/* loaded from: classes14.dex */
public class c0 implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cg f438352a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f438353b;

    public c0(cg cgVar, m mVar) {
        this.f438352a = cgVar;
        this.f438353b = mVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.m3
    public void dismiss() {
        cg cgVar = this.f438352a;
        if (cgVar != null) {
            cgVar.a(this.f438353b.R);
        }
    }
}
