package yp3;

import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes9.dex */
public class i0 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f438367a;

    public i0(CheckBoxPreference checkBoxPreference) {
        this.f438367a = checkBoxPreference;
    }

    @Override // yp3.j0
    public boolean a() {
        CheckBoxPreference checkBoxPreference = this.f438367a;
        if (checkBoxPreference != null) {
            return checkBoxPreference.V();
        }
        return false;
    }

    @Override // yp3.j0
    public void b(boolean z16) {
        CheckBoxPreference checkBoxPreference = this.f438367a;
        if (checkBoxPreference != null) {
            checkBoxPreference.Z(z16);
        }
    }
}
