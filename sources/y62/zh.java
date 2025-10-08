package y62;

import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class zh implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f432348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ti f432349e;

    public zh(kotlin.jvm.internal.c0 c0Var, ti tiVar) {
        this.f432348d = c0Var;
        this.f432349e = tiVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        LiveBottomSheetPanel liveBottomSheetPanel;
        if (this.f432348d.f292771d || (liveBottomSheetPanel = this.f432349e.f431808p) == null) {
            return;
        }
        liveBottomSheetPanel.f();
    }
}
