package y92;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class g extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f433020h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f433021i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f433022m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f433023n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, di5.a agreeBlock) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(agreeBlock, "agreeBlock");
        this.f433020h = agreeBlock;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.f45031ds3;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        View viewFindViewById = root.findViewById(R.id.r4d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f433021i = (TextView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.b5d);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f433022m = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.enh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f433023n = textView;
        sj.a(textView);
        TextView textView2 = this.f433022m;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        sj.a(textView2);
        TextView textView3 = this.f433021i;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("okBtn");
            throw null;
        }
        sj.a(textView3);
        TextView textView4 = this.f433022m;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        textView4.setOnClickListener(new a(this));
        TextView textView5 = this.f433021i;
        if (textView5 != null) {
            textView5.setOnClickListener(new b(this));
        } else {
            kotlin.jvm.internal.o.o("okBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() throws Resources.NotFoundException {
        super.u();
        TextView textView = this.f433023n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("lisenceTv");
            throw null;
        }
        String string = textView.getContext().getResources().getString(R.string.mkl);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = textView.getContext().getResources().getString(R.string.mkm);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string.concat(string2));
        spannableString.setSpan(new f(this), string.length(), string.length() + string2.length(), 33);
        textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }
}
