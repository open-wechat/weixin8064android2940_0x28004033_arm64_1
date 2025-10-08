package y92;

import android.content.Context;
import android.content.res.Resources;
import android.text.InputFilter;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class f1 extends com.tencent.mm.plugin.finder.live.widget.h0 {

    /* renamed from: i, reason: collision with root package name */
    public final tb2.e f433006i;

    /* renamed from: m, reason: collision with root package name */
    public final wa2.o0 f433007m;

    /* renamed from: n, reason: collision with root package name */
    public MMEditText f433008n;

    /* renamed from: o, reason: collision with root package name */
    public Button f433009o;

    /* renamed from: p, reason: collision with root package name */
    public String f433010p;

    /* renamed from: q, reason: collision with root package name */
    public l92.a f433011q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context, tb2.e buContext, wa2.o0 server) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(server, "server");
        this.f433006i = buContext;
        this.f433007m = server;
        this.f433010p = "";
        z0 z0Var = new z0();
        e1 e1Var = new e1();
        MMEditText mMEditText = this.f433008n;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        mMEditText.setFilters(new InputFilter[]{z0Var, e1Var});
        MMEditText mMEditText2 = this.f433008n;
        if (mMEditText2 != null) {
            mMEditText2.addTextChangedListener(new y0(this));
        } else {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return g();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dkq;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.jz6);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.d6q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f433008n = (MMEditText) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.c9z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        this.f433009o = button;
        button.setOnClickListener(new d1(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.h0, com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        MMEditText mMEditText = this.f433008n;
        if (mMEditText != null) {
            mMEditText.setText("");
        } else {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.h0
    public EditText w() {
        MMEditText mMEditText = this.f433008n;
        if (mMEditText != null) {
            return mMEditText;
        }
        kotlin.jvm.internal.o.o("editText");
        throw null;
    }

    public final void x(String str) {
        if (str.length() <= 0 || kotlin.jvm.internal.o.b(this.f433010p, str)) {
            Button button = this.f433009o;
            if (button != null) {
                button.setEnabled(false);
                return;
            } else {
                kotlin.jvm.internal.o.o("confirmBtn");
                throw null;
            }
        }
        Button button2 = this.f433009o;
        if (button2 != null) {
            button2.setEnabled(true);
        } else {
            kotlin.jvm.internal.o.o("confirmBtn");
            throw null;
        }
    }

    public final void y(l92.a aVar, String tagText) {
        kotlin.jvm.internal.o.g(tagText, "tagText");
        u();
        this.f433011q = aVar;
        this.f433010p = tagText;
        MMEditText mMEditText = this.f433008n;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        mMEditText.setText(tagText);
        x(tagText);
    }
}
