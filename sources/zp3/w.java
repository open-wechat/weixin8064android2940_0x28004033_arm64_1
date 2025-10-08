package zp3;

import android.widget.TextView;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class w extends l {

    /* renamed from: e, reason: collision with root package name */
    public boolean f446785e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f446786f;

    /* renamed from: g, reason: collision with root package name */
    public MMSwitchBtn f446787g;

    /* renamed from: h, reason: collision with root package name */
    public di5.l f446788h;

    /* renamed from: i, reason: collision with root package name */
    public String f446789i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f446790j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String key, boolean z16) {
        super(key);
        kotlin.jvm.internal.o.g(key, "key");
        this.f446785e = z16;
        this.f446789i = "";
        this.f446790j = true;
    }

    public final void b(boolean z16) {
        this.f446785e = z16;
        c();
    }

    public final void c() {
        TextView textView = this.f446786f;
        if (textView != null) {
            textView.setText(this.f446789i);
        }
        MMSwitchBtn mMSwitchBtn = this.f446787g;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(this.f446785e);
        }
        MMSwitchBtn mMSwitchBtn2 = this.f446787g;
        if (mMSwitchBtn2 != null) {
            mMSwitchBtn2.setSwitchListener(new v(this));
        }
        MMSwitchBtn mMSwitchBtn3 = this.f446787g;
        if (mMSwitchBtn3 == null) {
            return;
        }
        mMSwitchBtn3.setEnabled(this.f446790j);
    }
}
