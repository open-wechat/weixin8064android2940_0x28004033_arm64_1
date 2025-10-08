package yf3;

import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.tencent.mm.R;
import di5.a;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.dp3;

/* loaded from: classes.dex */
public final class qc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f435869d;

    /* renamed from: e, reason: collision with root package name */
    public Object f435870e;

    /* renamed from: f, reason: collision with root package name */
    public int f435871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f435872g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ud f435873h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f435874i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f435875m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ a f435876n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ dp3 f435877o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(boolean z16, ud udVar, TextView textView, String str, a aVar, dp3 dp3Var, Continuation continuation) {
        super(2, continuation);
        this.f435872g = z16;
        this.f435873h = udVar;
        this.f435874i = textView;
        this.f435875m = str;
        this.f435876n = aVar;
        this.f435877o = dp3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new qc(this.f435872g, this.f435873h, this.f435874i, this.f435875m, this.f435876n, this.f435877o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((qc) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f435871f;
        BitmapDrawable bitmapDrawable = null;
        ud udVar = this.f435873h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            lc lcVar = new lc(h0Var2, udVar, this.f435877o, null);
            this.f435869d = "";
            this.f435870e = h0Var2;
            this.f435871f = 1;
            if (kotlinx.coroutines.l.g(o0Var, lcVar, this) == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
            str = "";
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (kotlin.jvm.internal.h0) this.f435870e;
            str = (String) this.f435869d;
            ResultKt.throwOnFailure(obj);
        }
        boolean z16 = this.f435872g;
        TextView textView = this.f435874i;
        if (z16) {
            CharSequence charSequence = (CharSequence) h0Var.f292782d;
            if (!(charSequence == null || wk5.n0.K(charSequence))) {
                String str2 = (String) h0Var.f292782d;
                if (udVar.K3()) {
                    if (!(str2 == null || wk5.n0.K(str2)) && com.tencent.mm.vfs.w6.k(str2)) {
                        bitmapDrawable = new BitmapDrawable(udVar.getResources(), com.tencent.mm.sdk.platformtools.j.a(str2, is4.a.g(udVar.getActivity())));
                    }
                }
                if (bitmapDrawable != null) {
                    int textSize = (int) textView.getTextSize();
                    bitmapDrawable.setBounds(0, 0, textSize, textSize);
                    textView.append("  ");
                    SpannableString spannableString = new SpannableString(" ");
                    spannableString.setSpan(new y45.n(bitmapDrawable, 1), 0, spannableString.length(), 33);
                    spannableString.setSpan(new mc(udVar, h0Var), 0, spannableString.length(), 33);
                    textView.append(spannableString);
                    str = (String) h0Var.f292782d;
                }
            }
        }
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(udVar.getString(R.string.la6));
        d0Var.b(new fc(udVar, this.f435875m, str != null ? str : "", this.f435876n), 0, d0Var.length(), 17);
        textView.append(" ");
        textView.append(d0Var);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setOnLongClickListener(new pc(udVar, textView));
        return oh5.f0.f319900a;
    }
}
