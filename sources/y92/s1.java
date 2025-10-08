package y92;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ z1 f433183d;

    public s1(z1 z1Var) {
        this.f433183d = z1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        int length = string.length();
        boolean z16 = 46 <= length && length < 50;
        z1 z1Var = this.f433183d;
        if (z16) {
            v72.m1 m1Var = z1Var.K;
            if (m1Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var.f379868r.setVisibility(0);
            v72.m1 m1Var2 = z1Var.K;
            if (m1Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var2.f379868r.setText(String.valueOf(50 - string.length()));
            v72.m1 m1Var3 = z1Var.K;
            if (m1Var3 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var3.f379868r.setTextColor(z1Var.f111497e.getResources().getColor(R.color.FG_2));
        } else if (string.length() > 50) {
            v72.m1 m1Var4 = z1Var.K;
            if (m1Var4 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var4.f379868r.setVisibility(0);
            v72.m1 m1Var5 = z1Var.K;
            if (m1Var5 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var5.f379868r.setText(String.valueOf(50 - string.length()));
            v72.m1 m1Var6 = z1Var.K;
            if (m1Var6 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var6.f379868r.setTextColor(z1Var.f111497e.getResources().getColor(R.color.Red_100));
        } else {
            v72.m1 m1Var7 = z1Var.K;
            if (m1Var7 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var7.f379868r.setVisibility(8);
        }
        if (z1Var.R()) {
            v72.m1 m1Var8 = z1Var.K;
            if (m1Var8 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            m1Var8.f379854d.setAlpha(1.0f);
            v72.m1 m1Var9 = z1Var.K;
            if (m1Var9 != null) {
                m1Var9.f379854d.setEnabled(true);
                return;
            } else {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
        }
        v72.m1 m1Var10 = z1Var.K;
        if (m1Var10 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        m1Var10.f379854d.setAlpha(0.5f);
        v72.m1 m1Var11 = z1Var.K;
        if (m1Var11 != null) {
            m1Var11.f379854d.setEnabled(false);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
