package zo0;

import android.content.Context;
import android.view.View;

/* loaded from: classes12.dex */
public abstract class a extends t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void setAnimStyleState$plugin_mj_template_release(dq0.e textMaterialUiState) {
        kotlin.jvm.internal.o.g(textMaterialUiState, "textMaterialUiState");
        View stylePageView = getStylePageView();
        gq0.i0 i0Var = stylePageView instanceof gq0.i0 ? (gq0.i0) stylePageView : null;
        if (i0Var != null) {
            i0Var.setAnimStyleState$plugin_mj_template_release(textMaterialUiState);
        }
    }

    public final void setColorStyleState$plugin_mj_template_release(dq0.e textMaterialUiState) {
        kotlin.jvm.internal.o.g(textMaterialUiState, "textMaterialUiState");
        View stylePageView = getStylePageView();
        gq0.i0 i0Var = stylePageView instanceof gq0.i0 ? (gq0.i0) stylePageView : null;
        if (i0Var != null) {
            i0Var.setColorStyleState$plugin_mj_template_release(textMaterialUiState);
        }
    }

    public final void setFontStyleState$plugin_mj_template_release(dq0.e textMaterialUiState) {
        kotlin.jvm.internal.o.g(textMaterialUiState, "textMaterialUiState");
        View stylePageView = getStylePageView();
        gq0.i0 i0Var = stylePageView instanceof gq0.i0 ? (gq0.i0) stylePageView : null;
        if (i0Var != null) {
            i0Var.setFontStyleState(textMaterialUiState);
        }
    }

    public final void setSelectedCallback$plugin_mj_template_release(gq0.d0 textStyleCallback) {
        kotlin.jvm.internal.o.g(textStyleCallback, "textStyleCallback");
        View stylePageView = getStylePageView();
        gq0.i0 i0Var = stylePageView instanceof gq0.i0 ? (gq0.i0) stylePageView : null;
        if (i0Var == null) {
            return;
        }
        i0Var.setSelectedTextStyleCallback(textStyleCallback);
    }

    public final void setTextStyleState$plugin_mj_template_release(dq0.e textMaterialUiState) {
        kotlin.jvm.internal.o.g(textMaterialUiState, "textMaterialUiState");
        View stylePageView = getStylePageView();
        gq0.i0 i0Var = stylePageView instanceof gq0.i0 ? (gq0.i0) stylePageView : null;
        if (i0Var != null) {
            i0Var.setTextStyleState(textMaterialUiState);
        }
    }
}
