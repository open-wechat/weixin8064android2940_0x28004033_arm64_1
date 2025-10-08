package yf3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.OpenIMKefuProfileSettingUI;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.widget.dialog.a;

/* loaded from: classes4.dex */
public final class z9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f436145d;

    /* renamed from: e */
    public final /* synthetic */ CheckBoxPreference f436146e;

    /* renamed from: f */
    public final /* synthetic */ OpenIMKefuProfileSettingUI f436147f;

    /* renamed from: g */
    public final /* synthetic */ String f436148g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(com.tencent.mm.ui.widget.dialog.r3 r3Var, CheckBoxPreference checkBoxPreference, OpenIMKefuProfileSettingUI openIMKefuProfileSettingUI, String str) {
        super(1);
        this.f436145d = r3Var;
        this.f436146e = checkBoxPreference;
        this.f436147f = openIMKefuProfileSettingUI;
        this.f436148g = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        this.f436145d.hide();
        CheckBoxPreference checkBoxPreference = this.f436146e;
        if (zBooleanValue) {
            String str = this.f436148g;
            nx0.g0 g0VarB = nx0.n0.b(str);
            if (g0VarB != null) {
                g0VarB.field_needReport = checkBoxPreference.V();
                g0VarB.field_hasSetReport = true;
                nx0.n0.c(g0VarB);
                if (Boolean.valueOf(g0VarB.field_needReport).booleanValue()) {
                    ox0.j1 j1Var = ox0.j1.f322901a;
                    kotlin.jvm.internal.o.d(str);
                    String field_locationType = g0VarB.field_locationType;
                    kotlin.jvm.internal.o.f(field_locationType, "field_locationType");
                    ox0.j1.b(j1Var, str, field_locationType, 3, null, 8, null);
                }
            }
        } else {
            checkBoxPreference.Z(!checkBoxPreference.V());
            OpenIMKefuProfileSettingUI openIMKefuProfileSettingUI = this.f436147f;
            AppCompatActivity context = openIMKefuProfileSettingUI.getContext();
            a aVar = new a();
            aVar.f198335s = openIMKefuProfileSettingUI.getContext().getString(R.string.g0f);
            aVar.f198338v = openIMKefuProfileSettingUI.getContext().getString(R.string.g0e);
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
        }
        return oh5.f0.f319900a;
    }
}
